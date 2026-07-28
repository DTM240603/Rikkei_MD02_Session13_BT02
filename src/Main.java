import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static AttendanceManager manager = new AttendanceManager();

    public static void main(String[] args) {

        int choice;

        do {
            displayMenu();
            choice = inputInteger("Lựa chọn của bạn: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    updateStudent();
                    break;

                case 3:
                    deleteStudent();
                    break;

                case 4:
                    displayStudents();
                    break;

                case 5:
                    System.out.println("Đã thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }

        } while (choice != 5);

        sc.close();
    }

    public static void displayMenu() {
        System.out.println();
        System.out.println("************* MENU QUẢN LÝ ĐIỂM DANH *************");
        System.out.println("1. Thêm sinh viên");
        System.out.println("2. Sửa sinh viên");
        System.out.println("3. Xóa sinh viên");
        System.out.println("4. Hiển thị danh sách sinh viên");
        System.out.println("5. Thoát");
    }

    public static void addStudent() {
        System.out.println("\n----- THÊM SINH VIÊN -----");

        int id = inputInteger("Nhập ID sinh viên: ");

        if (manager.findById(id) != null) {
            System.out.println("ID sinh viên đã tồn tại.");
            return;
        }

        String name = inputNotEmpty("Nhập tên sinh viên: ");

        Student student = new Student(id, name);
        manager.add(student);

        System.out.println("Sinh viên đã được thêm thành công.");
    }

    public static void updateStudent() {
        System.out.println("\n----- SỬA SINH VIÊN -----");

        int id = inputInteger("Nhập ID sinh viên cần sửa: ");

        int index = manager.findIndexById(id);

        if (index == -1) {
            System.out.println("Không tìm thấy sinh viên.");
            return;
        }

        int newId = inputInteger("Nhập ID mới: ");

        Student existingStudent = manager.findById(newId);

        if (existingStudent != null && newId != id) {
            System.out.println("ID mới đã tồn tại.");
            return;
        }

        String newName = inputNotEmpty("Nhập tên mới: ");

        Student newStudent = new Student(newId, newName);

        manager.update(index, newStudent);

        System.out.println("Sinh viên đã được sửa thành công.");
    }

    public static void deleteStudent() {
        System.out.println("\n----- XÓA SINH VIÊN -----");

        int id = inputInteger("Nhập ID sinh viên cần xóa: ");

        int index = manager.findIndexById(id);

        if (index == -1) {
            System.out.println("Không tìm thấy sinh viên.");
            return;
        }

        manager.delete(index);

        System.out.println("Đã xóa thành công sinh viên.");
    }

    public static void displayStudents() {
        System.out.println("\n----- DANH SÁCH SINH VIÊN -----");
        manager.display();
    }

    public static int inputInteger(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên.");
            }
        }
    }

    public static String inputNotEmpty(String message) {
        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Thông tin không được để trống.");
        }
    }
}