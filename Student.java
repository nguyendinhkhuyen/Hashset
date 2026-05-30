public class Student {

    String name;
    double score;
    // Constructor
    public Student(String name, double score) {
        this.name = name;
        this.score = score;
    }
    public void display() {
        System.out.println("name: " + name + " | diemso: " + score);
    }
}