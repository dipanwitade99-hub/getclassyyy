import java.io.PrintWriter;
import java.util.ArrayList;

public class ProductGenerator
{
    public static void main(String[] args) throws Exception
    {
        SafeInputObj in = new SafeInputObj();
        ArrayList<Product> products = new ArrayList<>();

        boolean done = false;
        while (!done)
        {
            String name = in.getNonZeroLenString("Product Name");
            String desc = in.getNonZeroLenString("Description");
            String id = in.getNonZeroLenString("ID");
            double cost = in.getRangedDouble("Cost", 0.01, 100000.0);

            products.add(new Product(name, desc, id, cost));
            done = !in.getYNConfirm("Add another?");
        }

        PrintWriter out = new PrintWriter("products.csv");
        for (Product p : products)
            out.println(p.toCSV());
        out.close();
    }
}
