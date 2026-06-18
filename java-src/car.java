import java.util.Scanner;
class car{
    private String name;
    private int price;
    private String color;
    public car(){

    }
    public car(String name,int price,String color){
        this.name=name;
        this.price=price;
        this.color=color;
    }
        public String getName() {
            return name;
        }
        public int getPrice() {
            return price;
        }
        public String getColor() {
            return color;
        }
        public void setName(String name) {
            this.name = name;
        }
        public void setPrice(int price) {
            this.price = price;
        }
        public void setColor(String color) {
            this.color = color;
        }
}
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        car arr[] = new car[3];
        for(int i = 0;i < arr.length;i++){
            car c = new car();
            String name = sc.next();
            int price = sc.nextInt();
            String color = sc.next();
            c.setName(name);
            c.setPrice(price);
            c.setColor(color);
            arr[i] = c;
        }
        for(int i = 0;i < arr.length;i++){
            System.out.println(arr[i].getName()+" "+arr[i].getPrice()+" "+arr[i].getColor());
        }
        sc.close();
    }
}