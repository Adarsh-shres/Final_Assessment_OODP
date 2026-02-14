package com.quiz.model;

/**
 * Utility class to manage personal names.
 * Handles formatting for full names and the generation of initials.
 */
public class Name {
    private String firstName;
    private String middleName;
    private String lastName;

    public Name(String fName, String mName, String lName) {
        this.firstName = fName;
        this.middleName = (mName == null) ? "" : mName;
        this.lastName = lName;
    }

    /**
     * Formats the name components into a single string.
     * @return the full name, correctly handling empty middle names.
     */
    public String getFullName() {
        return firstName + " " + (middleName.isEmpty() ? "" : middleName + " ") + lastName;
    }

    /**
     * Extracts initials from the name components.
     * @return initials as a string (e.g., "JDS" or "JS").
     */
    public String getInitials() {
        String mid = middleName.isEmpty() ? "" : String.valueOf(middleName.charAt(0));
        return "" + firstName.charAt(0) + mid + lastName.charAt(0);
    }
}