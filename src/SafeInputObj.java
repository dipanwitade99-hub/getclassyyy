import java.util.Scanner;

public class SafeInputObj
{
    private Scanner pipe;


    public SafeInputObj()
    {
        pipe = new Scanner(System.in);
    }


    public SafeInputObj(Scanner scanner)
    {
        pipe = scanner;
    }


    public String getNonZeroLenString(String prompt)
    {
        String input;
        do
        {
            System.out.print(prompt + ": ");
            input = pipe.nextLine();
        } while (input.isEmpty());
        return input;
    }


    public int getRangedInt(String prompt, int low, int high)
    {
        int val;
        while (true)
        {
            System.out.print(prompt + ": ");
            if (pipe.hasNextInt())
            {
                val = pipe.nextInt();
                pipe.nextLine(); // consume newline
                if (val >= low && val <= high)
                    return val;
            }
            else
            {
                pipe.nextLine();
            }
        }
    }


    public double getRangedDouble(String prompt, double low, double high)
    {
        double val;
        while (true)
        {
            System.out.print(prompt + ": ");
            if (pipe.hasNextDouble())
            {
                val = pipe.nextDouble();
                pipe.nextLine(); // consume newline
                if (val >= low && val <= high)
                    return val;
            }
            else
            {
                pipe.nextLine();
            }
        }
    }


    public boolean getYNConfirm(String prompt)
    {
        System.out.print(prompt + " (Y/N): ");
        return pipe.nextLine().trim().equalsIgnoreCase("Y");
    }
}
