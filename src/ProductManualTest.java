public class ProductManualTest
{
    public static void main(String[] args)
    {
        System.out.println("PRODUCT MANUAL TESTS");

        Product p = new Product("Laptop", "Gaming", "P1", 1200);
        test("Name", "Laptop", p.getName());

        p.setCost(999.99);
        test("Cost", 999.99, p.getCost());
        test("CSV", "Laptop,Gaming,P1,999.99", p.toCSV());

        Product p2 = new Product("X", "Y", "P1", 1);
        test("Equals", true, p.equals(p2));

        System.out.println("END PRODUCT TESTS");
    }

    private static void test(String label, Object expected, Object actual)
    {
        System.out.println(label + ": " +
                (expected.equals(actual) ? "PASS " : "FAIL "));
    }
}