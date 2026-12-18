import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.IOException;

public class ReadFiles {

    public static void printFirstRecord(String filename) throws IOException {

        // Scanner s = new Scanner(System.in);
        // System.out.print("Enter a name and a score");

        Scanner s = new Scanner(new File(filename));

        String name = s.next();
        int score = s.nextInt();

        System.out.println(name + " scored a " + score);

        s.close();
    }


    public static void printAllLines(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        // loop over all the lines; 
        while (s.hasNext()) {
            System.out.println(s.nextLine());
            //if i wanted to print all tokens, i'd use s.next()
        }
        s.close();
    }

     /* ===== CHECKPOINT 1: Searching a File =====
     * CHALLENGE:
     * Write fileContains(String filename, String target) that returns true if target
     * appears as a word anywhere in the file.
     * Example: lorem.txt, "dolor"  ->  true      lorem.txt, "cat"  ->  false
     * Tools:   hasNext(), next(), .equals(), boolean flag, close()
     * (Where can you put close() if you return as soon as you find it?)
     */

    public static boolean fileContains(String filename, String target) throws IOException {
        Scanner s = new Scanner(new File(filename));
        boolean found = false;

        while (s.hasNext()) {
            if (s.next().equals(target)) {
                found = true;
                
            } 
        }
        s.close();
        return found;
    }

    //count all the lines. we'll use a cumulator. nextline() will be used within the loop
    public static int countLines(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        int count = 0;
        while (s.hasNext()) {
            s.nextLine();
            count++;
        }
        s.close();
        System.out.println(count);
        return count;
    }

    public static int countTokens(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        int count = 0;
        while (s.hasNext()) {
            s.next();
            count++;
        }
        s.close();
        System.out.println(count);
        return count;
    }

    public static int countTokensLongerThan(String filename, int minLength) throws IOException {
        Scanner s = new Scanner(new File(filename));
        int count = 0;
        while (s.hasNext()) {
            String token = s.next();
            if (token.length() > minLength){
                count++;
            }
        }
        s.close();
        System.out.println(count);
        return count;
    }

    /* ===== CHECKPOINT 3: Max Tracking =====
     * CHALLENGE:
     * Write topStudent(String filename) that returns the NAME of the highest score.
     * Example: [Ada 92, Grace 88, Alan 75, Katherine 97]  ->  "Katherine"
     * Tools:   next(), nextInt(), max tracking, a variable to remember the best name
     */

    public static String topStudent(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        int maxGrade = 0;
        String bestName = "";
        while (s.hasNext()) {
            String name = s.next();
            int token = s.nextInt();
            
            if (token > maxGrade){
                maxGrade = token;
                bestName = name;
            }
        }
        s.close();
        System.out.println(bestName);
        return bestName;
    }

    public static void printRecords(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));

        while (s.hasNext()) {
            String line = s.nextLine();
            String[] parts = line.split(" ");
            String name = parts[0];
            int score = Integer.parseInt(parts[1]);
            System.out.println(name + " ---> " + (score + 3) + " with curve.");
            
        }
        s.close();
    }  

    public static ArrayList<Integer> readScores(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        ArrayList<Integer> scores = new ArrayList<Integer>();
        while (s.hasNext()) {
            s.next();
            scores.add(s.nextInt());
        }
        s.close();
        System.out.println(scores);
        return scores;
    }

    public static double averageScore(ArrayList<Integer> scores) {
        int sum = 0;

        for (int score : scores) {
            sum += score;
        }

        return (double) sum / scores.size();

    }

    public static ArrayList<String> passing(String filename,int cutoff) throws IOException {
        Scanner s = new Scanner(new File(filename));
        ArrayList<String> goodName = new ArrayList<String>();
        while (s.hasNext()) {
            String name = s.next();
            int grade = s.nextInt();
            
            if (grade >= cutoff){
                goodName.add(name);
            }
        }
        s.close();
        System.out.println(goodName);
        return goodName;
    }

    // challenge 4 with John Marran and Nate Ventura
    public static double receipt(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        double total = 0.0;
        
        while (s.hasNext()) {
            String item = s.next();
            double cost = s.nextDouble();
            int num = s.nextInt();

            total += (num*cost);
        }
        s.close();
        System.out.println(total);
        return total;
    }

    // Challenge Bench Test with John Marran and Nate Ventura
    public static ArrayList<String> deadParts(String filename, String category) throws IOException {
        Scanner s = new Scanner(new File(filename));
        ArrayList<String> sameCategory = new ArrayList<String>();
        while (s.hasNext()) {
            String part = s.next();
            String type = s.next();
            boolean works = s.nextBoolean();
            if (works) {
                System.out.println(part + " [" + type + "] " + " OK");
            }
            else {
                System.out.println(part + " [" + type + "] " + " DEAD");
            }
            if (type.equals(category) && works == false) {
                sameCategory.add(part);
            }

        }
        s.close();
        System.out.println(sameCategory);
        return sameCategory;
        
    }

}