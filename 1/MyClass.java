     import java.util.Scanner;
     
      class MyClass{
            public  void main(String[] args){
                         Scanner scan= new Scanner(System.in);
                                  System.out.println("month");
                    int month =scan.nextInt();
                                      System.out.println("day");
                      int day =scan.nextInt();
                      int someday= 0;
                     int a =28;
                     int b =30;
                    int c = 31;
                 switch (month){
                      case  1:
                  someday=day;
                     break;
                     case 2:
                   someday=c+a+day;
                      break;
                     case 3:
                   someday=a+2*c+day;
                          break;
                     case 4:
                     someday=a+2*c+b+day;
                          break;
                    case 5:
                       someday=a+3*c+b+day;
               
          }
                  System.out.println(someday);
     }
}

             
              
               
           
           