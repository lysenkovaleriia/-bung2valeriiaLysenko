package h2;

public class h2_main {
	public static void main(String[] args) {
        int z = 25;
        System.out.println("Startwert von z: " + z);

        if (z > 10) {
            z = z - 10;
            System.out.println("z war größer als 10. Neuer Wert: " + z);
        } else {
            System.out.println("z ist nicht größer als 10. Wert bleibt: " + z);
        }

       
        int i = 5;
        int j = 12;
        int k = -3;
        int min = 0;
        int max = 100;
        
      
        if (i <= j && i <= k) {
            min = i;
        } else if (j <= i && j <= k) {
            min = j;
        } else {
            min = k;
        }

  
        if (i >= j && i >= k) {
            max = i;
        } else if (j >= i && j >= k) {
            max = j;
        } else {
            max = k;
        }


        System.out.println("\nWeitere Variablen:");
        System.out.println("i = " + i);
        System.out.println("j = " + j);
        System.out.println("k = " + k);
        System.out.println("min = " + min);
        System.out.println("max = " + max);
    }


}
