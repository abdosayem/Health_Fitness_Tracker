package com.fitness.backend.goal;

import com.fitness.backend.user.AppUser;
import com.fitness.backend.user.AppUserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class FitnessGoalService {

    private final FitnessGoalRepository repository;
    private final AppUserRepository userRepository;

    public FitnessGoalService(FitnessGoalRepository repository, AppUserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    public List<FitnessGoalResponse> getGoalsForUser(AppUser user) {
        return repository.findByUser_Id(user.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public FitnessGoalResponse createGoal(
            FitnessGoalRequest request, AppUser user) {

        if (request.title() == null || request.title().isBlank()
                || request.unit() == null || request.unit().isBlank()
                || request.targetDate() == null
                || !Double.isFinite(request.targetValue()) || request.targetValue() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Title, unit, date and a positive target value are required.");
        }

        // Serialize goal creation for this user, including simultaneous requests.
        AppUser lockedUser = userRepository.findByIdForUpdate(user.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        String title = request.title().trim();
        String unit = request.unit().trim();
        if (repository.countMatchingGoals(lockedUser.getId(), title,
                request.targetValue(), unit, request.targetDate()) > 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "A goal with the same details already exists.");
        }

        FitnessGoal goal = new FitnessGoal();

        goal.setTitle(title);
        goal.setTargetValue(request.targetValue());
        goal.setCurrentValue(request.currentValue());
        goal.setUnit(unit);
        goal.setTargetDate(request.targetDate());
        goal.setUser(lockedUser);

        FitnessGoal savedGoal = repository.save(goal);

        return toResponse(savedGoal);
    }

    private FitnessGoalResponse toResponse(FitnessGoal goal) {
        return new FitnessGoalResponse(
                goal.getId(),
                goal.getTitle(),
                goal.getTargetValue(),
                goal.getCurrentValue(),
                goal.getUnit(),
                goal.getTargetDate());
    }
}
