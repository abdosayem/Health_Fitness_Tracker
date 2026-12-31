
package com.fitness.backend.user;

import jakarta.persistence.*;

@Entity
@Table(
    name = "APP_USERS",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "UK_APP_USERS_EMAIL",
            columnNames = "EMAIL"
        )
    }
)
public class AppUser {

    @Id
    @GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = "user_seq"
    )
    @SequenceGenerator(
        name = "user_seq",
        sequenceName = "APP_USER_SEQ",
        allocationSize = 1
    )
    private Long id;

    @Column(name = "DISPLAY_NAME")
    private String displayName;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "PASSWORD_HASH")
    private String passwordHash;

    protected AppUser() {
    }

    public AppUser(String displayName, String email, String passwordHash) {
        this.displayName = displayName;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    public Long getId() {
        return id;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }
}
