package test;

import java.util.Scanner;

public class Bale {
	public static void main(String[] args) {
		Scanner monScanner = new Scanner(System.in);
		System.out.println("écrivez un nombre:");
		int n = monScanner.nextInt();
		double resultat = 0.0;
		System.out.println(n);
		for (int i = 1; i <= n; i++) {
			//System.out.println(i);
			resultat = resultat+(1/i^2);
		} 
		System.out.println(resultat);
	}
}
