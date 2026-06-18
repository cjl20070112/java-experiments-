public class AnimalShoutTest2 {
    public static void main(String[] args) {        
         Cat cat = new Cat();
         Dog dog = new Dog();        
        Goat goat = new Goat();
         speak(cat);
         speak(dog);
         speak(goat);
    }
    public static void speak(Animal animal){
        System.out.println(animal.getAnimalClass() + "的叫声：" + animal.shout());
    }
}

abstract class Animal{
    public abstract String getAnimalClass();
    public abstract String shout();
}

class Cat extends Animal{
    public String getAnimalClass(){
        return "猫";
    }
    public String shout(){
        return "喵喵";
    }
}

class Dog extends Animal{
    public String getAnimalClass(){
        return "狗";
    }
    public String shout(){
        return "汪汪";
    }
}

class Goat extends Animal{
    public String getAnimalClass(){
        return "山羊";
    }
    public String shout(){
        return "咩咩";
    }
}