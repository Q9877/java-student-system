import java.util.Scanner;

public class LoopCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("One:");
            String firstInput = sc.next();

            if ("exit".equalsIgnoreCase(firstInput)) {
                System.out.println("感谢使用计算器，再见");
                break;
            }

            double num1;
            try {
                num1 = Double.parseDouble(firstInput);
            }catch (NumberFormatException e){
                System.out.println("错误：请输入有效数字");
                continue;//跳过本次循环的剩余部分，从新开始
            }

            System.out.println("请输入运算符：");
            char operator = sc.next().charAt(0);

            System.out.println("Two：");
            double num2 = sc.nextDouble();

            double result;
            boolean validoperation = true;//标记运算符是否有效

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
                    validoperation = false;
                    return;
            }

            if (validoperation) {
                System.out.println("计算结果：" + result);
            }
            System.out.println();
        }
        sc.close();
    }
}
