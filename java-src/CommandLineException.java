import java.util.Scanner;

public class CommandLineException {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入5个整数（用空格或回车分隔）：");
        try {
            int[] numbers = new int[5];
            for (int i = 0; i < 5; i++) {
                numbers[i] = Integer.parseInt(scanner.next());
            }
            scanner.close();
            System.out.print("输入的5个整数：");
            for (int num : numbers) {
                System.out.print(num + " ");
            }
            System.out.println();
        } catch (NumberFormatException e) {
            System.out.println("请输入整数！");
        } finally {
            System.out.println("程序执行完毕。");
        }
    }
}
