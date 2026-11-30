class Employee{
    int salary;
    String name;

    public int getSalary(){
        return salary;
    }
    public String getname(){
        return name;
    }
    public void setname(String n){
        name=n;
    }
}
class cellphone{
    public void ringing(){
        System.out.println("ringing");
    }
    public void vibrating(){
        System.out.println("vibrating");
    }
    public void calling(){
        System.out.println("calling your friend ");
    }
}
class square{
    int side;
    public int area(){
        return side*side;
    }
    public int perimeter(){
        return 4*side;
    }

}
public class OOPs {
    public static void main(String[] args){
      Employee aastha = new Employee();
      aastha.setname("aastha mittal");
        System.out.println(aastha.getname());

      cellphone asus= new cellphone();
      asus.calling();
      asus.vibrating();
      asus.ringing();

      square sq=new square();
      sq.side=6;
        System.out.println(sq.area());
        System.out.println(sq.perimeter());
    }
}
