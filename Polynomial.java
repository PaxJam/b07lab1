import java.util.Arrays;
import java.io.File;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Polynomial {
	
	double[] poly;
	int[] exp;
	
	public Polynomial() { // constructor 1
		poly = new double[0];
		exp = new int[0];
	}
	
	public Polynomial(double[] poly, int[] exp) { // constructor 2
		
		if (poly.length != exp.length) { // check if equal length
			System.out.println("Arrays for coefficients and exponents need to be equal length.");
			return;
		}
		int[] indices = new int[poly.length];
		for (int i=0; i<poly.length; i++) {
			if (poly[i]==0) {
				indices[i] = -1;
			}
		}
		
		this.poly = removeZero(poly);
		this.exp = removeExp(exp, indices);
	}
	
	public Polynomial(File input) { // constructor 3
		
		poly = new double[0];
		exp = new int[0];
		
		try {
			BufferedReader read = new BufferedReader(new FileReader(input));
			String line = read.readLine();
			String[] values = line.split("(?=[x+-])");
			for (int i=0; i<values.length; i++) {
				
				if (values[i].matches("([+-]?\\d+)")) { // checks if only numbers and signs
					double temp = Double.parseDouble(values[i]);
					if (i+1<values.length && values[i+1].matches("([+-]?\\d+)")) { // check if next spot is also numbers
						poly = extendPoly(poly, temp);
						exp = extendExp(exp, 0);
					}
					else if (i+1 == values.length) { // if this is the last index
						poly = extendPoly(poly, temp);
						exp = extendExp(exp, 0);
					}
					else { // if next spot contains x
						poly = extendPoly(poly, temp);
						String tempStr = values[i+1].replace("x", "");
						if (values[i+1]=="") {
							exp = extendExp(exp, 1);
							break;
						}
						int x = Integer.parseInt(tempStr);
						exp = extendExp(exp, x);
					}
				}
			}
			read.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	// helper function
	public double[] extendPoly(double[] array, double num) {
		double[] out = new double[array.length + 1];
		for (int i=0; i<array.length; i++) {
			out[i] = array[i];
		}
		out[out.length - 1] = num;
		return out;
	}
	
	// helper function
	public int checkExp(int[] exps, int x) { // check if num already in exps, if not return -1
		for (int i=0; i<exps.length; i++) {
			if (exps[i] == x) {
				return i;
			}
		}
		return -1;
	}
	
	// helper function
	public int[] extendExp(int[] array, int num) { // extends arrays by 1 with new value
		int[] out = new int[array.length + 1];
		for (int i=0; i<array.length; i++) {
			out[i] = array[i];
		}
		out[out.length - 1] = num;
		return out;
	}
	
	public Polynomial add(Polynomial input) { // adding
		// create new exponent array for output with all the numbers
		// loop over both the exponent arrays, if they match the current one, add to out coefficients
		if (poly.length != exp.length || input.exp.length != input.poly.length) { // check if equal length
			System.out.println("Arrays for coefficients and exponents need to be equal length.");
			return null;
		}
		
		int[] outExp = new int[0];
		Polynomial output = new Polynomial();
		
		// input array first
		for (int i=0; i<input.exp.length; i++) {
			int x = checkExp(outExp, input.exp[i]);
			if (x == -1) {
				outExp = extendExp(outExp, input.exp[i]);
			}
		}
		// array that was called with
		for (int i=0; i<exp.length; i++) {
			int x = checkExp(outExp, exp[i]);
			if (x == -1) {
				outExp = extendExp(outExp, exp[i]);
			}
		}
		double[] outPoly = new double[outExp.length];
		
		// fill in the polynomials now
		for (int i=0; i<outExp.length; i++) {
			for (int j=0; j<input.exp.length; j++) {
				if (input.exp[j]==outExp[i]) {
					outPoly[i] = input.poly[j];
				}
			}
		}
		for (int i=0; i<outExp.length; i++) {
			for (int j=0; j<exp.length; j++) {
				if (exp[j]==outExp[i]) {
					outPoly[i] += poly[j];
				}
			}
		}
		int[] indices = new int[outPoly.length];
		for (int i=0; i<outPoly.length; i++) {
			if (outPoly[i]==0) {
				indices[i] = -1;
			}
		}
		outPoly = removeZero(outPoly);
		outExp = removeExp(outExp, indices);
		output.exp = outExp;
		output.poly = outPoly;
		return output;
	}
	
	public int[] removeExp(int[] input, int[] indices) {
		int count=0;
		for (int i=0; i<input.length; i++) {
			if (indices[i]==-1) {
				input[i]=-1;
				count+=1;
			}
		}
		int[] output = new int[input.length-count];
		int j=0;
		for (int i=0; i<input.length; i++) {
			if (input[i]!=-1) {
				output[j]=input[i];
				j++;
			}
		}
		return output;
	}
	
	// helper function removes zero coefficients from polynomial array
	public double[] removeZero(double[] input) {
		int count=0;
		for (int i=0; i<input.length; i++) {
			if (input[i]==0) {
				count += 1;
			}
		}
		double[] output = new double[input.length-count];
		int j=0;
		for (int i=0; i<input.length; i++) {
			if (input[i]!=0) {
				output[j]=input[i];
				j++;
			}
		}
		return output;
	}
	
	
	public double evaluate(double x) { // plug number into polynomial
		
		double eval = 0;
		for (int i=0; i<poly.length; i++) {
			eval = eval + poly[i]*(Math.pow(x, exp[i]));
		}
		return eval;
	}
	
	public boolean hasRoot(double x) { // check if x is a root
		
		double result;
		result = evaluate(x);
		return result == 0;
	}
	
	public Polynomial multiply(Polynomial input) { // multiplying
		
		int[] outExp = new int[0];
		Polynomial output = new Polynomial();
		// make new exponents array
		for (int i=0; i<input.exp.length; i++) {
			for (int j=0; j<exp.length; j++) {
				
				int x = input.exp[i] + exp[j];
				if (checkExp(outExp, x) == -1) {
					outExp = extendExp(outExp, x);
				}
				
			}
		}
		
		double[] outPoly = new double[outExp.length];
		
		// add coefficients into poly array
		for (int k=0; k<outExp.length; k++) {
			for (int i=0; i<input.exp.length; i++) {
				for (int j=0; j<exp.length; j++) {
					
					int power = input.exp[i] + exp[j];
					if (outExp[k] == power) {
						outPoly[k] += input.poly[i]*poly[j];
					}
				}
			}
		}
		output.exp = outExp;
		output.poly = outPoly;
		return output;
	}
	
	public void saveToFile(String fileName) {
		
		String out = "";
		try {
			BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
			for (int i=0; i<poly.length; i++) {
				double coeff = poly[i];
				int power = exp[i];
				
				if (i==0) {
					if (power==0) {
						out = String.valueOf(coeff);
					}
					else {
						out = String.valueOf(coeff) + "x" + String.valueOf(power);
					}
				}
				else {
					double temp = Math.abs(coeff);
					if (coeff > 0) {
						out += "+" + String.valueOf(temp);
					}
					else {
						out += "-" + String.valueOf(temp);
					}
					if (power!=0) {
						out += "x" + String.valueOf(power);
					}
				}
			}
			writer.write(out);
			writer.close();
		} catch (IOException e){
			e.printStackTrace();
		}
	}
	
}