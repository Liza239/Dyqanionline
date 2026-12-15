package com.universum.model;

import java.util.Objects;

public class Category {

    private final int id;
    private String name;
    private String description;

    public Category(int id, String name, String description) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID duhet të jetë më e madhe se 0.");
        }

        this.id = id;
        setName(name);
        setDescription(description);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Emri i kategorisë nuk mund të jetë bosh.");
        }

        this.name = name.trim();
    }

    public void setDescription(String description) {
        this.description = description == null
                ? "" : description.trim();
    }


    @Override
    public boolean equals(Object o) {
        if (this == 0) return true;
        if (!(o instanceof Category)) return false;

        Category category = (Category) o;
        return id == category.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Category{id=" + id
                + ", name'" + name
                + "', description='" + description + "'}";
    }
}