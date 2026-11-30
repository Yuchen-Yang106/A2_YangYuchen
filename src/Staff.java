/**
 * Represents a staff member working at the theme park.
 */
public class Staff {
    private int staffId;
    private String name;
    private int age;
    private String position;

    public Staff(int staffId, String name, int age, String position) {
        this.staffId = staffId;
        this.name = name;
        this.age = age;
        this.position = position;
    }

    public int getStaffId() {
        return staffId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPosition() {
        return position;
    }

    // Perform inspection on any inspectable facility
    public void performInspection(Inspectable facility, String resultNote) {
        System.out.println("Staff " + name + " starts inspection.");
        facility.startInspection(resultNote);
    }

    @Override
    public String toString() {
        return "[Staff] ID: " + staffId + " | Name: " + name + " | Age: " + age + " | Position: " + position;
    }
}
