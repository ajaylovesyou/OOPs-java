

class Employee {
    int id;
    String name;

    public void printDetails() {
        System.out.println("My id is : " + id);
        System.out.println("My name is :" + name);
    }

    public class ObjectOrientedPrograming {
        public static void main(String[] args) {
            System.out.println("This is our custom class");
            Employee ajay = new Employee(); // Instantiating a new Employee object:
            Employee kaushal = new Employee(); // Instantiating a new Employee object:

            // Setting Attributes
            ajay.id = 12;
            ajay.name = " CodeWithAjay ";
            kaushal.id = 15;
            kaushal.name = " Kaushal zala ";


//        // Printing the attributes :
//        System.out.println(ajay.id);
//        System.out.println(ajay.name);

            // Printing the attributes:
            ajay.printDetails();
            System.out.println();
            kaushal.printDetails();
        }
    }
}


