import java.sql.*;
import java.util.ArrayList;

public class StudentDao {
    // 数据库连接信息 - 请将YOUR_PASSWORD改为您的MySQL root密码
    private static final String URL = "jdbc:mysql://localhost:3306/student_system";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "rbd70751"; // 改为您安装时设置的密码

    // 静态块加载数据库驱动
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ 数据库驱动加载成功！");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("❌ 数据库驱动加载失败", e);
        }
    }

    // 添加学生到数据库
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (id, name, score) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getId());
            pstmt.setString(2, student.getName());
            pstmt.setDouble(3, student.getScore());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ 添加学生成功，影响行数: " + rows);
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ 添加学生失败: " + e.getMessage());
            return false;
        }
    }

    // 从数据库获取所有学生
    public ArrayList<Student> getAllStudents() {
        ArrayList<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Student student = new Student(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getDouble("score")
                );
                students.add(student);
            }
            System.out.println("✅ 获取学生列表成功，共 " + students.size() + " 条记录");

        } catch (SQLException e) {
            System.out.println("❌ 获取学生列表失败: " + e.getMessage());
        }
        return students;
    }

    // 根据学号查询学生
    public Student findStudentById(String id) {
        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Student student = new Student(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getDouble("score")
                );
                System.out.println("✅ 查询学生成功: " + student);
                return student;
            }

        } catch (SQLException e) {
            System.out.println("❌ 查询学生失败: " + e.getMessage());
        }
        System.out.println("❌ 未找到学号为 " + id + " 的学生");
        return null;
    }

    // 更新学生信息
    public boolean updateStudent(Student student) {
        String sql = "UPDATE students SET name = ?, score = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getName());
            pstmt.setDouble(2, student.getScore());
            pstmt.setString(3, student.getId());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ 更新学生成功，影响行数: " + rows);
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ 更新学生失败: " + e.getMessage());
            return false;
        }
    }

    // 删除学生
    public boolean deleteStudent(String id) {
        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println("✅ 删除学生成功，影响行数: " + rows);
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ 删除学生失败: " + e.getMessage());
            return false;
        }
    }
}
