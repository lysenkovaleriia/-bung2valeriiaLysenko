package h3;

public class h3_main { 
	public static void main(String[] args) {
		  int i = 150;
	        int j = 120;
	        int k = -10;

	        boolean ausdruck1 = i > j;
	        boolean ausdruck2 = i > 200; 
	        boolean ausdruck3 = j > 100;

	      
	        if (ausdruck1 && !ausdruck2 && !ausdruck3) {
	            k = 1;
	        }
	        System.out.println("i = " + i);
	        System.out.println("j = " + j);
	        System.out.println("k = " + k);

	        System.out.println("Ausdruck 1 (i > j): " + ausdruck1);
	        System.out.println("Ausdruck 2 (i > 200): " + ausdruck2);
	        System.out.println("Ausdruck 3 (j > 100): " + ausdruck3);
	    }
			
		
	}
