import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args) throws FileNotFoundException
    {
        File f = new File("Scoreboard.txt");
        Scanner s = new Scanner(f);

        int redWins = 0;
        int orangeWins = 0;
        int yellowWins = 0;
        int greenWins = 0;
        int blueWins = 0;
        int indigoWins = 0;
        int violetWins = 0;

        while (s.hasNextLine())
        {
            String line = s.nextLine();
            Scanner lineScanner = new Scanner(line);

            String team1 = lineScanner.next();
            String team2 = lineScanner.next();

            int score1 = 0;
            int score2 = 0;
            boolean team1Active = true;

            while (lineScanner.hasNextInt())
            {
                int points = lineScanner.nextInt();
                if (points > 0)
                {
                    if (team1Active) score1 += points;
                    else score2 += points;
                }
                else
                {
                    team1Active = !team1Active;
                }
            }

            if (score1 > score2)
            {
                if (team1.equals("Red")) redWins++;
                else if (team1.equals("Orange")) orangeWins++;
                else if (team1.equals("Yellow")) yellowWins++;
                else if (team1.equals("Green")) greenWins++;
                else if (team1.equals("Blue")) blueWins++;
                else if (team1.equals("Indigo")) indigoWins++;
                else if (team1.equals("Violet")) violetWins++;
            }
            else if (score2 > score1)
            {
                if (team2.equals("Red")) redWins++;
                else if (team2.equals("Orange")) orangeWins++;
                else if (team2.equals("Yellow")) yellowWins++;
                else if (team2.equals("Green")) greenWins++;
                else if (team2.equals("Blue")) blueWins++;
                else if (team2.equals("Indigo")) indigoWins++;
                else if (team2.equals("Violet")) violetWins++;
            }

            lineScanner.close();
        }

        s.close();

        System.out.println("Red: " + redWins);
        System.out.println("Orange: " + orangeWins);
        System.out.println("Yellow: " + yellowWins);
        System.out.println("Green: " + greenWins);
        System.out.println("Blue: " + blueWins);
        System.out.println("Indigo: " + indigoWins);
        System.out.println("Violet: " + violetWins);
    }
}
