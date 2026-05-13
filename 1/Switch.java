//根据switch表达式中的值，依次匹配各个case中的常量。一旦匹配成攻，则进入相应case结构中，调用其执行语句，当调用完执行语句以后，则仍然继续向下执行case结构中的执行语句，直到遇到break关键字或此switch-case结构末尾结束为止。

//brake，可以使用在switch-case结构中，表示一旦执行到此关键字，就跳出switch-case结构

//switch结构中的表达式，只能是如下数据类型之一：byte ，hort ，char ，int， 枚举类型， string类型


//    case之后只能声明常量不能声明范围

//       default可选且位置灵活


 /*
   格式
switch(表达式){
case 常量1:
          执行语句1；
        //break
case 常量2：
          执行语句2；
       //break；

...

default:
           执行语句n；
        //break；
*/


