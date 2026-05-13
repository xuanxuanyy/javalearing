//交换两个变量的值
// 1 定义临时变量
class Exercise{
    public static void main(String[] args){

int num1=10;
int num2=20;
System.out.println("num =" + num1 + ",num2 = " + num2);

int temp =num1;
num1=num2;
num2 = temp;
System.out.println("num =" + num1 + ",num2 = " + num2);
         }
}
//  方法2
num1=num1 + num2
num2=num1 + num2
num1=num1 - num2
