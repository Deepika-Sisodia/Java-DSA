public class Student{
    String name;
    int age;

    public void Into_yourSelf(){
        System.out.println("My Name is "+name+" and age is "+age);
    }

    public void SayHey(String name){
        System.out.println(this.name + " Say Hey "+name);  // this.name --> reference variable
    }

    public static void SayMentor_Name(){
        System.out.println("Mentor Name Monu Bhaiya");
    }

    static{
        System.out.println("I am in static block");
    }
}