import java.util.ArrayList;

public class AttendanceManager implements Manage<Student> {

    private ArrayList<Student> studentList;

    public AttendanceManager() {
        studentList = new ArrayList<>();
    }

    @Override
    public void add(Student item) {
        studentList.add(item);
    }

    @Override
    public void update(int index, Student item) {
        if (index >= 0 && index < studentList.size()) {
            studentList.set(index, item);
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < studentList.size()) {
            studentList.remove(index);
        }
    }

    @Override
    public void display() {
        if (studentList.isEmpty()) {
            System.out.println("Danh sách sinh viên đang trống.");
            return;
        }

        for (Student student : studentList) {
            System.out.println(student);
        }
    }

    public int findIndexById(int id) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId() == id) {
                return i;
            }
        }

        return -1;
    }

    public Student findById(int id) {
        int index = findIndexById(id);

        if (index == -1) {
            return null;
        }

        return studentList.get(index);
    }
}