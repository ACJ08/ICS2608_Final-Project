/**
 *
 * @author Predetor
 */
package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GradeManager {

    // Inner class to store grade details
    public static class GradeEntry {
        private String studentUsername;
        private String subjectName;
        private String description;
        private int lecUnits;
        private int labUnits;
        private int prelims;
        private int finals;

        public GradeEntry(String studentUsername, String subjectName, String description,
                          int lecUnits, int labUnits, int prelims, int finals) {
            this.studentUsername = studentUsername;
            this.subjectName = subjectName;
            this.description = description;
            this.lecUnits = lecUnits;
            this.labUnits = labUnits;
            this.prelims = prelims;
            this.finals = finals;
        }

        // Getters and setters
        public String getStudentUsername() { return studentUsername; }
        public String getSubjectName() { return subjectName; }
        public String getDescription() { return description; }
        public int getLecUnits() { return lecUnits; }
        public int getLabUnits() { return labUnits; }
        public int getPrelims() { return prelims; }
        public void setPrelims(int prelims) { this.prelims = prelims; }
        public int getFinals() { return finals; }
        public void setFinals(int finals) { this.finals = finals; }
    }

    public Map<String, List<GradeEntry>> gradesByStudent = new HashMap<>();
    public Map<String, List<String>> subjectsByProfessor = new HashMap<>();
    
    // Method to initialize data
    public void initializeData() {
        // Add professors and subjects
        addSubjectToProfessor("prof1", "ELE SMD");
        addSubjectToProfessor("prof2", "ICS2607");
                addSubjectToProfessor("prof3", "ICS2608");
        addSubjectToProfessor("prof3", "CS 2614");
        addSubjectToProfessor("prof4", "CS 2615");
        addSubjectToProfessor("prof4", "CS 2616");
        addSubjectToProfessor("prof5", "THY 3");
        addSubjectToProfessor("prof5", "PATH-FIT3");

        // Add students and their grades
        addGrade("student1", "ELE SMD", "SOCIAL MEDIA DYNAMICS", 3, 0, 
                95, 91);
        addGrade("student1", "ICS2607", "INFORMATION MANAGEMENT", 3, 1, 
                95, 93);
        addGrade("student1", "ICS2608", "APPLICATIONS DEVELOPMENT AND EMERGING TECHNOLOGIES 1 (WEB-FRONT-END)", 2, 1, 
                79, 93);
        addGrade("student1", "CS 2614", "COLLEGE CALCULUS FOR COMPUTING SCIENCES", 3, 0, 
                88, 90);
        addGrade("student1", "CS 2615", "DESIGN AND ANALYSIS OF ALGORITHMS", 3, 0, 
                93, 94);
        addGrade("student1", "CS 2616", "THEORY OF AUTOMATA", 3, 0, 
                85, 90);
        addGrade("student1", "THY 3", "CHRISTIAN VISION OF THE CHURCH IN SOCIETY", 3, 0, 
                87, 73);
        addGrade("student1", "PATH-FIT3", "PHYSICAL ACTIVITIES TOWARD HEALTH AND FITNESS IN DANCE AND RECREATIONAL ACTIVITIES", 2, 0, 
                95, 95);
        
        // Hardcoded grades for student2
        addGrade("student2", "ELE SMD", "SOCIAL MEDIA DYNAMICS", 3, 0, 85, 90);
        addGrade("student2", "ICS2607", "INFORMATION MANAGEMENT", 3, 1, 88, 92);
        addGrade("student2", "ICS2608", "APPLICATIONS DEVELOPMENT AND EMERGING TECHNOLOGIES 1 (WEB-FRONT-END)", 2, 1, 83, 89);
        addGrade("student2", "CS 2614", "COLLEGE CALCULUS FOR COMPUTING SCIENCES", 3, 0, 78, 85);
        addGrade("student2", "CS 2615", "DESIGN AND ANALYSIS OF ALGORITHMS", 3, 0, 91, 94);
        addGrade("student2", "CS 2616", "THEORY OF AUTOMATA", 3, 0, 86, 93);
        addGrade("student2", "THY 3", "CHRISTIAN VISION OF THE CHURCH IN SOCIETY", 3, 0, 80, 87);
        addGrade("student2", "PATH-FIT3", "PHYSICAL ACTIVITIES TOWARD HEALTH AND FITNESS IN DANCE AND RECREATIONAL ACTIVITIES", 2, 0, 82, 88);

        // Hardcoded grades for student3
        addGrade("student3", "ELE SMD", "SOCIAL MEDIA DYNAMICS", 3, 0, 78, 83);
        addGrade("student3", "ICS2607", "INFORMATION MANAGEMENT", 3, 1, 80, 85);
        addGrade("student3", "ICS2608", "APPLICATIONS DEVELOPMENT AND EMERGING TECHNOLOGIES 1 (WEB-FRONT-END)", 2, 1, 77, 82);
        addGrade("student3", "CS 2614", "COLLEGE CALCULUS FOR COMPUTING SCIENCES", 3, 0, 72, 80);
        addGrade("student3", "CS 2615", "DESIGN AND ANALYSIS OF ALGORITHMS", 3, 0, 90, 93);
        addGrade("student3", "CS 2616", "THEORY OF AUTOMATA", 3, 0, 84, 89);
        addGrade("student3", "THY 3", "CHRISTIAN VISION OF THE CHURCH IN SOCIETY", 3, 0, 75, 81);
        addGrade("student3", "PATH-FIT3", "PHYSICAL ACTIVITIES TOWARD HEALTH AND FITNESS IN DANCE AND RECREATIONAL ACTIVITIES", 2, 0, 79, 86);

        // Hardcoded grades for student4
        addGrade("student4", "ELE SMD", "SOCIAL MEDIA DYNAMICS", 3, 0, 90, 95);
        addGrade("student4", "ICS2607", "INFORMATION MANAGEMENT", 3, 1, 92, 96);
        addGrade("student4", "ICS2608", "APPLICATIONS DEVELOPMENT AND EMERGING TECHNOLOGIES 1 (WEB-FRONT-END)", 2, 1, 85, 90);
        addGrade("student4", "CS 2614", "COLLEGE CALCULUS FOR COMPUTING SCIENCES", 3, 0, 88, 93);
        addGrade("student4", "CS 2615", "DESIGN AND ANALYSIS OF ALGORITHMS", 3, 0, 94, 97);
        addGrade("student4", "CS 2616", "THEORY OF AUTOMATA", 3, 0, 91, 94);
        addGrade("student4", "THY 3", "CHRISTIAN VISION OF THE CHURCH IN SOCIETY", 3, 0, 86, 91);
        addGrade("student4", "PATH-FIT3", "PHYSICAL ACTIVITIES TOWARD HEALTH AND FITNESS IN DANCE AND RECREATIONAL ACTIVITIES", 2, 0, 88, 92);

        // Hardcoded grades for student5
        addGrade("student5", "ELE SMD", "SOCIAL MEDIA DYNAMICS", 3, 0, 81, 85);
        addGrade("student5", "ICS2607", "INFORMATION MANAGEMENT", 3, 1, 87, 91);
        addGrade("student5", "ICS2608", "APPLICATIONS DEVELOPMENT AND EMERGING TECHNOLOGIES 1 (WEB-FRONT-END)", 2, 1, 80, 84);
        addGrade("student5", "CS 2614", "COLLEGE CALCULUS FOR COMPUTING SCIENCES", 3, 0, 79, 82);
        addGrade("student5", "CS 2615", "DESIGN AND ANALYSIS OF ALGORITHMS", 3, 0, 89, 92);
        addGrade("student5", "CS 2616", "THEORY OF AUTOMATA", 3, 0, 85, 88);
        addGrade("student5", "THY 3", "CHRISTIAN VISION OF THE CHURCH IN SOCIETY", 3, 0, 78, 83);
        addGrade("student5", "PATH-FIT3", "PHYSICAL ACTIVITIES TOWARD HEALTH AND FITNESS IN DANCE AND RECREATIONAL ACTIVITIES", 2, 0, 81, 86);

        // Sort gradesByStudent by student username
        sortGradesByStudent();

    }

    // Add a subject to a professor
    public void addSubjectToProfessor(String professorUsername, String subjectName) {
        subjectsByProfessor.putIfAbsent(professorUsername, new ArrayList<>());
        subjectsByProfessor.get(professorUsername).add(subjectName);
    }

    // Add a grade entry for a student
    public void addGrade(String studentUsername, String subjectName, String description,
                         int lecUnits, int labUnits, int prelims, int finals) {
        gradesByStudent.putIfAbsent(studentUsername, new ArrayList<>());
        gradesByStudent.get(studentUsername).add(
            new GradeEntry(studentUsername, subjectName, description, lecUnits, labUnits, prelims, finals)
        );
    }

    // Get grades for a professor's subject
    public List<GradeEntry> getGradesForSubject(String professorUsername, String subjectName) {
        List<GradeEntry> grades = new ArrayList<>();
        for (List<GradeEntry> studentGrades : gradesByStudent.values()) {
            for (GradeEntry grade : studentGrades) {
                if (grade.getSubjectName().equals(subjectName) &&
                    subjectsByProfessor.getOrDefault(professorUsername, new ArrayList<>()).contains(subjectName)) {
                    grades.add(grade);
                }
            }
        }
        return grades;
    }

    // Modify grades for a specific student and subject
    public void updateGrade(String studentUsername, String subjectName, int newPrelims, int newFinals) {
        List<GradeEntry> studentGrades = gradesByStudent.get(studentUsername);
        if (studentGrades != null) {
            for (GradeEntry grade : studentGrades) {
                if (grade.getSubjectName().equals(subjectName)) {
                    grade.setPrelims(newPrelims);
                    grade.setFinals(newFinals);
                }
            }
        }
    }
    
    // Get grades for a specific student
    public List<GradeEntry> getGradesForStudent(String studentUsername) {
        return gradesByStudent.getOrDefault(studentUsername, new ArrayList<>());
    }

    // Get subjects taught by a professor
    public List<String> getSubjectsByProfessor(String professorUsername) {
        return subjectsByProfessor.getOrDefault(professorUsername, new ArrayList<>());
    }
    
        // Sort the gradesByStudent map by student username
    public void sortGradesByStudent() {
        gradesByStudent = gradesByStudent.entrySet()
            .stream()
            .sorted(Map.Entry.comparingByKey()) // Sort by student username
            .collect(Collectors.toMap(
                Map.Entry::getKey,               // Keep the student username as the key
                Map.Entry::getValue,             // Keep the grade entries as the value
                (e1, e2) -> e1,                 // No merging needed
                LinkedHashMap::new              // Use LinkedHashMap to preserve the insertion order
            ));
    }
    
}



