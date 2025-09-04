public class Main {
    int age;
    void Age(int age){
        this.age=age;
    }
    public void getAge(){
        System.out.println("The value of the variable named age in super class is: "+age);
    }
}
class SubMain extends Main{
    void VALUE(int age) {

        System.out.println("The value of the variable named age in sub class is: "+age);
        int age2=25;
        super.Age(age2);
    }

    public static void  main(String args[]){
        SubMain s=new SubMain();
        s.VALUE(24);
        s.getAge();
    }
}