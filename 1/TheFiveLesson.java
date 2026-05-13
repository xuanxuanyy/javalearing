变量运算
   当容量小的数据类型的变量与容量大的数据类型做运算时，结果自动提升为容量大的数据类型
  byte 、char 、 short--> int--> long-->float-->double
  

强制类型转换

1.需要使用强转符
2.可能导致精度损失

double d1 = 12,3

int i1 = (int)d1
将大的容量变量强制转换成小的

整形常量默认类型为int型
浮点型常量，默认类型为double型
byte b =12
//byte b1 = b +1 ；//编译失败
 
// float f1 = b + 12.3 ；//编译失败



System.out.println("*	*")
双引号为String 表连接
' ' 单引号为char表运算
System.out.println('*' + 't' + '*')最终运算为数字



