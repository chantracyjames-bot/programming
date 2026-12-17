package tracy.student_record;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

public class GradeFileMethods {
    private static final File studentGradesDatabase = new File ("student_grades.txt");

    public static void saveStudentGradesToFile(Student student, Map<String, Course> courseDatabase) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(studentGradesDatabase, true))) {
            Map<String, Double[]> gradesMap = student.getStudentGradesMap();

            for (Map.Entry<String, Double[]> entry : gradesMap.entrySet()) {
                String courseID = entry.getKey();
                Double[] grades = entry.getValue();

                Double midterm = grades[0];
                Double finalExam = grades[1];
                Double rawFinal = Grade.calculateRawFinalGrade(midterm, finalExam);
                Double roundedFinal = Grade.roundToGradeScale(rawFinal);
                String remarks = Grade.getRemarks(roundedFinal);

                // format: StudentID_CourseID_Midterm_FinalExam_FinalGrade_Remarks
                String recordLine = String.format("%s_%s_%.2f_%.2f_%.2f_%s",
                        student.getStudentID(),
                        courseID,
                        midterm,
                        finalExam,
                        roundedFinal,
                        remarks);

                writer.write(recordLine);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("\\033[31mError\\033[0m: Problem encountered while saving grades to file: " + e.getMessage());
        }
    }

    public static void loadGradesFromFile(TreeMap<String, Student> studentRecords) {
        if (!studentGradesDatabase.exists()) {
            System.out.println("NOTE: No existing grades file found, skipping...");
            return;
        }

        int loadedCount = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(studentGradesDatabase))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                // Split using underscore delimiter
                String[] tokens = line.split("_");
                if (tokens.length >= 4) {
                    String studentID = tokens[0];
                    String courseID = tokens[1];
                    Double midterm = Double.parseDouble(tokens[2]);
                    Double finalExam = Double.parseDouble(tokens[3]);

                    Student student = studentRecords.get(studentID);
                    if (student != null) {
                        student.addCourseGrade(courseID, midterm, finalExam);
                        loadedCount++;
                    }
                }
            }

            System.out.println("\n-----{[[ Loadinng Student Grades ]]}-----");
            System.out.println("Successfully loaded " + loadedCount + " course grade record(s) from ");
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading grades from file: " + e.getMessage());
        }
    }
}
