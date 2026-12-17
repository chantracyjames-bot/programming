package tracy.student_record;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TreeMap;

public class StudentFileMethods {
    private static File studentDatabaseFile = new File("student_database.txt");

    public static Integer[] initializeCurrentYearAndCount() {
        int tempCount = 0;
        int tempYear = 0;
        Integer latestYear = 0;
        Integer latestCount = 0;
        String validEntry = "";
        
        try (BufferedReader r = new BufferedReader(new FileReader(studentDatabaseFile))) {
            ArrayList<String> tempList = new ArrayList<>();
            String tempString;
            while ((tempString = r.readLine()) != null) {
                tempList.add(tempString);
            }

            Collections.reverse(tempList);

            for (String tempVar : tempList) {
                try {
                    String[] tempArr = tempVar.split("_", 2); 
                    
                    String tempID = tempArr[0].substring(3);
                    tempCount = Integer.parseInt(tempID);
                    
                    String tempSchoolYear = tempArr[0].substring(0, tempArr[0].indexOf('-'));
                    tempYear = Integer.parseInt(tempSchoolYear);
                    
                    if (Student.getCurrentSchoolYear() != tempYear) {
                        System.out.println(tempYear + " is not the current year, skipping...");
                        continue;
                    }

                    latestYear = tempYear;
                    latestCount = tempCount;
                    validEntry = tempArr[0];

                } catch (NumberFormatException e) {
                    System.out.println("Error: " + tempString + " is an invalid entry, skipping...");
                }
            }
            
            if (validEntry.isEmpty()) {
                System.out.println("Note: No valid entries found. Using default values.");
                tempYear = Student.getCurrentSchoolYear();
            } 

        } catch (FileNotFoundException e) {
            System.out.println("Error: File is missing.");
        } catch (Exception e) {
            System.out.println("Error: An unknown exception occured: " + e);
        } 

        return new Integer[]{latestYear, latestCount};
    }

    public static void initializeDatabase() {
        TreeMap<String, Student> tempDatabase = new TreeMap<>();
        String validEntry = "";
        
        try (BufferedReader r = new BufferedReader(new FileReader(studentDatabaseFile))) {
            ArrayList<String> tempList = new ArrayList<>();
            String tempString;
            while ((tempString = r.readLine()) != null) {
                tempList.add(tempString);
            }

            for (String tempVar : tempList) {
                try {
                    String[] tempArr = tempVar.split("_", 7); 

                    String tempLastName = tempArr[1].split(",", 2)[0].trim();
                    String tempMiddleName = "";
                    String tempFirstName = "";
                    String tempBarangay = "";
                    String tempMunicipality = "";
                    String tempProvince = "";
                    
                    int spaceCount = Integer.parseInt(tempArr[6].trim());
                    int tempIndex = tempArr[1].length();
                    boolean isNameValid = true;

                    for (int i = 0; i < spaceCount; i++) {
                        tempIndex = tempArr[1].lastIndexOf(' ', tempIndex - 1);
                        
                        if (tempIndex == -1 || tempIndex < tempArr[1].indexOf(',')) {
                            System.out.println(tempArr[0] + " does not have enough space delimiters for a middle name.");
                            isNameValid = false;
                            break;
                        }
                    }

                    if (!isNameValid) {
                        continue;
                    }

                    tempMiddleName = tempArr[1].substring(tempIndex + 1).trim();
                    
                    int tempCommaIndex = tempArr[1].indexOf(',');
                    if (tempCommaIndex != -1 && tempIndex > tempCommaIndex) {
                        tempFirstName = tempArr[1].substring(tempCommaIndex + 2, tempIndex).trim();
                    }

                    String[] tempSplitArr = tempArr[5].split(",", 3);
                    if (tempSplitArr.length == 3) {
                        tempBarangay = tempSplitArr[0].trim();
                        tempMunicipality = tempSplitArr[1].trim();
                        tempProvince = tempSplitArr[2].trim();
                    } else {
                        System.out.println(tempArr[0] + " contains an invalid address");
                    }

                    tempDatabase.put(tempArr[0], new Student(
                        tempFirstName, tempMiddleName, tempLastName, 
                        tempArr[2].trim(), tempArr[3].trim(), tempArr[4].trim(), 
                        tempBarangay, tempMunicipality, tempProvince, tempArr[0].trim()
                    ));

                    validEntry = tempArr[0];

                } catch (NumberFormatException e) {
                    System.out.println("Error: " + tempString + " is an invalid entry, skipping...");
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

        Console.setStudentRecords(tempDatabase);
    }

    public static String queryStudentID(String studentName) {
        String[] tempArr = new String[2];
        String tempString;
        String validEntry = new String();

        try (BufferedReader r = new BufferedReader(new FileReader(studentDatabaseFile))) {
            ArrayList<String> tempList = new ArrayList<String>();
            while ((tempString = r.readLine()) != null) {
                tempList.add(tempString);
            }

            for ( String tempVar : tempList ) {
                try {
                    tempArr = tempVar.split("_", 3);
                    tempString = tempArr[1].trim();

                    if (!tempString.equals(studentName)) {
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

    public static void saveStudentProfileToFile(Student student) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(studentDatabaseFile, true))) {
            // studentID_ studentCompleteName_ studentSection_ studentContactNumber_ studentEmailAddress_ studentCompleteAddress
            // _ as separator
            String tempSave = String.format("%s_ %s_ %s_ %s_ %s_ %s_ %d", student.getStudentID(), student.getStudentCompleteName(), student.getStudentSection(), student.getStudentContactNumber(), student.getStudentEmailAddress(), student.getStudentCompleteAddress(), student.getStudentMiddleNameWordCount());
            w.write(tempSave);
            w.newLine();
        } catch (Exception e) {
            System.out.println("Error: Entry could not be saved! Error trace: " + e);
        }
    }

    public static void saveAllStudentProfilesToFile(TreeMap<String, Student> map) {
        clearFile();
        for ( Student student : map.values() ) {
            saveStudentProfileToFile(student);
        }
    }

    public static Boolean createStudentDatabaseFile() {
        Boolean isSuccessful = false;
        try {
            isSuccessful = studentDatabaseFile.createNewFile();
        } catch (Exception e) {
            System.out.println("Error: An unknown exception occured: " + e);
        }

        return isSuccessful;
    }    

    public static Boolean clearFile() {
        Boolean isSuccessful = false;
        try {
            isSuccessful = studentDatabaseFile.delete();
            isSuccessful = createStudentDatabaseFile();
        } catch (Exception e) {
            System.out.println("Error: An unknown exception occured: " + e);
        }

        return isSuccessful;
    }
}
