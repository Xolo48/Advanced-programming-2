
package tamrin8davari;
/**
 *
 * @author MATIN-S0WLO
 */

public class Tamrin8DAVARI {

    public static void main(String[] args) {
int[][] matrix = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
};
int mainSum = 0;
int secondarySum = 0;
for (int i = 0; i < 3; i++) {
    mainSum = mainSum + matrix[i][i];
    secondarySum = secondarySum + matrix[i][2 - i];
}
System.out.println("Main diagonal sum = " + mainSum);
System.out.println("Secondary diagonal sum = " + secondarySum);
    }
}
