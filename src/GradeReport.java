public class GradeReport {
    public void executeGradeReport(double score){
        if(!validateScore(score)){
            System.out.println("Invalid score!");
            return;
        }

        else{
            char letterGrade = calculateLetterGrade(score);
            displayPeformanceMessage(letterGrade);

        }

    }
}
