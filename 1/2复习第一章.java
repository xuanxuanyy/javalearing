/*
对第一个Java程序进行总结
1. Java程序编写-编译-运行的过程
编写：我们将编写的Java代码保存在以“.Java”结尾的源文件中
编译：使用Javac.exe命令编译我们的Java源文件。格式：Javac 源文件名.Java
运行：使用Java.exe命令解释运行我们的字节码文件。格式：Java 类名

2.
在一个Java源文件可以声明多个class。但是，只能最多一个类声明为public的。
而且要求声明为public的类必须与源文件名相同。

3.程序的入口是main（）方法。格式是固定的。

4.输出语句：
System.out.println():先输出数据，然后换行

System.out.print():只输出数据

5.每一行执行语句都以“；“结束。

6.编译的过程：编译以后，会生成一个或多个字节码文件。字节码文件的文件名与Java源文件中的类名相同。

*/

class Hello {
    public static void main(String[] args){
           System.out.println("Hello World!");
    }
}