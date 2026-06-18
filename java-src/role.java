import java.util.Random;
class role{
    private String name;
    private int blood;
    public role(String name, int blood){
        this.name = name;
        this.blood = blood;
    }
    // 无参构造方法
    public role(){
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getBlood(){
        return blood;
    }
    public void setBlood(int blood){
        this.blood = blood;
    }
    public void attack(role r){
        Random ran = new Random();
        int a = r.getBlood() - ran.nextInt(20);
        r.setBlood(a);
        System.out.println("" + this.name + "攻击了" + r.getName() + "，" + r.getName() + "剩余血量：" + r.getBlood());
    }
}
public class Main {
    public static void main(String[] args){
        role r1 = new role("张三", 100);
        role r2 = new role("李四", 100);
        while(true){
            r1.attack(r2);
            if(r2.getBlood() <= 0){
                System.out.println(r2.getName() + "被打死了！");
                break;
            }
            r2.attack(r1);
            if(r1.getBlood() <= 0){
                System.out.println(r1.getName() + "被打死了！");
                break;
            }
        }
    }
}
