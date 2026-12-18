package networkassignment.pkg10;

public class Student {

    public int id;
    public String name;
    public String email;
    public String department;

    public Student(int id, String name,
            String email, String department) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
    }

    @Override
    public String toString() {

        return id + " | " + name + " | "
                + email + " | " + department;
    }
}