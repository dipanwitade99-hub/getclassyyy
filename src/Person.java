import java.util.Calendar;
import java.util.Objects;


public class Person
{
    private String firstName;
    private String lastName;
    private final String ID;
    private String title;
    private int YOB;

    public Person(String firstName, String lastName, String ID, String title, int YOB)
    {
        this.firstName = firstName;
        this.lastName = lastName;
        this.ID = ID;
        this.title = title;
        setYOB(YOB);
    }

    public Person(String firstName, String lastName, String ID)
    {
        this(firstName, lastName, ID, "", 2000);
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getID() { return ID; }
    public String getTitle() { return title; }
    public int getYOB() { return YOB; }


    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setTitle(String title) { this.title = title; }

    public void setYOB(int YOB)
    {
        if (YOB >= 1940 && YOB <= 2010)
            this.YOB = YOB;
    }

    public String fullName()
    {
        return firstName + " " + lastName;
    }

    public String formalName()
    {
        return title + " " + fullName();
    }

    public int getAge()
    {
        int year = Calendar.getInstance().get(Calendar.YEAR);
        return getAge(year);
    }

    public int getAge(int year)
    {
        return year - YOB;
    }

    public String toCSV()
    {
        return firstName + "," + lastName + "," + ID + "," + title + "," + YOB;
    }

    public String toJSON()
    {
        return "{\"firstName\":\"" + firstName +
                "\",\"lastName\":\"" + lastName +
                "\",\"ID\":\"" + ID +
                "\",\"title\":\"" + title +
                "\",\"YOB\":" + YOB + "}";
    }

    public String toXML()
    {
        return "<Person>" +
                "<FirstName>" + firstName + "</FirstName>" +
                "<LastName>" + lastName + "</LastName>" +
                "<ID>" + ID + "</ID>" +
                "<Title>" + title + "</Title>" +
                "<YOB>" + YOB + "</YOB>" +
                "</Person>";
    }

    @Override
    public String toString()
    {
        return formalName() + " (" + ID + ")";
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        if (!(obj instanceof Person)) return false;
        Person other = (Person) obj;
        return ID.equals(other.ID);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(ID);
    }
}
