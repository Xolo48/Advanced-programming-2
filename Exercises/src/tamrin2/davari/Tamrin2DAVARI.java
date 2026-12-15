/
package tamrin2.davari;

/**
 *
 * @author MATIN-S0WLO
 */
public class Tamrin2DAVARI {

    public static void main(String[] args) {
int n = 12;
int count = 0;
int sum = 0;
int sum2 = 0;
for (int i = 1; i <= n; i++) {
    if (n % i == 0) {
        count =count +1;
        sum =sum +1;
        if(i<n ){
            sum2 =sum2=i;
            if( i !=1 && i !=n){
                System.out.println(i);
            }
        }
        
    }
    System.out.println("مقسوم علیه هاتعدادcount = " + count);
        System.out.println("مقسوم علیه هامجموع sum = " + sum);

        if (count == 2) {
            System.out.println("عدد اول");
        } 
        else {
            System.out.println("عدد غیر اول");
        }

        if (sum2 == n) {
            System.out.println("عدد کامل است");
        } 
        else {
            System.out.println("عدد کامل نیست");
}
}
    }
}
