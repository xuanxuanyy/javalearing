while 循环的使用

一，循环结构的4个要素
① 初始化条件
② 循环条件 --->是Boolean类型
③ 循环体
④ 迭代条件

二，while的循环结构
①
while（②）{
             ③
             ④；
}

写while循环千万不要丢了迭代条件，一旦丢了，就可能导致死循环！
2.我们写程序要避免死循环
3 for循环和while循环是可以相互转换的！
     区别：for循环和while循环的初始化条件部分作用范围不同

***
do while 循环

①
do{
                ③；
                ④；
}while（②）；

执行过程：①-③-④-②-③-④-...-②

说明：
1.do-while循环至少会执行一次循环体！

           //遍历100以内的偶数
              int num=1；
              do{
                    if(num % 2==0){
                            System out.println(num);
}
                         num++;
                    }while(num<=100);
           }
 }