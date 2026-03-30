
class Employee1{
    int salary;
    String name;

    // Methods
    public int getSalary() {
        return salary;
    }
    // Methods
    public String getName() {
        return name;
    }
    public void setName(String n) {
        name = n;

    }

}
class sellphones1{
    public void ring(){
        System.out.println("ringing...");
    }
    public void vibrate(){
        System.out.println("vibration...");
    }
    public void friends(){
        System.out.println("friends...");
    }

}
//
class square {
    int side;
    public int area(){
        return side*side;
    }
    public int perimeter(){
        return 4*side;
    }

}
class TommyVecetti {
    public void hitting()
    {
        System.out.println("Enemy is hitting...");
    }
    public void numming(){
        System.out.println("Enemy is numming...");
    }
    public void firing (){
        System.out.println("Enemy is firing...");
    }
    public void running(){
        System.out.println("Enemy is running...");
    }
}
public class BasicQuestionOnOOPs {
    public static void main(String[] args) {
        // problem 1:
        Employee1 ajay = new Employee1();
        ajay.setName("Ajay kushwaha");
        ajay.salary = 19201;
        System.out.println("Ajay name is : "+ajay.getName());
        System.out.println("Ajay salary is : "+ajay.getSalary());
        System.out.println();
        System.out.println();


        // problem 2:
        sellphones1 iphone = new sellphones1();
        iphone.ring();
        iphone.vibrate();
        iphone.friends();
        System.out.println();
        System.out.println();

        // problem 3:
        square sq = new square();
        sq.side = 3;
        System.out.println("Square is : "+sq.area());
        System.out.println("Perimeter is : "+sq.perimeter());
        System.out.println();
        System.out.println();

        // problem 4 :
        TommyVecetti Player = new TommyVecetti();
        Player.hitting();
        Player.numming();
        Player.firing();
        Player.running();

    }
}
