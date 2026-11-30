import java.util.Objects;

/**
 * Represents a park visitor, supports age-based sorting and equality check.
 */
public class Visitor implements Comparable<Visitor> {
    private int visitorId;
    private String name;
    private int age;
    private String phone;

    public Visitor(int visitorId, String name, int age, String phone) {
        this.visitorId = visitorId;
        this.name = name;
        this.age = age;
        this.phone = phone;
    }

    public int getVisitorId() {
        return visitorId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPhone() {
        return phone;
    }

    // Sort visitors by age
    @Override
    public int compareTo(Visitor other) {
        return Integer.compare(this.age, other.age);
    }

    // Two visitors are the same person if they share the same ID
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Visitor visitor = (Visitor) o;
        return visitorId == visitor.visitorId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(visitorId);
    }

    @Override
    public String toString() {
        return "[Visitor] ID: " + visitorId + " | Name: " + name + " | Age: " + age + " | Phone: " + phone;
    }
}

