package com.example.organizers.util;

@SuppressWarnings("unused")

public class CodeUtil {
    public static String formatOrganizerCode(Long id) {
        if (id == null)
            throw new IllegalArgumentException("ID cannot be null when generating organizer code");

        return "ORG" + String.format("%05d", id);
    }
}
