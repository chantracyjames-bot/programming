package tracy.student_record;

import java.util.Map;
import java.util.TreeMap;

public class Student {
    private static Boolean isInitialized = false;
    private static Integer defaultStudentYear = 26;
    private static Integer defaultStudentCount = 0;
    private static Integer studentYear = 26;
    private static Integer studentCount = 0;
    private String studentID;
    private String studentFirstName;
    private String studentMiddleName;
    private String studentLastName;
    private String studentCompleteName;
    private String studentSection;
    private String studentContactNumber;
    private String studentEmailAddress;
    private String studentBarangay;
    private String studentMunicipality;
    private String studentProvince;
    private String studentCompleteAddress;
    private Long studentMiddleNameWordCount;

    // Map: Course ID -> Double[0]: Midterm Grade, Double[1]: Final Exam Grade
    private Map<String, Double[]> studentGradesMap = new TreeMap<>();

    public Student(String studentFirstName, String studentMiddleName, String studentLastName, String studentSection, String studentContactNumber, String studentEmailAddress, String studentBarangay, String studentMunicipality, String studentProvince, String studentID) {
        this.studentID = studentID;

        this.setStudentFirstName(studentFirstName);
        this.setStudentMiddleName(studentMiddleName);
        this.setStudentLastName(studentLastName);
        this.studentCompleteName = String.format("%s, %s %s", this.studentLastName, this.studentFirstName, this.studentMiddleName);
        this.setStudentMiddleNameCount();

        this.setStudentSection(studentSection);
        
        this.setStudentContactNumber(studentContactNumber);
        this.setStudentEmailAddress(studentEmailAddress);

        this.setStudentBarangay(studentBarangay);
        this.setStudentMunicipality(studentMunicipality);
        this.setStudentProvince(studentProvince);
        this.studentCompleteAddress = String.format("%s, %s, %s", this.studentBarangay, this.studentMunicipality, this.studentProvince);

        System.out.printf("Student named %s from %s has been added with an ID of %s.\n", this.studentCompleteName, this.studentSection, this.studentID);
    }   
    
    public Student(String studentFirstName, String studentMiddleName, String studentLastName, String studentSection, String studentContactNumber, String studentEmailAddress, String studentBarangay, String studentMunicipality, String studentProvince) {
        studentCount++;
        this.studentID = String.format("%d-%05d", studentYear, studentCount);

        this.studentFirstName = studentFirstName;
        this.studentMiddleName = studentMiddleName;
        this.studentLastName = studentLastName;
        this.studentCompleteName = String.format("%s, %s %s", this.studentLastName, this.studentFirstName, this.studentMiddleName);

        this.studentMiddleNameWordCount = this.studentMiddleName.chars().filter(ch -> ch == ' ').count() + 1;
        this.studentSection = studentSection;

        this.studentBarangay = studentBarangay;
        this.studentMunicipality = studentMunicipality;
        this.studentProvince = studentProvince;
        this.studentCompleteAddress = String.format("%s, %s, %s", this.studentBarangay, this.studentMunicipality, this.studentProvince);

        this.studentContactNumber = studentContactNumber;
        this.studentEmailAddress = studentEmailAddress;

        if (isInitialized) {
            StudentFileMethods.saveStudentProfileToFile(this);
        }
        System.out.printf("Student named %s from %s has been added with an ID of %s.\n", this.studentCompleteName, this.studentSection, this.studentID);
    }

    public Student(String studentFirstName, String studentMiddleName, String studentLastName, String studentSection, String studentContactNumber, String studentEmailAddress) {
        this(studentFirstName, studentMiddleName, studentLastName, studentSection, studentContactNumber, studentEmailAddress, "n/a", "n/a", "n/a");
        System.out.println("Student entry without full address detected. Adding student without address.");
    }

    public Student(String studentFirstName, String studentMiddleName, String studentLastName, String studentSection) {
        this(studentFirstName, studentMiddleName, studentLastName, studentSection,  "n/a","n/a", "n/a","n/a", "n/a");
        System.out.println("Student entry without full address and contacts detected. Adding student without address and contact.");
    }
    
    public Student(String studentFirstName, String studentMiddleName, String studentLastName, String studentSection, String studentBarangay, String studentMunicipality, String studentProvince) {
        this(studentFirstName, studentMiddleName, studentLastName, studentSection,  "n/a","n/a", studentBarangay, studentMunicipality, studentProvince);
        System.out.println("Student entry without full contacts detected. Adding student without contact.");
    }

    public static void initializeStudentDatabase() {
        if (!isInitialized) {
            System.out.println("\n--{[[ Initializing Student Database ]]}--");
            Integer[] tempArr = StudentFileMethods.initializeCurrentYearAndCount();
            StudentFileMethods.initializeDatabase();
            studentYear = tempArr[0];
            studentCount = tempArr[1];
            defaultStudentYear = studentYear;
            defaultStudentCount = studentCount;
            isInitialized = true;
        }
    }

    public void addCourseGrade(String courseID, Double midtermGrade, Double finalExamGrade) {
        Double[] grades = new Double[]{midtermGrade, finalExamGrade};
        this.studentGradesMap.put(courseID, grades);
    }

    public Map<String, Double[]> getStudentGradesMap() {
        return this.studentGradesMap;
    }

    public void printAcademicEvaluation(Map<String, Course> courseDatabase) {
        this.printStudentInfo();
        System.out.println();
        System.out.println("Curriculum Evaluation:");

        System.out.printf("%-10s | %-25s | %-5s | %-5s | %-5s | %-5s | %-8s\n",
                        "COURSE ID", "COURSE NAME", "UNITS", "MID", "FIN", "AVE", "REMARKS");
        System.out.println("------------------------------------------------------");

        for (Map.Entry<String, Double[]> entry : this.studentGradesMap.entrySet()) {
            String courseID = entry.getKey();
            Double[] grades = entry.getValue();

            Course course = courseDatabase.get(courseID);
            String courseName = (course != null) ? course.getCourseName() : "Unknown Course";
            Double courseUnits = (course != null) ? course.getCourseUnits() : 0.0;

            Double midterm = grades[0];
            Double finalExam = grades[1];
            Double rawFinalGrade = Grade.calculateRawFinalGrade(midterm, finalExam);
            Double roundedFinalGrade = Grade.roundToGradeScale(rawFinalGrade);
            String remarks = Grade.getRemarks(roundedFinalGrade);

            System.out.printf("%-10s | %-25s | %-5.1f | %-5.2f | %-5.2f | %-5.2f | %-8s\n",
                    courseID, courseName, courseUnits, midterm, finalExam, roundedFinalGrade, remarks);
        }
        System.out.println("------------------------------------------------------\n");
    }

    public void saveGradesToFile(Map<String, Course> courseDatabase) {
        GradeFileMethods.saveStudentGradesToFile(this, courseDatabase);
    }

    public static Integer getCurrentSchoolYear() {
        return studentYear;
    }
    
    public static Integer getCurrentStudentCount() {
        return studentCount;
    }

    public static Integer getDefaultCurrentSchoolYear() {
        return defaultStudentYear;
    }

    public static Integer getDefaultCurrentSchoolCount() {
        return defaultStudentCount;
    }

    public static void setCurrentSchoolYear(Integer newStudentYear) {
        studentYear = newStudentYear;
    }

    public static void setCurrentStudentCount(Integer newStudentCount)  {
        studentCount = newStudentCount;
    }

    public String getStudentID() {
        return this.studentID;
    }

    public String getStudentCompleteName() {
        return this.studentCompleteName;
    }

    public String getStudentSection() {
        return this.studentSection;
    }

    public String getStudentContactNumber() {
        return this.studentContactNumber;
    }

    public String getStudentEmailAddress() {
        return this.studentEmailAddress;
    }

    public String getStudentCompleteAddress() {
        return this.studentCompleteAddress;
    }

    public Long getStudentMiddleNameWordCount() {
        return this.studentMiddleNameWordCount;
    }

    public void setStudentFirstName(String studentFirstName) {
        this.studentFirstName = studentFirstName;
    }

    public void setStudentMiddleName(String studentMiddleName) {
        this.studentMiddleName = studentMiddleName;
    }

    public void setStudentLastName(String studentLastName) {
        this.studentLastName = studentLastName;
    }

    public void setCompleteName() {
        this.studentCompleteName = String.format("%s, %s %s", this.studentLastName, this.studentFirstName, this.studentMiddleName);
    }

    public void setStudentSection(String studentSection) {
        this.studentSection = studentSection;
    }

    public void setStudentContactNumber(String studentContactNumber) {
        this.studentContactNumber = studentContactNumber;
    }

    public void setStudentEmailAddress(String studentEmailAddress) {
        this.studentEmailAddress = studentEmailAddress;
    }

    public void setStudentBarangay(String studentBarangay) {
        this.studentBarangay = studentBarangay;
    }

    public void setStudentMunicipality(String studentMunicipality) {
        this.studentMunicipality = studentMunicipality;
    }

    public void setStudentProvince(String studentProvince) {
        this.studentProvince = studentProvince;
    }

    public void setCompleteAddress() {
        this.studentCompleteAddress = String.format("%s, %s, %s", this.studentBarangay, this.studentMunicipality, this.studentProvince);
    }

    public void setStudentMiddleNameCount() {
        this.studentMiddleNameWordCount = this.studentMiddleName.chars().filter(ch -> ch == ' ').count() + 1;
    }

    public void printStudentInfo() {
        System.out.println("\nStudent Profile for " + this.studentID);
        System.out.println("  Name   : " + this.studentCompleteName);
        System.out.println("  Section: " + this.studentSection);
        System.out.println("  Address: " + this.studentCompleteAddress);
        System.out.println("  Contact: " + this.studentContactNumber);
        System.out.println("  Email  : " + this.studentEmailAddress);
    }
}
