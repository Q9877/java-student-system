import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("输入第一个数字:");
        double num1 = sc.nextDouble();

        System.out.print("输入运算符:");
        char operator = sc.next().charAt(0);

        System.out.print("输入第二个数字:");
        double num2 = sc.nextDouble();

        double result;

        switch (operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                }else {
                    System.out.println("错误：除数不能为零");
                    return;//提前结束程序
                }
                break;
            default:
                System.out.println("错误：无效的运算符");
                return;
        }
        System.out.println("计算结果：" + result);
    }
}
