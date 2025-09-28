import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Driver {
	public static void main(String [] args) {
		Polynomial p = new Polynomial();
		System.out.println(p.evaluate(3));
		double [] c1 = {6,0,0,5};
		int[] e1 = {0, 1, 2, 3};
		Polynomial p1 = new Polynomial(c1 ,e1);
		double [] c2 = {0,-2,0,0,-9};
		int[] e2 = {0, 1, 2, 3, 4};
		Polynomial p2 = new Polynomial(c2, e2);
		Polynomial s = p1.add(p2);
		System.out.println("s(0.1) = " + s.evaluate(0.1));
		if(s.hasRoot(1))
			System.out.println("1 is a root of s");
		else
			System.out.println("1 is not a root of s");
		
		String fileName = "output.txt";
		
		// test for new constructor and saveToFile
		File ex1 = new File("example1.txt");
		try {
			FileWriter writer = new FileWriter(ex1);
			writer.write("5-3x2+7x8");
			System.out.println("Wrote to file: 5-3x2+7x8 (in main)");
			writer.close();
		} catch(IOException e) {
			e.printStackTrace();
		}
		
		Polynomial f1 = new Polynomial(ex1);
		f1.saveToFile("output.txt");
		
		double[] coeff1 = {4, 5, 2, 3, 1};
		int[] pow1 = {0, 1, 2, 3, 4};
		double[] coeff2 = {-4, -5, 9, 3, -1};
		int[] pow2 = {0, 1, 2, 3, 4};
		Polynomial t1 = new Polynomial(coeff1, pow1);
		Polynomial t2 = new Polynomial(coeff2, pow2);
		
		Polynomial s1 = t1.add(t2);
		System.out.println("Writing polynomial s1 to file: example2.txt");
		s1.saveToFile("example2.txt");
		
		double[] coeff3 = {1, 2};
		int[] pow3 = {2, 0};
		double[] coeff4 = {1, -2, 3};
		int[] pow4 = {2, 1, 0};
		Polynomial t3 = new Polynomial(coeff3, pow3);
		Polynomial t4 = new Polynomial(coeff4, pow4);
		Polynomial s2 = t3.multiply(t4);
		System.out.println("Writing polynomial s2 to file: example3.txt");
		s2.saveToFile("example3.txt");
		}
		
	}