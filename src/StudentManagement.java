public class StudentManagement {
    public String name;
    public int ID;
    public double grade;

    public StudentManagement(String name, int ID, double grade){
        this.name = name;
        this.ID = ID;
        this.grade = grade;
    }

    void displayInfo(){
        System.out.println("Student Name: "+name);
        System.out.println("Student ID: "+ID);
        System.out.println("Student Grade: "+grade);
    }
}
