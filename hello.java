import java.util.Scanner;

public class hello
{
    public static void main (String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int result;
        // 提示用户输入分子
        System.out.println("请输入分子: ");
        int numerator = scanner.nextInt();

        // 提示用户输入分母
        System.out.println("请输入分母: ");
        int denominator = scanner.nextInt();
        result=numerator/denominator;
        System.out.println(result);
    }
}
