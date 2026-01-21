public class StudentClient {
    public static void main(String[] args) {
        System.out.println("Hello");
        Student s = new Student();   // 
        

        // System.out.println(s.name);
        // System.out.println(s.age);
        // s.Into_yourSelf();

        s.name = "Kaju";
        s.age = 21;
        System.out.println(s.name);
        System.out.println(s.age);
        s.Into_yourSelf();
        s.SayMentor_Name();

        Student s1 = new Student(); 
        s1.name = "Kamlesh";
        s1.age = 25;
        System.out.println(s1.name);
        System.out.println(s1.age);
        s1.Into_yourSelf();
        s1.SayHey("Neha");
        s1.SayMentor_Name();
    }

    static{
        System.out.println("I am in static block of main");
    }
}
