public class StudentManager {
    public static void main(String[] args) {
        Student student1 = new Student("1001", "张三", 85.5);

        //使用getter方法访问对象属性
        System.out.println(student1.getName() + "的学号是：" + student1.getId());

        student1.setScore(90.0);

        System.out.println(student1.toString());
        System.out.println(student1);
    }
}
