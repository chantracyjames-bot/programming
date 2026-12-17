package tracy.student_record;

import java.util.TreeMap;
import java.util.Scanner;

public class Console {
    // for scanning
    private static final Scanner in = new Scanner(System.in);
    // for a temporary buffer for all student records
    private static TreeMap<String, Student> studentRecords = new TreeMap<String, Student>();
    // for a temporary buffer for all course records
    private static TreeMap<String, Course> courseRecords = new TreeMap<String, Course>();

    // sets the student records and course records map
    // typically run when initializing the database
    public static void setStudentRecords(TreeMap<String, Student> map) {
        studentRecords = map;
    }

    public static void setCourseRecords(TreeMap<String, Course> map) {
        courseRecords = map;
    }

    // main menu
    private static void printMainMenu() {
        System.out.println();
        System.out.println("-----------{[[ Main Menu ]]}-----------");
        System.out.println("  1. Manage Students");
        System.out.println("  2. Manage Courses");
        System.out.println("  3. Manage Relationships");
        System.out.println("  4. Manage Student Grades");
        System.out.println("  q. Exit Program");
    }

    // exit point
    private static void exitProgram() {
        System.out.println("Saving changes...");
        StudentFileMethods.saveAllStudentProfilesToFile(studentRecords);
        CourseFileMethods.saveAllCourseProfilesToFile(courseRecords);
        RelationshipFileMethods.saveUnaryRelationshipToFile();
        RelationshipFileMethods.saveBinaryRelationshipToFile();

        System.out.println("Exitting program...");
        System.exit(0);
    }

    // primary console
    public static void mainConsole() {
        mainProgramLoop: while (true) {
            try {
                Student.initializeStudentDatabase();
                Course.initializeCourseDatabase();
                Relationship.initializeUnaryDatabase();
                Relationship.initializeBinaryDatabase();
                GradeFileMethods.loadGradesFromFile(studentRecords);
                printMainMenu();

                System.out.print("Input: ");
                String userInput = in.nextLine();
                
                switch (userInput) {
                    case "1" -> {
                        StudentConsole.studentManagementConsole();
                    } 
                    case "2" -> {
                        CourseConsole.courseManagementConsole();
                    } 
                    case "3" -> {
                        RelationshipConsole.relationshipManagementConsole();
                    } 
                    case "4" -> {
                        StudentGradesConsole.studentGradesManagementConsole();
                    }
                    case "q" -> {
                        break mainProgramLoop;
                    } 
                    default -> {
                        System.err.println("\033[31mError\033[0m: Invalid Option! Try again.");
                    }
                }
            } catch (Exception e) {
                System.err.println("\033[31mError\033[0m: An unknown exception occured: " + e + "");
            }
        }
        // exits the program after the mainProgramLoop is stopped
        exitProgram();
    }

    // student grades console
    class StudentGradesConsole {
        private static void printGradesMenu() {
            System.out.println();
            System.out.println("-----{[[ Student Grades Management ]]}-----");
            System.out.println("Choose an action:");
            System.out.println("  1. Add / Update Course Grades for Student");
            System.out.println("  2. View Academic Evaluation Report");
            System.out.println("  3. Save Student Grades to File");
            System.out.println("  4. Reload All Grades from File");
            System.out.println("  b. Back to Main Menu");
        }

        private static void reloadGradesFromFile() {
            System.out.println("\n---{[[ Reloading Grades Database ]]}---");
            GradeFileMethods.loadGradesFromFile(studentRecords);
        }

        private static void addOrUpdateGrades() {
            System.out.println("\n----{[[ Add / Update Student Grades ]]}----");
            System.out.print("Enter Student ID: ");
            String studentID = in.nextLine().trim();

            if (!studentRecords.containsKey(studentID)) {
                System.err.println("\033[31mError\033[0m: Student ID does not exist.");
                return;
            }

            Student student = studentRecords.get(studentID);

            System.out.print("Enter Course ID: ");
            String courseID = in.nextLine().trim();

            if (!courseRecords.containsKey(courseID)) {
                System.err.println("\033[31mError\033[0m: Course ID does not exist in the database.");
                return;
            }

            try {
                System.out.print("Enter Midterm Grade: ");
                Double midterm = Double.valueOf(in.nextLine().trim());

                System.out.print("Enter Final Examination Grade: ");
                Double finalExam = Double.valueOf(in.nextLine().trim());

                student.addCourseGrade(courseID, midterm, finalExam);
                System.out.println("\033[32mSuccess\033[0m: Grades recorded for course " + courseID);
            } catch (NumberFormatException e) {
                System.err.println("\033[31mError\033[0m: Invalid grade input! Please enter valid numeric values.");
            }
        }

        private static void viewAcademicReport() {
            System.out.println("\n---{[[ View Academic Evaluation Report ]]}---");
            System.out.print("Enter Student ID: ");
            String studentID = in.nextLine().trim();

            if (!studentRecords.containsKey(studentID)) {
                System.err.println("\033[31mError\033[0m: Student ID does not exist.");
                return;
            }

            Student student = studentRecords.get(studentID);
            if (student.getStudentGradesMap().isEmpty()) {
                System.err.println("\033[31mError\033[0m: No grade records found for this student.");
                return;
            }

            student.printAcademicEvaluation(courseRecords);
        }

        private static void saveGradesToFile() {
            System.out.println("\n------{[[ Save Grades to File ]]}------");
            System.out.print("Enter Student ID: ");
            String studentID = in.nextLine().trim();

            if (!studentRecords.containsKey(studentID)) {
                System.err.println("\033[31mError\033[0m: Student ID does not exist.");
                return;
            }

            Student student = studentRecords.get(studentID);
            if (student.getStudentGradesMap().isEmpty()) {
                System.err.println("\033[31mError\033[0m: No grade records to save for this student.");
                return;
            }

            student.saveGradesToFile(courseRecords);
        }

        public static void studentGradesManagementConsole() {
            gradesManagementLoop: while (true) {
                try {
                    printGradesMenu();
                    System.out.print("Input: ");
                    String userInput = in.nextLine().trim();

                    switch (userInput) {
                        case "1" -> {
                            addOrUpdateGrades();
                        }
                        case "2" -> {
                            viewAcademicReport();
                        }
                        case "3" -> {
                            saveGradesToFile();
                        }
                        case "4" -> {
                            reloadGradesFromFile();
                        }
                        case "b" -> {
                            break gradesManagementLoop; 
                        }
                        default -> {
                            System.err.println("\033[31mError\033[0m: Invalid Option! Try again.");
                        }
                    }
                } catch (Exception e) {
                    System.err.println("\033[31mError\033[0m: An unknown exception occurred: " + e.getMessage());
                }
            }
        }
    }

    // student-related methods
    class StudentConsole {
        // student menu
        private static void printStudentMenu() {
            System.out.println();
            System.out.println("----{[[ Student Management Menu ]]}----");
            System.out.println("Choose an action;");
            System.out.println("  1. Add Student");
            System.out.println("  2. Query Student");
            System.out.println("  3. Modify Student");
            System.out.println("  4. View All Students");
            System.out.println("  5. Find Student ID");
            System.out.println("  6. Remove Student");
            System.out.println("  x. Advanced Options");
            System.out.println("  b. Back to Main Menu");
        }

        // advanced student menu
        private static void printStudentAdvancedMenu() {
            System.out.println();
            System.out.println("---------{[[ Advanced Menu ]]}---------");
            System.out.println("Choose an action;");
            System.out.println("  n. Create Student Database File");
            System.out.println("  c. Clear Student Database File");
            System.out.println("  i. Re-initialize Database File");
            System.out.println("  m. Modify Student Year and Count");
            System.out.println("  b. Back to Student Console");
        }

        // student modification menu
        private static void printStudentModificationMenu() {
            System.out.println();
            System.out.println("Enter which detail to modify");
            System.out.println("  1. Name: First name");
            System.out.println("  2. Name: Middle name");
            System.out.println("  3. Name: Last name");
            System.out.println("  4. Section: Current Section");
            System.out.println("  5. Contact: Contact Number");
            System.out.println("  6. Contact: Email Address");
            System.out.println("  7. Address: Barangay");
            System.out.println("  8. Address: Municipality");
            System.out.println("  9. Address: Province");
            System.out.println("  s. Save Changes");
        }
        
        // for adding a new student instance
        private static void addStudent() {
            Student tempStudent;
            String tempFirstName;
            String tempMiddleName;
            String tempLastName;

            System.out.println("\n--------{[[ Add New Student ]]}--------");
            getNameLoop: while (true) {
                System.out.print("Enter First Name: ");
                tempFirstName = in.nextLine();
                if (tempFirstName.isEmpty()) { 
                    System.err.println("\033[31mError\033[0m: Field cannot be empty! Try again"); 
                    continue; 
                }

                System.out.print("Enter Middle Name: ");
                tempMiddleName = in.nextLine();
                if (tempMiddleName.isEmpty()) { 
                    System.err.println("\033[31mError\033[0m: Field cannot be empty! Try again"); 
                    continue; 
                }
                
                System.out.print("Enter Last Name: ");
                tempLastName = in.nextLine();
                if (tempLastName.isEmpty()) { 
                    System.err.println("\033[31mError\033[0m: Field cannot be empty! Try again"); 
                    continue; 
                }

                break getNameLoop;
            }

            System.out.print("Enter Section: ");
            String tempSection = in.nextLine();

            System.out.print("Barangay: ");
            String tempBarangay = in.nextLine();
            System.out.print("Town/City: ");
            String tempMunicipality = in.nextLine();
            System.out.print("Province: ");
            String tempProvince = in.nextLine();

            System.out.print("Contact Number: ");
            String tempContactNumber = in.nextLine();
            System.out.print("Email Address: ");
            String tempEmailAddress = in.nextLine();

            if (tempBarangay.isBlank() || tempMunicipality.isBlank() || tempProvince.isBlank()) {
                tempStudent = new Student(tempFirstName, tempMiddleName, tempLastName, tempSection, tempContactNumber, tempEmailAddress);
                studentRecords.put(tempStudent.getStudentID(), tempStudent);
            } 
            else if ((tempContactNumber.isBlank() || tempEmailAddress.isBlank()) && (!tempBarangay.isBlank() 
                || !tempMunicipality.isBlank() || !tempProvince.isEmpty())) {
                tempStudent = new Student(tempFirstName, tempMiddleName, tempLastName, tempSection, tempBarangay, tempMunicipality, tempProvince);
                studentRecords.put(tempStudent.getStudentID(), tempStudent);
            } 
            else if ((tempContactNumber.isBlank() || tempEmailAddress.isBlank()) && (tempBarangay.isBlank() 
                || tempMunicipality.isBlank() || tempProvince.isEmpty())) {
                tempStudent = new Student(tempFirstName, tempMiddleName, tempLastName, tempSection);
                studentRecords.put(tempStudent.getStudentID(), tempStudent);
            } 
            else {
                tempStudent = new Student(tempFirstName, tempMiddleName, tempLastName, tempSection, tempContactNumber, tempEmailAddress, tempBarangay, tempMunicipality, tempProvince);
                studentRecords.put(tempStudent.getStudentID(), tempStudent);
            }
        }

        private static void queryStudentInfo() {
            System.out.println("\n-------{[[ Querying Student ]]}-------");
            System.out.print("Enter Student ID: ");
            String tempID = in.nextLine();

            if (!studentRecords.containsKey(tempID)) {
                System.err.println("\033[31mError\033[0m: Student ID does not exist.");
                return;
            }

            studentRecords.get(tempID).printStudentInfo();
        }

        private static void modifyStudent() {
            System.out.println("\n-------{[[ Modification Menu ]]}-------");
            System.out.print("Enter Student ID: ");
            String tempID = in.nextLine();

            if (!studentRecords.containsKey(tempID)) {
                System.err.println("\033[31mError\033[0m: Student ID does not exist.");
                return;
            }

            Student tempStudent = studentRecords.get(tempID);
            Boolean isModified = false;

            modifyStudentLoop: while (true) {
                try {
                    printStudentModificationMenu();
                    System.out.print("Input: ");
                    String userInput = in.nextLine();

                    if (!isModified && (userInput.equals("1") || userInput.equals("2") || userInput.equals("3")
                                    || userInput.equals("4") || userInput.equals("5") || userInput.equals("6")
                                    || userInput.equals("7") || userInput.equals("8") || userInput.equals("9"))) {
                        isModified = true;
                    }

                    switch (userInput) {
                        case "1" -> {
                            System.out.print("Enter new first name: ");
                            tempStudent.setStudentFirstName(in.nextLine());
                        } 
                        case "2" -> {
                            System.out.print("Enter new middle name: ");
                            tempStudent.setStudentMiddleName(in.nextLine());
                        } 
                        case "3" -> {
                            System.out.print("Enter new last name: ");
                            tempStudent.setStudentLastName(in.nextLine());
                        } 
                        case "4" -> {
                            System.out.print("Enter new section: ");
                            tempStudent.setStudentSection(in.nextLine());
                        } 
                        case "5" -> {
                            System.out.print("Enter new contact number: ");
                            tempStudent.setStudentContactNumber(in.nextLine());
                        } 
                        case "6" -> {
                            System.out.print("Enter new email address: ");
                            tempStudent.setStudentEmailAddress(in.nextLine());
                        } 
                        case "7" -> {
                            System.out.print("Enter new barangay address: ");
                            tempStudent.setStudentBarangay(in.nextLine());
                        } 
                        case "8" -> {
                            System.out.print("Enter new municipality address: ");
                            tempStudent.setStudentMunicipality(in.nextLine());
                        } 
                        case "9" -> {
                            System.out.print("Enter new province address: ");
                            tempStudent.setStudentProvince(in.nextLine());
                        } 
                        case "s" -> {
                            break modifyStudentLoop;
                        } 
                        default -> {
                            System.err.println("\033[31mError\033[0m: Invalid option! Try again.");
                        }
                    }
                } catch (Exception e) {
                    System.err.println("\033[31mError\033[0m: An unknown exception was encountered: " + e + "");
                }
            }

            if (isModified) {
                tempStudent.setCompleteAddress();
                tempStudent.setCompleteName();
                studentRecords.put(tempID, tempStudent);
                StudentFileMethods.saveAllStudentProfilesToFile(studentRecords);
            }
            System.out.println();
        }

        private static void removeStudent() {
            System.out.println("\n-------{[[ Modification Menu ]]}-------");
            System.out.print("Enter Student ID: ");
            String tempID = in.nextLine();

            if (!studentRecords.containsKey(tempID)) {
                System.out.println("\033[31mError\033[0m: Student ID does not exist.");
                return;
            }

            Student tempStudent = studentRecords.get(tempID);
            System.out.println("You are about to remove a student with an ID of " + tempStudent.getStudentID());

            String userInput = "";
            removeStudentLoop: while (!userInput.equals("Y")) {
                System.out.print("\nEnter \"Y\" to confirm, \"V\" to view profile, or \"N\" to cancel: ");
                userInput = in.nextLine();

                if (userInput.equals("N")) {
                    return;
                } 
                else if (userInput.equals("V")) {
                    tempStudent.printStudentInfo();
                } 
                else if (userInput.equals("Y")) {
                    break removeStudentLoop;
                } 
                else {
                    System.err.println("\033[31mError\033[0m: Invalid option! Try again.");
                }
            }

            if (userInput.equals("Y")) {
                studentRecords.remove(tempID);
                StudentFileMethods.saveAllStudentProfilesToFile(studentRecords);
                System.out.println("Removed student with ID " + tempStudent.getStudentID());
            }
        }

        private static void viewAllStudents() {
            System.out.println("\n-----{[[ Querying All Students ]]}-----");

            for (Student student : studentRecords.values()) {
                System.out.println();
                student.printStudentInfo();
            }
        }

        private static void queryStudentID() {
            System.out.println("\n------{[[ Querying Student ID ]]}------");
            System.out.println("Note: To find the ID of a student, use the student's complete name.");
            System.out.println("Example: lastName, firstName middleName");

            System.out.print("Enter full student name: ");
            String userInput = in.nextLine();

            System.out.println("Student named " + userInput + " has an ID of " + StudentFileMethods.queryStudentID(userInput));
        }

        private static void changeStudentYearAndCount() {
            try {
                System.out.println("\n--------{[[ Year and Count ]]}--------");
                System.out.println("NOTE: Changing the year and count is only done for debugging purposes.");
                System.out.println("NOTE: Leave the fields blank for default values.");
                System.out.print("Enter school year: ");

                String userInput = in.nextLine();

                if (userInput.isBlank()) {
                    Student.setCurrentSchoolYear(Student.getDefaultCurrentSchoolYear());
                } else {
                    Student.setCurrentSchoolYear(Integer.parseInt(userInput));
                }

                System.out.print("Enter student count: ");
                userInput = in.nextLine();

                if (userInput.isBlank()) {
                    Student.setCurrentStudentCount(Student.getDefaultCurrentSchoolCount());
                } else {
                    Student.setCurrentStudentCount(Integer.parseInt(userInput));
                }
            } catch (Exception e) {
                System.err.println("\033[31mError\033[0m: An unknown exception occured: " + e + "");
            }
        }

        private static void studentManagementConsole() {
            studentManagementLoop: while (true) {
                try {
                    printStudentMenu();
                    System.out.print("Input: ");
                    String userInput = in.nextLine();

                    switch (userInput) {
                        case "1" -> {
                            addStudent();
                        }
                        case "2" -> {
                            queryStudentInfo();
                        }
                        case "3" -> {
                            modifyStudent();
                        }
                        case "4" -> {
                            viewAllStudents();
                        }
                        case "5" -> {
                            queryStudentID();
                        }
                        case "6" -> {
                            removeStudent();
                        }
                        case "x" -> {
                            advancedStudentConsole();
                        }
                        case "b" -> { 
                            break studentManagementLoop; 
                        }
                        default -> {
                            System.err.println("\033[31mError\033[0m: Invalid Option! Try again.");
                        }
                    }
                } catch (Exception e) {
                    System.err.println("\033[31mError\033[0m: An unknown exception occured: " + e + "");
                }
            }
        }

        private static void advancedStudentConsole() {
            advancedStudentConsoleLoop: while (true) {
                try {
                    printStudentAdvancedMenu();
                    System.out.print("Input: ");
                    String userInput = in.nextLine();

                    switch (userInput) {
                        case "n" -> {
                            if (!StudentFileMethods.createStudentDatabaseFile()) {
                                System.err.println("\033[31mError\033[0m: File already exists.");
                            }
                        }
                        case "c" -> {
                            StudentFileMethods.clearFile();
                        }
                        case "i" -> {
                            Student.initializeStudentDatabase();
                        }
                        case "m" -> {
                            changeStudentYearAndCount();
                        }
                        case "b" -> { 
                            break advancedStudentConsoleLoop; 
                        }
                        default -> {
                            System.err.println("\033[31mError\033[0m: Invalid Option! Try again.");
                        }
                    }
                } catch (Exception e) {
                    System.err.println("\033[31mError\033[0m: An unknown exception occured: " + e + "");
                }
            }
        }
    }

    // course-related methods
    class CourseConsole {
        // course menu
        private static void printCourseMenu() {
            System.out.println();
            System.out.println("----{[[ Course Management Menu ]]}----");
            System.out.println("Choose an action;");
            System.out.println("  1. Add Course");
            System.out.println("  2. Query Course");
            System.out.println("  3. Modify Course");
            System.out.println("  4. View All Courses");
            System.out.println("  5. Find Course ID");
            System.out.println("  6. Remove Course");
            System.out.println("  x. Advanced Options");
            System.out.println("  b. Back to Main Menu");
        }

        // advanced course menu
        private static void printCourseAdvancedMenu() {
            System.out.println();
            System.out.println("---------{[[ Advanced Menu ]]}---------");
            System.out.println("Choose an action;");
            System.out.println("  n. Create Course Database File");
            System.out.println("  c. Clear Course Database File");
            System.out.println("  i. Re-initialize Database File");
            System.out.println("  b. Back to Course Console");
        }

        // course modification menu
        private static void printCourseModificationMenu() {
            System.out.println();
            System.out.println("Enter which detail to modify");
            System.out.println("  1. Name: Course name");
            System.out.println("  2. Units: Course units");
            System.out.println("  s. Save Changes");
        }

        // adds courses
        private static void addCourse() {
            Course tempCourse;
            String tempCourseID;
            String tempName;
            Double tempUnits;

            System.out.println("\n------{[[ Add new Course  ]]}------");

            // courseID is required
            getCourseIDLoop: while (true) {
                System.out.print("Enter new course ID: ");
                tempCourseID = in.nextLine();

                if (tempCourseID.isEmpty()) { 
                    System.err.println("\033[31mError\033[0m: Field cannot be empty! Try again."); 
                    continue; 
                }

                if (Course.checkIfCourseExists(tempCourseID)) {
                    System.err.println("\033[31mError\033[0m: Course ID already exists, aborting...");
                    return;
                }

                break getCourseIDLoop;
            }

            // courseName is required
            getNameLoop: while (true) {
                System.out.print("Enter course name: ");
                tempName = in.nextLine();
                if (tempName.isEmpty()) { 
                    System.err.println("\033[31mError\033[0m: Field cannot be empty! Try again."); 
                    continue; 
                }
                break getNameLoop;
            }

            // courseUnits is required
            getUnitsLoop: while (true) {
                try {
                    System.out.print("Enter course units: ");
                    tempUnits = Double.parseDouble(in.nextLine());

                    if (tempUnits < 0) { 
                        System.err.println("\033[31mError\033[0m: Field cannot be less than zero! Try again."); 
                        continue; 
                    }
                    if (tempUnits.isNaN()) { 
                        System.err.println("\033[31mError\033[0m: Field must be a decimal number! Try again."); 
                        continue; 
                    }
                    break getUnitsLoop;
                } catch (NumberFormatException e) {
                    System.err.println("\033[31mError\033[0m: A non-numeric number was entered! Try again.");
                }
            }

            tempCourse = new Course(tempCourseID, tempName, tempUnits);
            courseRecords.put(tempCourseID, tempCourse);
            System.out.println();
        }

        // looks up a course's info
        private static void queryCourseInfo() {
            String tempID;

            System.out.println("\n-------{[[ Querying Course ]]}-------");
            System.out.print("Enter Course ID: ");
            tempID = in.nextLine();

            if (!courseRecords.containsKey(tempID)) {
                System.err.println("\033[31mError\033[0m: Course ID does not exist.");
                return;
            }

            courseRecords.get(tempID).printCourseInfo();
        }

        // modifies a course
        private static void modifyCourse() {
            String tempID;
            String userInput;
            Course tempCourse;
            Boolean isModified = false;

            System.out.println("\n-------{[[ Modification Menu ]]}-------");
            System.out.print("Enter Course ID: ");
            tempID = in.nextLine();

            if (!courseRecords.containsKey(tempID)) {
                System.err.println("\033[31mError\033[0m: Course ID does not exist.");
                return;
            }

            tempCourse = courseRecords.get(tempID);
            modifyCourseLoop: while (true) {
                try {
                    printCourseModificationMenu();
                    System.out.print("Input: ");
                    userInput = in.nextLine();
                    if (!isModified && (userInput.equals("1") || userInput.equals("2"))) {
                        isModified = true;
                    }

                    switch(userInput) {
                        case "1" -> {
                            System.out.print("Enter new course name: ");
                            tempCourse.setCourseName(in.nextLine());
                        } 
                        case "2" -> {
                            System.out.print("Enter new course units: ");
                            tempCourse.setCourseUnits(Double.parseDouble(in.nextLine()));
                        } 
                        case "s" -> {
                            break modifyCourseLoop;
                        } 
                        default -> {
                            System.err.println("\033[31mError\033[0m: Invalid option! Try again.");
                        }
                    }
                } catch (Exception e) {
                    System.err.println("\033[31mError\033[0m: An unknown exception was encountered: " + e + "");
                }
            }

            if (isModified) {
                CourseFileMethods.saveAllCourseProfilesToFile(courseRecords);
            }
            System.out.println();
        }

        // queries all courses
        private static void viewAllCourses() {
            System.out.println("\n-----{[[ Querying All Courses ]]}-----");

            for ( Course course : courseRecords.values()) {
                System.out.println();
                course.printCourseInfo();
            }
        }

        // removes courses
        private static void removeCourse() {
            String tempID;
            String userInput = "";
            Course tempCourse;

            System.out.println("\n-------{[[ Modification Menu ]]}-------");
            System.out.print("Enter Course ID: ");
            tempID = in.nextLine();

            if (!courseRecords.containsKey(tempID)) {
                System.err.println("\033[31mError\033[0m: Course ID does not exist.");
                return;
            }

            tempCourse = courseRecords.get(tempID);
            System.out.println("You are about to remove a course with an ID of " + tempCourse.getCourseID());

            removeCourseLoop: while (!userInput.equals("Y")) {
                System.out.print("\nEnter \"Y\" to confirm, \"V\" to view profile, or \"N\" to cancel: ");
                userInput = in.nextLine();
                if (userInput.equals("N")) {
                    return;
                } else if (userInput.equals("V")) {
                    tempCourse.printCourseInfo();
                } else if (userInput.equals("Y")) {
                    break removeCourseLoop;
                } else {
                    System.err.println("\033[31mError\033[0m: Invalid option! Try again.");
                }
            }

            if (userInput.equals("Y")) {
                courseRecords.remove(tempID);
                CourseFileMethods.saveAllCourseProfilesToFile(courseRecords);
                System.out.println("Removed course with ID " + tempCourse.getCourseID());
            }
        }

        // looks up a course by its name
        private static void queryCourseID() {
            String userInput;

            System.out.println("\n------{[[ Querying Course ID ]]}------");
            System.out.println("Note: To find the ID of a course, use the course's complete name.");
            System.out.println("Example: Course Name");
            System.out.print("Enter full course name: ");
            userInput = in.nextLine();
            System.out.println("Course named " + userInput + " has an ID of " + CourseFileMethods.queryCourseID(userInput));
        }

        // course console
        private static void courseManagementConsole() {
            courseManagementLoop: while (true) {
                try {
                    printCourseMenu();
                    System.out.print("Input: ");
                    String userInput = in.nextLine();

                    switch (userInput) {
                        case "1" -> {
                            addCourse();
                        } case "2" -> {
                            queryCourseInfo();
                        } case "3" -> {
                            modifyCourse();
                        } case "4" -> {
                            viewAllCourses();
                        } case "5" -> {
                            queryCourseID();
                        } case "6" -> {
                            removeCourse();
                        } case "x" -> {
                            advancedCourseConsole();
                        } case "b" -> {
                            break courseManagementLoop;
                        } default -> {
                            System.err.println("\033[31mError\033[0m: Invalid Option! Try again.");
                        }
                    }
                } catch (Exception e) {
                    System.err.println("\033[31mError\033[0m: An unknown exception occured: " + e + "");
                }
            }
        }

        // for advanced options
        private static void advancedCourseConsole() {
            advancedCourseConsoleLoop: while (true) {
                try {
                    printCourseAdvancedMenu();
                    System.out.print("Input: ");
                    String userInput = in.nextLine();

                    switch (userInput) {
                        case "n" -> {
                            if (!CourseFileMethods.createCourseDatabaseFile()) {
                                System.err.println("\033[31mError\033[0m: File already exists.");
                                continue;
                            }
                            System.out.println("Note: File created successfully.");
                        } case "c" -> {
                            if (!CourseFileMethods.clearFile()) {
                                System.err.println("\033[31mError\033[0m: Problem encountered while clearing file.");
                                continue;
                            }
                            System.out.print("Note: File cleared successfully.");
                        } case "i" -> {
                            System.out.println("Re-initializing Course Database");
                            Course.initializeCourseDatabase();
                        } case "b" -> {
                            break advancedCourseConsoleLoop;
                        } default -> {
                            System.err.println("\033[31mError\033[0m: Invalid Option! Try again.");
                        }
                    }
                } catch (Exception e) {
                    System.err.println("\033[31mError\033[0m: An unknown exception occured: " + e + "");
                }
            }
        }
    }

    // relationship-related methods
    class RelationshipConsole {
        // relationship menu
        private static void printRelationshipMenu() {
            System.out.println("\n-----------{[[ Main Menu ]]}-----------");
            System.out.println("Choose an action;");
            System.out.println("  1. Add Unary Relationship");
            System.out.println("  2. Query Unary Relationship");
            System.out.println("  3. View All Unary Relationships");
            System.out.println("  4. Add Binary Relationship");
            System.out.println("  5. Query Binary Relationship");
            System.out.println("  6. View All Binary Relationships");
            System.out.println("  x. Advanced Options");
            System.out.println("  b. Back to Main Menu");
        }

        // advanced relationship menu
        private static void printRelationshipAdvancedMenu() {
            System.out.println("\n---------{[[ Advanced Menu ]]}---------");
            System.out.println("Choose an action;");
            System.out.println("  s. Save Relationships to Database File");
            System.out.println("  n. Create Relationship Database File");
            System.out.println("  c. Clear Relationship Database File");
            System.out.println("  r. Reload Relationship Database File");
            System.out.println("  b. Back to Relationship Console");
        }

        // adds a new binary relationship
        // only for Student-Course relationships
        private static void addBinaryRelationship() {
            String studentID;
            String courseID;

            // prints a warning
            System.out.println();
            System.out.println("NOTE: This program can only add a binary relationship between a Student and a Course.");
            System.out.println("NOTE: A student will be enrolled into a course.");
            System.out.println("NOTE: An enrollment relationship cannot be broken.");
            System.out.println("NOTE: The first input is for the student ID.");
            System.out.println("NOTE: The second input being the course ID to enroll into.\n");

            // studentID is required
            getStudentIDLoop: while (true) {
                System.out.print("Enter Student ID: ");
                studentID = in.nextLine();

                // if studentID is invalid, returns back to the relationship menu
                if (!studentRecords.containsKey(studentID)) {
                    System.err.println("\033[31mError\033[0m: Student ID does not exist, aborting...");
                    return;
                }
                // only if there is a valid student ID
                break getStudentIDLoop;
            }

            // courseID is required
            getCourseIDLoop: while (true) {
                System.out.print("Enter Course ID: ");
                courseID = in.nextLine();

                // if courseID is invalid, returns back to the relationship menu
                if (!courseRecords.containsKey(courseID)) {
                    System.err.println("\033[31mError\033[0m: Course ID does not exist, aborting...");
                    return;
                }
                // only if there is a valid course ID
                break getCourseIDLoop;
            }
            // adds the new binary relationship to the database
            Relationship.BinaryRelationship.addEnrollment(studentID, courseID);
        }

        // for querying a binary relationship
        private static void queryBinaryRelationship() {
            String userInput;

            System.out.println("\n-------{[[ Query Enrollment Relationship ]]}-------");
            System.out.print("Enter ID (Student or Course) to query: ");
            userInput = in.nextLine();

            boolean found = false;

            if (Relationship.BinaryRelationship.getStudentCoursesMap().containsKey(userInput)) {
                Relationship.BinaryRelationship.displayCoursesForStudent(userInput);
                found = true;
            }

            if (Relationship.BinaryRelationship.getCourseStudentsMap().containsKey(userInput)) {
                Relationship.BinaryRelationship.displayStudentsInCourse(userInput);
                found = true;
            }

            if (!found) {
                System.err.println("\033[31mError\033[0m: No enrollment records found for ID '" + userInput + "', aborting...");
            }
        }

        // queries all available binary relationships
        private static void queryAddBinaryRelationships() {
            System.out.println("\n-----{[[ Query All Enrollment Relationships ]]}-----");

            if (Relationship.BinaryRelationship.getStudentCoursesMap().isEmpty()) {
                System.out.println("Note: No enrollment records exist yet.");
                return;
            }

            for (String studentId : Relationship.BinaryRelationship.getStudentCoursesMap().keySet()) {
                Relationship.BinaryRelationship.displayCoursesForStudent(studentId);        
            }
        }

        // for adding a new unary relationship
        // only for Course-Course relationships
        private static void addUnaryRelationship() {
            String targetCourseID;
            String prerequisiteCourseID;

            // some warnings
            System.out.println();
            System.out.println("NOTE: This program can only add a unary relationship between two courses.");
            System.out.println("NOTE: A target course and its prerequisite course.");
            System.out.println("NOTE: A relationship cannot be broken.");
            System.out.println("NOTE: The first input is for the target course ID.");
            System.out.println("NOTE: The second input being the prerequisite for the target courseID.\n");

            // target course ID is required
            gettargetCourseIDLoop: while (true) {
                System.out.print("Enter target course ID: ");
                targetCourseID = in.nextLine();

                // if course ID is not present, returns back to menu
                if (!courseRecords.containsKey(targetCourseID)) {
                    System.err.println("\033[31mError\033[0m: Target course ID does not exists, aborting...");
                    return;
                }
                // only if course ID is valid
                break gettargetCourseIDLoop;
            }

            // prerequisite course ID is required
            getPrerequisiteCourseIDLoop: while (true) {
                System.out.print("Enter prerequisite course ID: ");
                prerequisiteCourseID = in.nextLine();

                // if course ID is not present, returns back to menu
                if (!courseRecords.containsKey(prerequisiteCourseID)) {
                    System.err.println("\033[31mError\033[0m: Preqruisite course ID does not exists, aborting...");
                    return;
                }
                // only if course ID is valid
                break getPrerequisiteCourseIDLoop;
            }
            // adds the new unary relationship to the database
            Relationship.UnaryRelationship.addRelationship(targetCourseID, prerequisiteCourseID);
        }

        // looks up unary relationships
        private static void queryUnaryRelationship() {
            String userInput;

            System.out.println("\n-------{[[ Query Relationship ]]}-------");
            System.out.print("Enter target course ID: ");
            userInput = in.nextLine();

            if (!Relationship.UnaryRelationship.getPrerequisiteOfMap().containsKey(userInput)) {
                System.err.println("\033[31mError\033[0m: Target course ID does not exists, aborting...");
                return;
            }

            Relationship.UnaryRelationship.displayPrerequisiteFor(userInput);        
            Relationship.UnaryRelationship.displayPrerequisiteOf(userInput);  
        }

        // queries all available unary relationships
        private static void queryAllUnaryRelationships() {
            System.out.println("\n-----{[[ Query All Relationship ]]}-----");

            for ( String course : Relationship.UnaryRelationship.getPrerequisiteOfMap().keySet() ) {
                Relationship.UnaryRelationship.displayPrerequisiteFor(course);        
                Relationship.UnaryRelationship.displayPrerequisiteOf(course);  
            }
        }

        // relationship console
        private static void relationshipManagementConsole() {
            relationshipManagementLoop: while (true) {
                try {
                    printRelationshipMenu();
                    System.out.print("Input: ");
                    String userInput = in.nextLine();

                    switch (userInput) {
                        case "1" -> {
                            addUnaryRelationship();
                        } 
                        case "2" -> {
                            queryUnaryRelationship();
                        } 
                        case "3" -> {
                            queryAllUnaryRelationships();
                        }
                        case "4" -> {
                            addBinaryRelationship();
                        } 
                        case "5" -> {
                            queryBinaryRelationship();
                        } 
                        case "6" -> {
                            queryAddBinaryRelationships();
                        } 
                        case "x" -> {
                            advancedRelationshipConsole();
                        } 
                        case "b" -> {
                            break relationshipManagementLoop;
                        } 
                        default -> {
                            System.err.println("\033[31mError\033[0m: Invalid Option! Try again.");
                        }
                    }
                } catch (Exception e) {
                    System.err.println("\033[31mError\033[0m: An unknown exception occured: " + e + "");
                }
            }
        }

        // for advanced options
        private static void advancedRelationshipConsole() {
            advancedRelationshipConsoleLoop: while (true) {
                try {
                    printRelationshipAdvancedMenu();
                    System.out.print("Input: ");
                    String userInput = in.nextLine();

                    switch (userInput) {
                        case "s" -> {
                            RelationshipFileMethods.saveUnaryRelationshipToFile();
                            RelationshipFileMethods.saveBinaryRelationshipToFile();
                        } 
                        case "n" -> {
                            if (!CourseFileMethods.createCourseDatabaseFile()) {
                                System.err.println("\033[31mError\033[0m: File already exists.");
                                continue;
                            }
                            System.out.println("Note: File created successfully.");
                        } 
                        case "c" -> {
                            if (!CourseFileMethods.clearFile()) {
                                System.err.println("\033[31mError\033[0m: Problem encountered while clearing file.");
                                continue;
                            }
                            System.out.print("Note: File cleared successfully.");
                        } 
                        case "r" -> {
                            RelationshipFileMethods.loadUnaryRelationshipsFromFile();
                            RelationshipFileMethods.loadBinaryRelationshipsFromFile();
                        } 
                        case "b" -> {
                            break advancedRelationshipConsoleLoop;
                        } 
                        default -> {
                            System.err.println("\033[31mError\033[0m: Invalid Option! Try again.");
                        }
                    }
                } catch (Exception e) {
                    System.err.println("\033[31mError\033[0m: An unknown exception occured: " + e + "");
                }
            }
        }
    }
}