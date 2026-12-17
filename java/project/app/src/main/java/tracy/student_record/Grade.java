package tracy.student_record;

public class Grade {

    // Valid academic grade scale
    private static final Double[] VALID_GRADES = {
        1.00, 1.25, 1.50, 1.75, 2.00, 2.25, 2.50, 2.75, 3.00, 5.00
    };

    // Computes raw final average from Midterm and Final Exam
    public static Double calculateRawFinalGrade(Double midterm, Double finalExam) {
        if (midterm == null || finalExam == null) return 0.0;
        return (midterm + finalExam) / 2.0;
    }

    // Rounds a raw final grade to the nearest valid academic scale grade
    public static Double roundToGradeScale(Double rawGrade) {
        if (rawGrade == null) return 5.00;

        Double closest = VALID_GRADES[0];
        Double minDiff = Math.abs(rawGrade - closest);

        for (int i = 1; i < VALID_GRADES.length; i++) {
            Double diff = Math.abs(rawGrade - VALID_GRADES[i]);
            if (diff < minDiff) {
                minDiff = diff;
                closest = VALID_GRADES[i];
            }
        }
        return closest;
    }

    // Evaluates remark based on rounded final grade
    public static String getRemarks(Double roundedFinalGrade) {
        if (roundedFinalGrade == null) return "FAILED";
        return (roundedFinalGrade <= 3.00) ? "PASSED" : "FAILED";
    }
}
