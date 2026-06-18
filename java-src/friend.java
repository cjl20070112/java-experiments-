class friend{
    private String name;
    private int age;
    private String gender;
    private String hobby;
    public friend(String name, int age, String gender, String hobby){
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.hobby = hobby;
}
    public friend(){

    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    public String getHobby() {
        return hobby;
    }
    public void setHobby(String hobby) {
        this.hobby = hobby;
    }
}
public class Main{
    public static void main(String[] args){
        friend arr[] =new friend[4];
        arr[0] = new friend("Alice", 25, "Female", "Reading");
        arr[1] = new friend("Bob", 30, "Male", "Hiking");
        arr[2] = new friend("Charlie", 28, "Male", "Cooking");
        arr[3] = new friend("Diana", 22, "Female", "Painting");
        int sum = 0;
        int arrvage;
        for(int i= 0; i<arr.length;i++){
            sum = sum + arr[i].getAge();
        }
        System.out.println("Sum of ages: " + sum);
        arrvage = sum/arr.length;
        System.out.println("Average age: " + arrvage);
        for(int i= 0;i<arr.length;i++){
            if(arr[i].getAge()<arrvage){
                System.out.println("Name: " + arr[i].getName());
                System.out.println("Age: " + arr[i].getAge());
                System.out.println("Gender: " + arr[i].getGender());
                System.out.println("Hobby: " + arr[i].getHobby());
            }
        }
    }
}