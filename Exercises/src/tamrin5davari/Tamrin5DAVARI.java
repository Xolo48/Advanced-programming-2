
package tamrin5davari;

/**
 *
 * @author MATIN-S0WLO
 */
public class Tamrin5DAVARI {

    public static void main(String[] args) {
int hadaf = 50;
int hads = 40;
int talash = 0;
int emtiaz = 100;
int ghabli = -1;
int natije = 0;
while (talash<7&&hads != hadaf){
if (hads<1 || hads>100){
    natije=1;}
else if(hads==ghabli){
emtiaz=emtiaz-15;
if(emtiaz<0){
    emtiaz=0;}
natije=2;
}
else {
talash = talash + 1;
ghabli = hads;

if (hads < hadaf) {
     emtiaz = emtiaz - 10;
natije = 3;
}

else if (hads > hadaf) {
    emtiaz = emtiaz - 10;
 natije = 4;
}

else {
    natije = 5;
}

if (emtiaz < 0) {
    emtiaz = 0;
 }
}
hads = hads + 5;}
System.out.println("Hadaf = " + hadaf);
System.out.println("Talash = " + talash);
 System.out.println("Emtiaz = " + emtiaz);
System.out.println("Natije = " + natije);
}

}
