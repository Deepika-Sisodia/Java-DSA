public class PersonClient {
    public static void main(String[] args) {
        Person p = new Person();
        // System.out.println(p.name);
        // System.out.println(p.age);

        Person p1 = new Person("Pooja",21);
        // System.out.println(p1.name);
        // System.out.println(p1.age);

        System.out.println(p1.getAge());

        System.out.println(p1.getName());
        p1.setName("Deepika");
        System.out.println(p1.getName());
    }
}
