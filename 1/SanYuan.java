三元运算符
1 结构：（条件表达式）？表达式1：表达式2
2.说明
表达式结果为Boolean类型


根据条件表达式真或假，决定执行表达式1，还是表达式2.
如果表达式为true，则执行表达式1
如果表达式为false，则执行表达式2

表达式1和2要求类型是一致的


class SanYuanTest{
    public static void main(String[] args){
int m =12;
int n =5;

int max = (m > n)? m:n;
System.out.println(max);
    }
}



  String maxStr = (m>n)?"m 大" : ((m==n)?"m和n相等" : "n大"):
  System.out.println(maxStr);



2. 凡是可以使用三元运算符的时候都可以改写为if-else
    反之不成立