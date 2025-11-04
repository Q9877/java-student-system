public class DatabaseTest {
    public static void main(String[] args) {
        StudentDao studentDao = new StudentDao();

        System.out.println("=== 开始数据库连接测试 ===");

        // 测试1：添加学生
        System.out.println("\n1. 测试添加学生:");
        Student student1 = new Student("db001", "数据库测试学生", 95.5);
        boolean addSuccess = studentDao.addStudent(student1);
        System.out.println("添加结果: " + (addSuccess ? "成功" : "失败"));

        // 测试2：查询所有学生
        System.out.println("\n2. 测试查询所有学生:");
        var allStudents = studentDao.getAllStudents();
        System.out.println("当前数据库中学生数量: " + allStudents.size());
        for (Student s : allStudents) {
            System.out.println("  " + s);
        }

        // 测试3：按学号查询
        System.out.println("\n3. 测试按学号查询:");
        Student foundStudent = studentDao.findStudentById("db001");
        System.out.println("查询结果: " + (foundStudent != null ? foundStudent : "未找到"));

        // 测试4：更新学生
        System.out.println("\n4. 测试更新学生:");
        if (foundStudent != null) {
            foundStudent.setScore(98.0);
            foundStudent.setName("更新后的学生");
            boolean updateSuccess = studentDao.updateStudent(foundStudent);
            System.out.println("更新结果: " + (updateSuccess ? "成功" : "失败"));
        }

        // 测试5：验证更新结果
        System.out.println("\n5. 验证更新结果:");
        Student updatedStudent = studentDao.findStudentById("db001");
        System.out.println("更新后数据: " + updatedStudent);

        System.out.println("\n=== 数据库测试完成 ===");
    }
}