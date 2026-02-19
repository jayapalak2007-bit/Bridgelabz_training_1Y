import java.util.Scanner;

import static com.GLA.Level3.BMI.calculateBMI;
import static com.GLA.Level3.BMI.display;
import static com.GLA.Level3.Frequency2.findFrequency;
import static com.GLA.Level3.NonRepeating.findFirstNonRepeating;
import static com.GLA.Level3.Unique.findUnique;

public class Runner {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            double[][] data = new double[10][2];

            for (int i = 0; i < 10; i++) {
                System.out.println("\nPerson " + (i + 1));
                System.out.print("Enter Weight (kg): ");
                data[i][0] = sc.nextDouble();
                System.out.print("Enter Height (cm): ");
                data[i][1] = sc.nextDouble();
            }

            String[][] result = calculateBMI(data);
            display(result);


        }
    }


public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.print("Enter text: ");
    String text = sc.nextLine();

    char[] result = findUnique(text);

    System.out.println("Unique Characters:");

    for (int i = 0; i < result.length; i++) {
        if (result[i] != '\0')
            System.out.print(result[i] + " ");


        {

            Scanner s1 = new Scanner(System.in);

            System.out.print("Enter text: ");
            String Text = s1.nextLine();

            char Result = findFirstNonRepeating(text);

            if (Result != '\0')
                System.out.println("First Non-Repeating Character: " + Result);
            else
                System.out.println("No Non-Repeating Character Found");


        }


        {

            Scanner s2 = new Scanner(System.in);

            System.out.print("Enter text: ");
            String Text = s2.nextLine();

            String[][] Result = findFrequency(text);

            System.out.println("\nCharacter\tFrequency");

            for (int j = 0; j < Result.length; j++) {
                System.out.println(Result[j][0] + "\t\t" + Result[j][1]);
            }


        }


        {

            Scanner s3 = new Scanner(System.in);

            System.out.print("Enter text: ");
            String Text = s3.nextLine();

            String[][] Result = findFrequency(text);

            System.out.println("\nCharacter Frequencies:");

            for (int k = 0; k < Result.length; k++) {
                System.out.println(Result[i]);
            }


        }
    }
}