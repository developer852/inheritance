public class Main {

    public static void main(String[] args) {

        // Creating Student object
        Student s1 = new Student(
                "Devika",
                "Pune",
                "Computer Engineering",
                4,
                75000
        );

        System.out.println("STUDENT");
        System.out.println("Name    : " + s1.getName());
        System.out.println("Address : " + s1.getAddress());
        System.out.println("Program : " + s1.getProgram());
        System.out.println("Year    : " + s1.getYear());
        System.out.println("Fee     : " + s1.getFee());

        System.out.println();

        // Creating Staff object
        Staff st1 = new Staff(
                "Rahul",
                "Mumbai",
                "ABC College",
                50000
        );

        System.out.println("STAFF");
        System.out.println("Name    : " + st1.getName());
        System.out.println("Address : " + st1.getAddress());
        System.out.println("School  : " + st1.getSchool());
        System.out.println("Pay     : " + st1.getPay());

        System.out.println();

        // toString()
        System.out.println(s1);
        System.out.println(st1);
    }
}