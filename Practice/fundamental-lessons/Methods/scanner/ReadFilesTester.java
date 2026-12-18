import java.io.IOException;
import java.util.ArrayList;

public class ReadFilesTester {
    public static void main(String[] args) throws IOException {

        // ReadFiles.printFirstRecord("grades.txt");
        // ReadFiles.printAllLines("grades.txt");
        // ReadFiles.fileContains("lorem.txt", "dolore");
        ReadFiles.countLines("lorem.txt");
        ReadFiles.countTokens("lorem.txt");
        ReadFiles.countTokensLongerThan("grades.txt", 4);
        ReadFiles.topStudent("grades.txt");
        ReadFiles.printRecords("grades.txt");
        ArrayList<Integer> scores = ReadFiles.readScores("grades.txt");
        ReadFiles.averageScore(scores);
        ArrayList<String> goodName = ReadFiles.passing("grades.txt", 90);
        ReadFiles.receipt("microcenter.txt");
        ReadFiles.deadParts("bench_test.txt", "motor");

    }
}