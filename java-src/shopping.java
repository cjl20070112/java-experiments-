class shopping{
    private String id;
    private String name;
    private int price;
    private int stock;
    public shopping(String id, String name, int price, int stock){
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
    //无参构造
    public shopping(){
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
}
public class Main{
    public static void main(String[] args){
        shopping s1 = new shopping("1","手机",2000,100);
        shopping s2 = new shopping("2","电脑",5000,50);
        shopping s3 = new shopping("3","平板",3000,80);
        shopping arr[]= new shopping[3];
        arr[0] = s1;
        arr[1] = s2;
        arr[2] = s3;
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i].getId()+" "+arr[i].getName()+" "+arr[i].getPrice()+" "+arr[i].getStock());
        }
    }
}