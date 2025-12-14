public class PersonManualTest
{
    public static void main(String[] args)
    {
        System.out.println("PERSON MANUAL TESTS");

        Person p = new Person("Jane", "Doe", "123", "Dr.", 1995);

        test("Full Name", "Jane Doe", p.fullName());
        p.setTitle("Prof.");
        test("Formal Name", "Prof. Jane Doe", p.formalName());
        test("Age in 2025", 30, p.getAge(2025));
        test("CSV", "Jane,Doe,123,Prof.,1995", p.toCSV());

        Person p2 = new Person("X", "Y", "123");
        test("Equals", true, p.equals(p2));

        System.out.println("END PERSON TESTS");
    }

    private static void test(String label, Object expected, Object actual)
    {
        System.out.println(label);
        System.out.println("Expected: " + expected);
        System.out.println("Actual  : " + actual);
        System.out.println(expected.equals(actual) ? "PASS \n" : "FAIL \n");
    }
}