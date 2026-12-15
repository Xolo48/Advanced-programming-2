
package tamrin3.davari;

/**
 *
 * @author MATIN-S0WLO
 */
public class Tamrin3DAVARI {

    public static void main(String[] args) {
int n = 23;
int count = 0;
int max = n;
int even = 0;
int odd = 0;
        System.out.println("n");
while ( n != 1) {
    if ( n %2==0) {
        n=n/2;
        even=even+1;
    }
    else{
        n=n *3+1;
        odd=odd+1;
    }
    count=count+1;
    if (n>max){
    max=n;}
    System.out.println("n");
}
        System.out.println("تعداد مراحل دنبال  شده = " +count);
        System.out.println("بزرگ ترین عدد=" +max);
        System.out.println("عدد زوج=" +even);
        System.out.println("عدد فرد =" +odd);
        
    }
        
    }
 
