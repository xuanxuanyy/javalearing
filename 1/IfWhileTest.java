/*
题目：
从键盘读入个数不确定的整数，并判断按读入的正数和负数的个数，输入为0时结束程序。
*/

import java.util.Scanner;

 class IfWhileTest{
         public static void main(String[] args){

          Scanner scan = new Scanner(System.in);

            int positiveNumber = 0;
            int negativeNumber =0;

          while(true){
          int number = scan.nextInt();
                  
                     if (number > 0){
                        positiveNumber++;
                  } else   if (number < 0){
                          negativeNumber++;
                    }else{
                          break;
                                  }
               }
                System .out.println(positiveNumber);
                       System. out.println(negativeNumber);

     }
}
                
            
          /***
                  嵌套循环的使用
                  ①内层循环结构经历一遍，只相当于外层循环体执行了一次
                  ②假设外层循环需要执行m次，内层循环需要执行n次，此时内层循环体一共执行m*n次

       ***/

               for(int i = 1; i <=6;i++){
                          System.out.print('*');
              }
                   System.out.println("/n");

              
               for(int j = 1; j<=4,j++){
                               for(int i = 1; i <=6;i++){
                          System.out.print('*');
                 }
                 System.out.println();
         }

}
 











