import java.util.ArrayList;

public class WeatherData
{
    // Daily high temperatures, in order. Never null, no null elements.
    private ArrayList<Double> temps;


    public void cleanData(double low, double high)  {

        for (double i = temps.size() - 1; i > 0; i--) {
            if (temps.get(i) > high || < low) {
                temps.remove(i);
            }
        }
    }
    
    public int longestHotStreak(double limit) {

        int longest = temps.get(0);
        int current = temps.get(0);

        for (int i = 0; i < temps.size(); i++) {
            if (temps.get(i) > limit) {
                current++;
                if (current > longest) {
                    longest = current;
                }
                else {
                    current = 0;
                }
            }
        }
        return longest;
    }
        
}

