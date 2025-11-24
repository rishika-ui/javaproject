package com.unimanager.enums;

public enum Department {
    COMPUTER_SCIENCE("CS", "Computer Science"),
    ELECTRICAL_ENGINEERING("EE", "Electrical Engineering"),
    MECHANICAL_ENGINEERING("ME", "Mechanical Engineering"),
    PHYSICS("PHY", "Physics"),
    MATHEMATICS("MATH", "Mathematics"),
    BUSINESS("BUS", "Business Administration"),
    CHEMISTRY("CHEM", "Chemistry"),
    BIOLOGY("BIO", "Biology");

    private final String code;
    private final String fullName;

    Department(String code, String fullName) {
        this.code = code;
        this.fullName = fullName;
    }

    public String getCode() { return code; }
    public String getFullName() { return fullName; }

    public static Department fromCode(String code) {
        for (Department dept : values()) {
            if (dept.code.equals(code)) {
                return dept;
            }
        }
        throw new IllegalArgumentException("Unknown department code: " + code);
    }

    @Override
    public String toString() {
        return fullName;
    }
}