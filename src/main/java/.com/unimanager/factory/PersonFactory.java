package com.unimanager.factory;

import com.unimanager.entity.Person;
import com.unimanager.entity.Professor;
import com.unimanager.entity.Student;

import java.util.UUID;

public class PersonFactory {
    
    public static Person createPerson(String type, String id, String firstName, 
                                    String lastName, String uniqueId) {
        return switch (type.toUpperCase()) {
            case "STUDENT" -> new Student(id, firstName, lastName, uniqueId);
            case "PROFESSOR" -> new Professor(id, firstName, lastName, uniqueId);
            default -> throw new IllegalArgumentException("Unknown person type: " + type);
        };
    }
    
    public static Person createPerson(String type, String firstName, String lastName) {
        String id = UUID.randomUUID().toString();
        return createPerson(type, id, firstName, lastName, generateUniqueId(type));
    }
    
    public static Person createPerson(String type, String id, String firstName, String lastName) {
        return createPerson(type, id, firstName, lastName, generateUniqueId(type));
    }
    
    private static String generateUniqueId(String type) {
        String prefix = switch (type.toUpperCase()) {
            case "STUDENT" -> "STU";
            case "PROFESSOR" -> "PROF";
            default -> "GEN";
        };
        return prefix + "_" + System.currentTimeMillis() + "_" + 
               UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    // Factory methods for common scenarios
    public static Student createStudent(String firstName, String lastName, String studentId) {
        return new Student(UUID.randomUUID().toString(), firstName, lastName, studentId);
    }

    public static Professor createProfessor(String firstName, String lastName, String employeeId) {
        return new Professor(UUID.randomUUID().toString(), firstName, lastName, employeeId);
    }

    public static Student createStudentWithId(String id, String firstName, String lastName, String studentId) {
        return new Student(id, firstName, lastName, studentId);
    }

    public static Professor createProfessorWithId(String id, String firstName, String lastName, String employeeId) {
        return new Professor(id, firstName, lastName, employeeId);
    }
}