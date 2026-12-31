import { TestBed } from '@angular/core/testing';
import { FitnessGoal } from './fitness-goal';

describe('FitnessGoal', () => {
  let service: FitnessGoal;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(FitnessGoal);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
