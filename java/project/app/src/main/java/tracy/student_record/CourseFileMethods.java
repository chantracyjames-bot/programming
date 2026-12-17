package tracy.student_record;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.TreeMap;

public class CourseFileMethods {
    private static File courseDatabaseFile = new File("course_database.txt");

    public static void initializeDatabase() {
        TreeMap<String, Course> tempDatabase = new TreeMap<String, Course>();
        String validEntry = "";

        try (BufferedReader r = new BufferedReader(new FileReader(courseDatabaseFile))) {
            ArrayList<String> tempList = new ArrayList<String>();
            String tempString;
            while ((tempString = r.readLine()) != null) {
                tempList.add(tempString);
            }

            for (String tempVar : tempList) {
                try {
                    String tempArr[] = tempVar.split("_", 4);

                    String tempCourseID = tempArr[0].trim();
                    String tempCourseName = tempArr[1].trim();
                    Double tempCourseUnits = Double.parseDouble(tempArr[2]);

                    tempDatabase.put(tempCourseID, new Course(tempCourseID, tempCourseName, tempCourseUnits));

                    validEntry = tempArr[0];
                } catch (Exception e) {
                    System.out.println("Error: An unknown exception occured: " + e);
                }
            }

            if (validEntry.isEmpty()) {
                System.out.println("Note: No valid entries found.");
            } 

        } catch (IOException e) {
            System.out.println("Error: Unexpected error reading database: " + e.getMessage());
        }

        Console.setCourseRecords(tempDatabase);
    }

    public static String queryCourseID(String courseName) {
        String[] tempArr = new String[2];
        String tempString;
        String validEntry = new String();

        try (BufferedReader r = new BufferedReader(new FileReader(courseDatabaseFile))) {
            ArrayList<String> tempList = new ArrayList<String>();
            while ((tempString = r.readLine()) != null) {
                tempList.add(tempString);
            }

            for ( String tempVar : tempList ) {
                try {
                    tempArr = tempVar.split("_", 3);
                    tempString = tempArr[1].trim();

                    if (!tempString.equals(courseName)) {
                        continue;
                    }
                    validEntry = tempArr[0];

                } catch (NumberFormatException e) {
                    System.out.println("Error: Found broken ID "  + tempString + ", skipping...");
                    continue;
                }
            }
            
            if (validEntry.isEmpty()) {
                System.out.println("Note: No valid entries found.");
            } 
        } catch (FileNotFoundException e) {
            System.out.println("Error: File is missing.");
            
        } catch (Exception e) {
            System.out.println("Error: An unknown exception occured: " + e);
        } 

        return validEntry;
    }

    public static void saveCourseProfileToFile(Course course) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(courseDatabaseFile, true))) {
            // courseID_ courseName_ courseUnits
            // _ as separator
            String tempSave = String.format("%s_ %s_ %.2f", course.getCourseID(), course.getCourseName(), course.getCourseUnits());
            w.write(tempSave);
            w.newLine();
        } catch (Exception e) {
            System.out.println("Error: Entry could not be saved! Error trace: " + e);
        }
    }

    public static void saveAllCourseProfilesToFile(TreeMap<String, Course> map) {
        clearFile();
        for ( Course course : map.values() ) {
            saveCourseProfileToFile(course);
        }
    }

    public static Boolean createCourseDatabaseFile() {
        Boolean isSuccessful = false;
        try {
            isSuccessful = courseDatabaseFile.createNewFile();
        } catch (Exception e) {
            System.out.println("Error: An unknown exception occured: " + e);
        }

        return isSuccessful;
    }    

    public static Boolean clearFile() {
        Boolean isSuccessful = false;
        try {
            isSuccessful = courseDatabaseFile.delete();
            isSuccessful = createCourseDatabaseFile();
        } catch (Exception e) {
            System.out.println("Error: An unknown exception occured: " + e);
        }

        return isSuccessful;
    }
}
