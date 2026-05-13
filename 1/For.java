/*****
1. for循环结构
for（1；2；4）{
          3
}
执行过程：1-2-3-4-2-3-4-...-2
例题 取两个正整数间的最大公约数
*****/
import java.util.Scanner;
class For{

        public static void main(String[] args){
   
       Scanner scan = new Scanner(System.in);
     
            System.out.println("请输入第一个正整数");
       int m =scan.nextInt();

             System.out.println("请输入第二个正整数");
        int n =scan.nextInt();

         int min = (m <= n)? m:n;
          for(int i = min; i>=1 ; i--){ 
                  if(m % i ==0 && n % i ==0){
                       System.out.println(i);
                         break;//一旦在循环中执行到break 就跳出循环
                                    //此时就是最大公约数
                 }
           }
   }
}

