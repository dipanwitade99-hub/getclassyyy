import java.io.PrintWriter;
import java.util.ArrayList;

public class PersonGenerator
{
    public static void main(String[] args) throws Exception
    {
        SafeInputObj in = new SafeInputObj();
        ArrayList<Person> people = new ArrayList<>();

        boolean done = false;
        while (!done)
        {
            String fn = in.getNonZeroLenString("First Name");
            String ln = in.getNonZeroLenString("Last Name");
            String id = in.getNonZeroLenString("ID");
            String title = in.getNonZeroLenString("Title");
            int yob = in.getRangedInt("YOB", 1940, 2010);

            people.add(new Person(fn, ln, id, title, yob));
            done = !in.getYNConfirm("Add another?");
        }

        PrintWriter out = new PrintWriter("persons.csv");
        for (Person p : people)
            out.println(p.toCSV());
        out.close();
        System.out.println("Data saved to persons.csv");
    }
}
