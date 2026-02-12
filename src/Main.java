public class Main {
    public static void main(String[] args) {
        StudentManagement student[] = new  StudentManagement[3];

        student[0] = new StudentManagement("Durotimi", 12345, 67.9);
        student[1] = new StudentManagement("Yusuf", 67890, 85.4);
        student[2] = new StudentManagement("Eniola", 54321, 92.3);

        StudentManagement highestScore = student[0];
        for (int i = 1; i < student.length; i++) {
            if (student[i].grade > highestScore.grade) {
                highestScore = student[i];
            }
        }
        System.out.println("Student with the highest score:");
        System.out.println(
                "Name: " + highestScore.name +
                        "\nID: " + highestScore.ID +
                        "\nGrade: " + highestScore.grade
        );

        System.out.println("\nAll Students Information:");
        student[0].displayInfo();
        student[1].displayInfo();
        student[2].displayInfo();
    }
}
