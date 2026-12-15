package com.universum.model;

import java.util.Objects;

public class User {

    private final int id;
    private String username;
    private String passwordHash;
    private Role role;
    private boolean active;

    public User(int id, String username, String passwordHash, Role role) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "ID duhet të jetë më e madhe se 0.");
        }

        this.id = id;
        setUsername(username);
        setPasswordHash(passwordHash);
        setRole(role);
        this.active = true;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public Role getRole() {
        return role;
    }

    public boolean isActive() {
        return active;
    }

    public void setUsername(String username) {
        if (username == null || username.isBlank()){
            throw new IllegalArgumentException("username nuk mund të jetë bosh");
        }

        String trimmedUsername = username.trim();

        if (trimmedUsername.contains(" ")) {
            throw new IllegalArgumentException("Username num mund te permbaje hapesira.");
        }

        this.username = trimmedUsername;
    }

    public void setPasswordHash(String passwordHash) {
        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException("Fjalekalimi nuk mund të jetë bosh.");
        }
        this.passwordHash = passwordHash;
    }

    public void setRole(Role role) {
        if (role == null) {
            throw new IllegalArgumentException(
                    "Roli nuk mund të jetë bosh.");
        }

        this.role = role;
    }

    public void setActive(boolean active) {
        this.active = active;
    }


    @Override
    public boolean equals(Object 0) {
        if (this == 0) return true;
        if (!(o instanceof User)) return false;

        User user = (User) o;
        return id = user.id;

    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "User{id=" + id
                + ", username='" + username
                + "', role='" + role
                + ", active=" + active + "}";
    }
}