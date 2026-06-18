//题1：定义一个 Book 类，包含属性：书名 title（String）、价格 price（double）。写构造方法，再写一个 showInfo()
//方法打印"《xxx》售价yy元"。然后在 main 里 new 一个对象测试。

class Book {
  String title;
  double price;

  public Book(String title, double price) {
    this.title = title;
    this.price = price;
  }

  public void showInfo() {
    System.out.println("《" + title + "》售价" + price + "元");
  }
}

public class Main {
  public static void main(String[] args) {
    Book book = new Book("Java编程思想", 89.5);
    book.showInfo();
  }
}
