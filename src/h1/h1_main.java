package h1;

public class h1_main {
	public static void main(String[] args) {
        int z = 25;

        System.out.println("Startwert von z: " + z);

        if (z > 10) {
            z = z - 10; 
            System.out.println("z war größer als 10. Neuer Wert: " + z);
        } else {
            System.out.println("z ist nicht größer als 10. Wert bleibt: " + z);
        }
    }
}


