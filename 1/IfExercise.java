     import java.util.Scanner;

    class IfExercise{
        public  void main(String[] args){
            Scanner scan= new Scanner(System.in);
                     System.out.println("请输入狗的年龄:");
  
                        int DogAge= scan.nextInt();
                     if(DogAge>= 0 && DogAge <=2){
                          System.out.println("狗的年龄是:" + DogAge*10.5);
                       } else if(DogAge > 2){
                             System.out.println("狗的年龄是:" + (22 + (DogAge-2 ) * 4 ));
                         } else{
                                 System.out.println("输入年龄有误");
          }
   }
}  

           //如何获取一个随机数：10-99
            int value = (int)(Math.random（) * 90 + 10); //强转符号使用
            System.out.println(value);
          
      String word = scan.next(); 
     char c = word.charAt(0);
     获取一个char类型
                  


