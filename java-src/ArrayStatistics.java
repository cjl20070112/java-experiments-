public class ArrayStatistics {
    public static void main(String args[]) {
        if (args.length < 10) {
            System.out.println("请输入10个整数作为命令行参数！");
            System.out.println("5 4 2 11 5 4 3 6 7 8");
            return;
        }

        int[] numbers = new int[10];
        for (int i = 0; i < 10; i++) {
            numbers[i] = Integer.parseInt(args[i]);
        }

        int max = numbers[0];
        int min = numbers[0];
        int sum = 0;

        for (int num : numbers) {
            if (num > max) max = num;
            if (num < min) min = num;
            sum += num;
        }

        double avg = (double) sum / numbers.length;

        System.out.print("输入的10个数为：");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
        System.out.println("最大值：" + max);
        System.out.println("最小值：" + min);
        System.out.println("数据的和：" + sum);
        System.out.println("平均值：" + avg);
    }
}
