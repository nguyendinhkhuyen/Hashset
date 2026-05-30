import java.util.ArrayList;
import java.util.Scanner;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    // 1. Thêm học sinh
    public void addStudent() {

        System.out.print("Nhập tên học sinh: ");
        String name = sc.nextLine();

        System.out.print("Nhập điểm: ");
        double score = sc.nextDouble();
        sc.nextLine();

        students.add(new Student(name, score));

        System.out.println("Đã thêm học sinh!");
    }

    // 2. Xóa học sinh
    public void removeStudent() {

        System.out.print("Nhập tên cần xóa: ");
        String name = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).name.equalsIgnoreCase(name)) {

                students.remove(i);

                found = true;

                System.out.println("Đã xóa học sinh!");

                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy học sinh!");
        }
    }

    // 3. Cập nhật điểm
    public void updateScore() {

        System.out.print("Nhập tên học sinh: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Student s : students) {

            if (s.name.equalsIgnoreCase(name)) {

                System.out.print("Nhập điểm mới: ");
                s.score = sc.nextDouble();
                sc.nextLine();

                found = true;

                System.out.println("Cập nhật thành công!");

                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy học sinh!");
        }
    }

    // 4. Hiển thị danh sách
    public void displayStudents() {

        if (students.isEmpty()) {

            System.out.println("Danh sách rỗng!");

            return;
        }

        System.out.println("\n===== DANH SÁCH HỌC SINH =====");

        for (Student s : students) {
            s.display();
        }
    }

    // 5. Kiểm tra học sinh tồn tại
    public void checkStudent() {

        System.out.print("Nhập tên cần kiểm tra: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Student s : students) {

            if (s.name.equalsIgnoreCase(name)) {

                found = true;

                break;
            }
        }

        if (found) {
            System.out.println("Học sinh có trong danh sách.");
        } else {
            System.out.println("Không có học sinh trong danh sách.");
        }
    }

    // 6. Tìm điểm cao nhất và thấp nhất
    public void findMaxMin() {

        if (students.isEmpty()) {

            System.out.println("Danh sách rỗng!");

            return;
        }

        Student max = students.get(0);
        Student min = students.get(0);

        for (Student s : students) {

            if (s.score > max.score) {
                max = s;
            }

            if (s.score < min.score) {
                min = s;
            }
        }

        System.out.println("\nHọc sinh điểm cao nhất:");
        max.display();

        System.out.println("\nHọc sinh điểm thấp nhất:");
        min.display();
    }

    // Menu
    public void menu() {

        int choice;

        do {

            System.out.println("\n========= MENU =========");
            System.out.println("1. them hoc sinh");
            System.out.println("2. xoa hoc sinh");
            System.out.println("3. Cap nhat diem");
            System.out.println("4. hien thi danh sach");
            System.out.println("5. ktra hsinh");
            System.out.println("6. tim diem cao nhat/thap nhat");
            System.out.println("0. thoat");

            System.out.print("chon chuc nang: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    removeStudent();
                    break;

                case 3:
                    updateScore();
                    break;

                case 4:
                    displayStudents();
                    break;

                case 5:
                    checkStudent();
                    break;

                case 6:
                    findMaxMin();
                    break;

                case 0:
                    System.out.println("thoat ctrinh!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 0);
    }
}