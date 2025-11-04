import java.util.*;
import java.io.*;

public class GradeManager {
    private ArrayList<Student> studentList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private final String DATA_FILE = "students.dat";

    public static void main(String[] args) {
        GradeManager manager = new  GradeManager();
        manager.start();
    }

    //程序主循环
    public void start() {
        //加载数据
        loadFromFile();
        System.out.println("=== 成绩管理系统已启动，已加载保存的数据 ===");

        while (true) {
            System.out.println("\n=== 成绩管理系统 ===");
            System.out.println("1.添加学生");
            System.out.println("2.删除学生");
            System.out.println("3.修改成绩");
            System.out.println("4.查询所有学生");
            System.out.println("5.根据学号查询");
            System.out.println("0.退出系统");
            System.out.print("请选择操作：");


            int choice = -1;
            try {
                choice = scanner.nextInt();
            }catch(InputMismatchException e) {
                System.out.println("错误：请输入数字选项！");
                scanner.next();//清空错误输入
                continue;//从新开始循环
            }
            scanner.nextLine();//消耗换行符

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
                    findStudnetById();
                    break;
                case 0:
                    saveToFile();
                    System.out.println("已保存数据，感谢使用！");
                    return;
                default:
                    System.out.println("无效选择，请从新输入！");
            }
        }
    }

    //【新增】保存
    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(DATA_FILE)) ) {
            oos.writeObject(studentList);
            System.out.println("数据保存成功");
        }catch (IOException e) {
            System.out.println("数据保存失败：" + e.getMessage());
        }
    }

    //【新增】从文件加载数据
    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            System.out.println("为找到数据文件，将创建新文件。");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(DATA_FILE))) {
            studentList = (ArrayList<Student>) ois.readObject();
            System.out.println("数据加载成功！加载了：" + studentList.size() + "条记录");
        }catch (IOException | ClassNotFoundException e) {
            System.out.println("数据加载失败：" + e.getMessage());
        }
    }

    //增
    private void addStudent() {
        System.out.print("请输入学号：");
        String id = scanner.nextLine();

        //检查学号是否存在
        for (Student s : studentList) {
            if (s.getId().equals(id)) {
                System.out.println("错误：该学号已存在！");
                return;
            }
        }
        System.out.print("请输入姓名：");
        String name = scanner.nextLine();

        double score = 0;
        boolean validScore = false;

        //加固
        while (!validScore) {
            try {
                System.out.print("请输入成绩：");
                score = scanner.nextDouble();
                validScore = true;
            }catch (InputMismatchException e) {
                System.out.println("错误：请输入有效的数字！");
            }finally {
                scanner.nextLine();
            }
        }
//        System.out.print("请输入成绩：");
//        double score = scanner.nextDouble();
//        scanner.nextLine();//消耗换行符

        Student student = new Student(id, name, score);
        studentList.add(student);
        System.out.println("学生添加成功!");
    }

    //删
    private void deleteStudent() {
        System.out.print("请输入要删除的学生学号：");
        String id = scanner.nextLine();

        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId().equals(id)) {
                studentList.remove(i);
                System.out.println("学生已删除！");
                return;
            }
        }
        System.out.println("错误：为找到该学号的学生！");
    }

    //改
    private void updateStudent() {
        System.out.print("请输入要修改的学生学号：");
        String id = scanner.nextLine();

        for (Student s : studentList) {
            if (s.getId().equals(id)) {
                double newScore = 0;
                boolean validScore = false;

                while (!validScore) {
                    System.out.print("请输入新的成绩：");
                    try {
                        newScore = scanner.nextDouble();
                        validScore = true;
                    }catch (InputMismatchException e) {
                        System.out.println("错误：请输入有效的数字！");
                    }finally {
                        scanner.nextLine();
                    }
                }
//                scanner.nextLine();//消耗换行符
                s.setScore(newScore);
                System.out.println("成绩已修改！");
                return;
            }
        }
        System.out.println("错误：未找到该学号的学生！");
    }

    //查 所有学生
    private void displayAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("当前没有学生记录。");
            return;
        }

        System.out.println("\n=== 所有学生信息 ===");
        for (Student s : studentList) {
            System.out.println(s);//自动调用 toString（） 方法
        }
    }

    //查 根据学号查
    private void findStudnetById() {
        System.out.print("请输入要查询的学生学号：");
        String id = scanner.nextLine();

        for (Student s : studentList) {
            if (s.getId().equals(id)) {
                System.out.println("查询结果：" + s);
                return;
            }
        }
        System.out.println("错误：未找到该学号的学生！");
    }

}



