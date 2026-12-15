package tamrin.pkg1.davari;
/**
 *
 * @author MATIN-S0WLO
 */
public class Tamrin1DAVARI {

    public static void main(String[] args) {
     int n= 123;
     int M = n;
     int count =0;
     int sum =0;
     int product =1;
     int max = 0;
     int min = 9;
     int even=0;
     int odd=0;
     int reverse =0;
     while (M>0) {
     int digit = M % 10;
     count = count+1;
     sum = sum + digit; 
     if (digit != 0) {
         product=product*digit;}
    if (digit>max){
        max=digit;
    }
     if (digit<min){
      min=digit; }
      if (digit %2==0){
    even=even+1;}
      else{
          odd=odd +1;
      }
    reverse=reverse*10+digit;
    M=M /10;
     }
System.out.println("Count = " + count);
System.out.println("Sum = " + sum);
System.out.println("Product = " + product);
System.out.println("Max = " + max);
System.out.println("Min = " + min);
System.out.println("Even = " + even);
System.out.println("Odd = " + odd);
System.out.println("Reverse = " + reverse);
}
}
