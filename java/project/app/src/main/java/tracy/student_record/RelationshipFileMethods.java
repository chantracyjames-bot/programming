package tracy.student_record;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class RelationshipFileMethods {
    private static final File unaryRelationshipDatabaseFile = new File("unary_database.txt");
    private static final File binaryRelationshipDatabaseFile = new File("binary_database.txt");

    public static void saveUnaryRelationshipToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(unaryRelationshipDatabaseFile))) {
            TreeMap<String, List<String>> tempMap = Relationship.UnaryRelationship.getPrerequisiteOfMap();
            
            for (Map.Entry<String, List<String>> entry : tempMap.entrySet()) {
                String targetCourse = entry.getKey();
                List<String> prerequisites = entry.getValue();
                
                for (String prereq : prerequisites) {
                    String tempString = String.format("%s,%s", targetCourse, prereq);
                    writer.write(tempString);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Error: Entry could not be saved! Error trace: " + e.getMessage());
        }
    }

    public static void loadUnaryRelationshipsFromFile() {
        try (BufferedReader r = new BufferedReader(new FileReader(unaryRelationshipDatabaseFile))) {
            String tempString;
            while ((tempString = r.readLine()) != null) {
                if (tempString.trim().isEmpty()) continue; 
                
                String[] tempArr = tempString.split(",", 2);
                if (tempArr.length == 2) {
                    String targetCourse = tempArr[0].trim();
                    String prereqCourse = tempArr[1].trim();
                    Relationship.UnaryRelationship.addRelationship(targetCourse, prereqCourse);
                }
            }
            
        } catch (FileNotFoundException e) {
            System.out.println("Error: Relationship file missing, starting with a clean slate.");
        } catch (IOException e) {
            System.out.println("Error: Unexpected error reading relationship database: " + e.getMessage());
        }
    }

    public static void saveBinaryRelationshipToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(binaryRelationshipDatabaseFile))) {
            TreeMap<String, List<String>> tempMap = Relationship.BinaryRelationship.getStudentCoursesMap();
            
            for (Map.Entry<String, List<String>> entry : tempMap.entrySet()) {
                String studentId = entry.getKey();
                List<String> courses = entry.getValue();
                
                for (String courseId : courses) {
                    String tempString = String.format("%s,%s", studentId, courseId);
                    writer.write(tempString);
                    writer.newLine();
                }
            }
            System.out.println("Enrollment relationships successfully saved to file.");
        } catch (IOException e) {
            System.out.println("Error: Entry could not be saved! Error trace: " + e.getMessage());
        }
    }

    public static void loadBinaryRelationshipsFromFile() {
        try (BufferedReader r = new BufferedReader(new FileReader(binaryRelationshipDatabaseFile))) {
            String tempString;
            while ((tempString = r.readLine()) != null) {
                if (tempString.trim().isEmpty()) continue; 
                
                String[] tempArr = tempString.split(",", 2);
                if (tempArr.length == 2) {
                    String studentId = tempArr[0].trim();
                    String courseId = tempArr[1].trim();
                    
                    Relationship.BinaryRelationship.addEnrollment(studentId, courseId);
                }
            }
            System.out.println("Enrollment relationships successfully loaded.");
        } catch (FileNotFoundException e) {
            System.out.println("Error: Relationship file missing, starting with a clean slate.");
        } catch (IOException e) {
            System.out.println("Error: Unexpected error reading relationship database: " + e.getMessage());
        }
    }

    public static Boolean createRelationshipDatabaseFile() {
        Boolean isSuccessful = false;
        try {
            isSuccessful = unaryRelationshipDatabaseFile.createNewFile() || binaryRelationshipDatabaseFile.createNewFile();
        } catch (Exception e) {
            System.out.println("Error: An unknown exception occured: " + e);
        }

        return isSuccessful;
    }    

    public static Boolean clearFile() {
        Boolean isSuccessful = false;
        try {
            isSuccessful = unaryRelationshipDatabaseFile.delete() || unaryRelationshipDatabaseFile.delete();
            isSuccessful = createRelationshipDatabaseFile();
        } catch (Exception e) {
            System.out.println("Error: An unknown exception occured: " + e);
        }

        return isSuccessful;
    }
}
