public class Student extends Person{

    private String department;
    private double cgpa;


    public Student(String name, int age, int id, String department, double cgpa) {
        super(name, age, id);
        this.department = department;
        this.cgpa = cgpa;
    }

    void displayInfo(){

        System.out.println("Name: "+getName());
        System.out.println("Age: "+getAge());
        System.out.println("Id: "+getId());
        System.out.println("Department: "+department);
        System.out.println("Cgpa: "+cgpa);

    }
}
