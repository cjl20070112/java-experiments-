import java.util.Scanner;

public class MachineSell {
    public static void main(String args[]) {
        int money;
        int drinkKind;

        // 对象数组：按金额索引存储各档位饮料
        String[][] drinks = {
            {},   // 0元，占位
            {},   // 1元，占位
            {"净净矿泉水", "甜甜矿泉水", "美美矿泉水"},       // 2元档
            {"爽口可乐", "清凉雪碧", "雪山果汁"},             // 3元档
            {},   // 4元，占位
            {"草原奶茶", "青青咖啡", "甜美酸奶"}              // 5元档（新增）
        };

        System.out.printf("投入金额：2元、3元或5元（回车确认）：");
        Scanner reader = new Scanner(System.in);
        money = reader.nextInt();

        if (money == 2 || money == 3 || money == 5) {
            String[] currentDrinks = drinks[money];

            System.out.printf("请选择：");
            for (int i = 0; i < currentDrinks.length; i++) {
                System.out.printf("%s(%d)", currentDrinks[i], i + 1);
                if (i < currentDrinks.length - 1) {
                    System.out.printf("，");
                }
            }
            System.out.printf("：\n");
            System.out.printf("输入 1、2 或 3：");
            drinkKind = reader.nextInt();

            if (drinkKind >= 1 && drinkKind <= currentDrinks.length) {
                System.out.printf("得到%s\n", currentDrinks[drinkKind - 1]);
            } else {
                System.out.printf("选择错误\n");
            }
        } else {
            System.out.printf("输入的钱币不符合要求，仅接受2元、3元或5元\n");
        }

        reader.close();
    }
}
