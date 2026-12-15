
package tamrin6davri;

/**
 *
 * @author MATIN-S0WLO
 */
public class Tamrin6DAVRI {

    public static void main(String[] args) {
int nomre1 = 15;
int nomre2 = 18;
int nomre3 = 9;
int nomre4 = 12;
int nomre5 = 20;
int majmo = nomre1 + nomre2 + nomre3 + nomre4 + nomre5;
double miyangin = majmo / 5.0;
int bishtarin = nomre1;
int kamtarin = nomre1;
int ghabol = 0;
int momtaz = 0;
int kamtarAzMiyangin = 0;
if (nomre2 > bishtarin) {
       bishtarin = nomre2;
    }
if (nomre3 > bishtarin) {
    bishtarin = nomre3;
}
        if (nomre4 > bishtarin) {
    bishtarin = nomre4;
}
if (nomre5 > bishtarin) {
    bishtarin = nomre5;
}
if (nomre2 < kamtarin) {
    kamtarin = nomre2;
}
if (nomre3 < kamtarin) {
    kamtarin = nomre3;
}
if (nomre4 < kamtarin) {
    kamtarin = nomre4;
}
if (nomre5 < kamtarin) {
    kamtarin = nomre5;
}
if (nomre1 >= 10) ghabol++;
if (nomre2 >= 10) ghabol++;
if (nomre3 >= 10) ghabol++;
if (nomre4 >= 10) ghabol++;
if (nomre5 >= 10) ghabol++;
if (nomre1 >= 18) momtaz++;
if (nomre2 >= 18) momtaz++;
if (nomre3 >= 18) momtaz++;
if (nomre4 >= 18) momtaz++;
if (nomre5 >= 18) momtaz++;
if (nomre1 < miyangin) kamtarAzMiyangin++;
if (nomre2 < miyangin) kamtarAzMiyangin++;
if (nomre3 < miyangin) kamtarAzMiyangin++;
if (nomre4 < miyangin) kamtarAzMiyangin++;
if (nomre5 < miyangin) kamtarAzMiyangin++;
    double darsad = ghabol * 100.0 / 5;
System.out.println("Miyangin = " + miyangin);
System.out.println("Bishtarin = " + bishtarin);
System.out.println("Kamtarin = " + kamtarin);
System.out.println("Ghabol = " + ghabol);
System.out.println("Momtaz = " + momtaz);
System.out.println("Kamtar az miyangin = " + kamtarAzMiyangin);
System.out.printf("Darsad ghaboli = %.2f%%", darsad);
    }
}
    }
    
}
