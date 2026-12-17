package tracy.student_record;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

public class Relationship {
    private static Boolean isUnaryInitialized = false;
    private static Boolean isBinaryInitialized = false;

    public static void initializeUnaryDatabase() {
        if (!isUnaryInitialized) {
            System.out.println("\n---{[[ Loading Unary Relationships ]]}---");

            RelationshipFileMethods.loadUnaryRelationshipsFromFile();

            isUnaryInitialized = true;
        }
    }

    public static void initializeBinaryDatabase() {
        if (!isBinaryInitialized) {
            System.out.println("\n---{[[ Loading Binary Relationships ]]}---");

            RelationshipFileMethods.loadBinaryRelationshipsFromFile();

            isBinaryInitialized = true;
        }
    }

    // unary relationships
    class UnaryRelationship {
        private static TreeMap<String, List<String>> prerequisitesOfMap = new TreeMap<String, List<String>>();
        private static TreeMap<String, List<String>> prerequisiteForMap = new TreeMap<String, List<String>>();

        public static void addRelationship(String targetCourseId, String prerequisiteCourseID) {
            if (targetCourseId.equals(prerequisiteCourseID)) {
                System.out.println("Error: A course cannot be a prerequisite of itself.");
                return;
            }

            prerequisitesOfMap.putIfAbsent(targetCourseId, new ArrayList<>());
            if (!prerequisitesOfMap.get(targetCourseId).contains(prerequisiteCourseID)) {
                prerequisitesOfMap.get(targetCourseId).add(prerequisiteCourseID);
            }

            prerequisiteForMap.putIfAbsent(prerequisiteCourseID, new ArrayList<>());
            if (!prerequisiteForMap.get(prerequisiteCourseID).contains(targetCourseId)) {
                prerequisiteForMap.get(prerequisiteCourseID).add(targetCourseId);
            }
            
            System.out.println("Successfully linked: " + prerequisiteCourseID + " is now a prerequisite for " + targetCourseId);
        }

        public static void displayPrerequisiteFor(String targetCourseID) {
            if (prerequisiteForMap.containsKey(targetCourseID)) {
                List<String> courses = prerequisiteForMap.get(targetCourseID);
                
                if (!courses.isEmpty()) { 
                    for (String course : courses) {
                        System.out.println(course + " is a prerequisite for " + targetCourseID + ".");
                    }
                } else {
                    System.out.println("Note: " + targetCourseID + " has no prerequisites.");
                }
            } else {
                System.out.println("Note: " + targetCourseID + " has no prerequisites.");
            }
        }

        public static void displayPrerequisiteOf(String targetCourseID) {
            if (prerequisitesOfMap.containsKey(targetCourseID)) {
                List<String> courses = prerequisitesOfMap.get(targetCourseID);
                
                if (!courses.isEmpty()) {
                    for (String course : courses) {
                        System.out.println(targetCourseID + " is a prerequisite of " + course + ".");
                    }
                } else {
                    System.out.println("Note: " + targetCourseID + " is not a prerequisite of any course.");
                }
            } else {
                System.out.println("Note: " + targetCourseID + " is not a prerequisite of any course.");
            }
        }

        public List<String> getPrerequisitesOf(String courseId) {
            return prerequisitesOfMap.getOrDefault(courseId, new ArrayList<>());
        }

        public List<String> getWhatThisIsAPrerequisiteFor(String courseId) {
            return prerequisiteForMap.getOrDefault(courseId, new ArrayList<>());
        }

        public static TreeMap<String, List<String>> getPrerequisiteOfMap() {
            return prerequisitesOfMap;
        }

    }

    // binary relationships
    class BinaryRelationship {
        private static TreeMap<String, List<String>> studentCoursesMap = new TreeMap<>();
        private static TreeMap<String, List<String>> courseStudentsMap = new TreeMap<>();

        public static void addEnrollment(String studentId, String courseId) {
            if (studentId == null || courseId == null || studentId.trim().isEmpty() || courseId.trim().isEmpty()) {
                System.out.println("Error: Student ID and Course ID cannot be null or empty.");
                return;
            }

            studentCoursesMap.putIfAbsent(studentId, new ArrayList<>());
            if (!studentCoursesMap.get(studentId).contains(courseId)) {
                studentCoursesMap.get(studentId).add(courseId);
            }

            courseStudentsMap.putIfAbsent(courseId, new ArrayList<>());
            if (!courseStudentsMap.get(courseId).contains(studentId)) {
                courseStudentsMap.get(courseId).add(studentId);
            }
            
            System.out.println("Successfully enrolled: Student " + studentId + " is now in Course " + courseId);
        }

        public static void displayCoursesForStudent(String studentId) {
            if (studentCoursesMap.containsKey(studentId)) {
                List<String> courses = studentCoursesMap.get(studentId);
                
                if (!courses.isEmpty()) { 
                    for (String course : courses) {
                        System.out.println("Student " + studentId + " is enrolled in " + course + ".");
                    }
                } else {
                    System.out.println("Note: Student " + studentId + " is not enrolled in any courses.");
                }
            } else {
                System.out.println("Note: Student " + studentId + " is not enrolled in any courses.");
            }
        }

        public static void displayStudentsInCourse(String courseId) {
            if (courseStudentsMap.containsKey(courseId)) {
                List<String> students = courseStudentsMap.get(courseId);
                
                if (!students.isEmpty()) {
                    for (String student : students) {
                        System.out.println("Course " + courseId + " has student " + student + ".");
                    }
                } else {
                    System.out.println("Note: Course " + courseId + " has no students enrolled.");
                }
            } else {
                System.out.println("Note: Course " + courseId + " has no students enrolled.");
            }
        }

        public List<String> getCoursesForStudent(String studentId) {
            return studentCoursesMap.getOrDefault(studentId, new ArrayList<>());
        }

        public List<String> getStudentsInCourse(String courseId) {
            return courseStudentsMap.getOrDefault(courseId, new ArrayList<>());
        }

        public static TreeMap<String, List<String>> getStudentCoursesMap() {
            return studentCoursesMap;
        }

        public static TreeMap<String, List<String>> getCourseStudentsMap() {
            return courseStudentsMap;
        }
    }

}