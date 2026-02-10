public class ClassAverage {

    // Version 1 : Takes 2 double scores
    public static double calculateClassAverage(double score1, double score2) {
      double scoreAverage = (score1 + score2)/2.0;
      return scoreAverage;
    }

    //Version 2 : Takes 3 double scores
    public static double calculateClassAverage(double score1, double score2, double score3) {
        double scoreAverage = (score1 + score2 + score3)/3.0;
        return scoreAverage;
    }

    //Version 3 : Takes an array of double scores
    public static double calculateClassAverage(double[] scores) {
        if (scores == null || scores.length == 0) {
            return 0.0;
        }

        double sum = 0;
        for (double score : scores) {
            sum += score;
        }
        return sum / scores.length;
    }

}
