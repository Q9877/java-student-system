import java.util.ArrayList;
import java.util.Scanner;

public class GradeManagerDB {
    private StudentDao studentDao = new StudentDao();
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        GradeManagerDB manager = new GradeManagerDB();
        manager.start();
    }

    public void start() {
        System.out.println("=== 数据库版成绩管理系统 ===");

        while (true) {
            System.out.println("\n=== 成绩管理系统 ===");
            System.out.println("1. 添加学生");
            System.out.println("2. 删除学生");
            System.out.println("3. 修改成绩");
            System.out.println("4. 查询所有学生");
            System.out.println("5. 根据学号查询");
            System.out.println("0. 退出系统");
            System.out.print("请选择操作：");

            int choice = -1;
            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("错误：请输入数字选项！");
                scanner.nextLine();
                continue;
            }
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    deleteStudent();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    displayAllStudents();
                    break;
                case 5:
                    findStudentById();
                    break;
                case 0:
                    System.out.println("感谢使用数据库版成绩管理系统！");
                    return;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    private void addStudent() {
        System.out.print("请输入学号：");
        String id = scanner.nextLine();

        // 检查学号是否已存在
        if (studentDao.findStudentById(id) != null) {
            System.out.println("错误：该学号已存在！");
            return;
        }

        System.out.print("请输入姓名：");
        String name = scanner.nextLine();

        double score = 0;
        boolean validScore = false;

        while (!validScore) {
            System.out.print("请输入成绩：");
            try {
                score = scanner.nextDouble();
                validScore = true;
            } catch (Exception e) {
                System.out.println("错误：请输入有效的数字！");
            } finally {
                scanner.nextLine();
            }
        }

        Student student = new Student(id, name, score);
        if (studentDao.addStudent(student)) {
            System.out.println("学生添加成功！");
        } else {
            System.out.println("学生添加失败！");
        }
    }

    private void deleteStudent() {
        System.out.print("请输入要删除的学生学号：");
        String id = scanner.nextLine();

        if (studentDao.deleteStudent(id)) {
            System.out.println("学生删除成功！");
        } else {
            System.out.println("错误：未找到该学号的学生或删除失败！");
        }
    }

    private void updateStudent() {
        System.out.print("请输入要修改的学生学号：");
        String id = scanner.nextLine();

        Student student = studentDao.findStudentById(id);
        if (student == null) {
            System.out.println("错误：未找到该学号的学生！");
            return;
        }

        System.out.print("请输入新的姓名（当前：" + student.getName() + "）：");
        String newName = scanner.nextLine();

        double newScore = 0;
        boolean validScore = false;

        while (!validScore) {
            System.out.print("请输入新的成绩（当前：" + student.getScore() + "）：");
            try {
                newScore = scanner.nextDouble();
                validScore = true;
            } catch (Exception e) {
                System.out.println("错误：请输入有效的数字！");
            } finally {
                scanner.nextLine();
            }
        }

        student.setName(newName);
        student.setScore(newScore);

        if (studentDao.updateStudent(student)) {
            System.out.println("学生信息修改成功！");
        } else {
            System.out.println("学生信息修改失败！");
        }
    }

    private void displayAllStudents() {
        ArrayList<Student> students = studentDao.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("当前没有学生记录。");
            return;
        }

        System.out.println("\n=== 所有学生信息 ===");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("共 " + students.size() + " 条记录");
    }

    private void findStudentById() {
        System.out.print("请输入要查询的学生学号：");
        String id = scanner.nextLine();

        Student student = studentDao.findStudentById(id);
        if (student != null) {
            System.out.println("查询结果：" + student);
        } else {
            System.out.println("错误：未找到该学号的学生！");
        }
    }
}