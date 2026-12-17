package tracy.student_record;

import java.util.TreeSet;

public class Course {
    private static TreeSet<String> courseIDs = new TreeSet<>();
    private static Boolean isInitialized = false;
    private String courseID;
    private String courseName;
    private Double courseUnits;

    public Course(String courseID, String courseName, Double courseUnits) {
        this.courseID = courseID;
        this.courseName = courseName;
        this.courseUnits = courseUnits;

        if (isInitialized) {
            CourseFileMethods.saveCourseProfileToFile(this);
        }
        System.out.printf("Course named %s, with units of %.1f, has been added with ID of %s\n", this.courseName, this.courseUnits, this.courseID);

        courseIDs.add(this.courseID);
    }

    public static void initializeCourseDatabase() {
        if (!isInitialized) {
            System.out.println("\n---{[[ Initializing Course Database ]]}---");
            CourseFileMethods.initializeDatabase();
            isInitialized = true;
        }
    }

    public static Boolean checkIfCourseExists(String course) {
        return courseIDs.contains(course);
    }

    public String getCourseID() {
        return this.courseID;
    }
    
    public String getCourseName() {
        return this.courseName;
    }

    public Double getCourseUnits() {
        return this.courseUnits;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCourseUnits(Double courseUnits) {
        this.courseUnits = courseUnits;
    }

    public void printCourseInfo() {
        System.out.println("\nCourse Profile for " + this.courseID);
        System.out.println("  Name : " + this.courseName);
        System.out.println("  Units: " + this.courseUnits);
    }
}
