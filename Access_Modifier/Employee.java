package Access_Modifier;

public class Employee {
    public  int age=22;
    private  String name="riya";
    protected int id=1;
    int roll=44;

    void display(){
        System.out.println(age);
        System.out.println(name);
        System.out.println(id);
        System.out.println(roll);
        System.out.println();
    }
}
class Main{
    public static void main(String[] args) {
        Employee e=new Employee();
        e.display();
        System.out.println(e.age);
        //System.out.println(e.name); gives error because name is private
        System.out.println(e.id);
        System.out.println(e.roll);
        
    
    }  
}
