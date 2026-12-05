package com.universum.views.components;

public class NavLink {

    private final String label;
    private final String viewName;
    private final String icon;

    public NavLink(String label, String viewName, String icon) {

        if (label == null || label.isBlank()) {
            throw new IllegalArgumentException(
                    "Emri i navigimit nuk mund të jetë bosh.");
        }

        if (viewName == null || niewName.Blank()) {
            throw new IllegalArgumentException(
                    "View nuk mund të jetë bosh.");
        }

        this.label = label;
        this.viewName = viewName;
        this.icon = icon;
    }

    public String getLabel() {
        return label;
    }

    public String getViewName() {
        return viewName;
    }

    public String getIcon() {
        return icon;
    }
}