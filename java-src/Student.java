import java.util.Scanner;

class Student{
    private String name;
    private int age;
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        if(age > 0){
            this.age = age;
        }
    }
}
public class Main{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        Student[] students = new Student[5];
        for(int i=0;i < students.length;i++){
            String name = sc.next();
            int age = sc.nextInt();
            Student s = new Student();
            s.setName(name);
            s.setAge(age);
            students[i] = s;
        }
        int worryCount = 0;
        String worryName = "";
        for(int i = 0;i < students.length; i++){
            if(students[i].getAge() < 0){
                worryCount++;
                worryName = students[i].getName();
            }
        }
        if(worryCount == 5){
            System.out.println("All wrong");
        }if(worryCount == 0){
            System.out.println("right");
        }else{
            System.out.println(worryCount);
            System.out.println(worryName);
        }
        sc.close();
    }
}