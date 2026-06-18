class Animal{
    private String name;
    public Animal (String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public String eat(){
        return this.name + "在吃东西";
    }
}
class Dog extends Animal{
    private String name;
    private String bark;
    public Dog (String name, String bark){
        super(name);
        this.bark = bark;
    }
    public String eat(){
        return this.name + "在啃骨头";
    }
    public String getBark(){
        return this.name + "汪汪叫";
    }
}
public class Main{
    public static void main(String[] args){
        Dog d = new Dog("旺财", "汪汪叫");
        System.out.println(d.eat(),d.bark());
    }
}