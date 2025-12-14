public class ObjInputTest
{
    public static void main(String[] args)
    {
        SafeInputObj in = new SafeInputObj();

        String name = in.getNonZeroLenString("Enter name");
        int yob = in.getRangedInt("Enter YOB", 1940, 2010);
        boolean again = in.getYNConfirm("Continue");

        System.out.println("\nName: " + name);
        System.out.println("YOB: " + yob);
        System.out.println("Again: " + again);
    }
}
