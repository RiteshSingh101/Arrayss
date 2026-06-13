package codeA;

import java.util.Scanner;

public class AverageOfArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Size: ");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		for(int i = 0; i<arr.length; i++) {
			System.out.print("Enter elements: ");
			arr[i] = sc.nextInt();
		}
		
		int sum = 0;
		int avg = 0;
		for(int i = 0; i<arr.length; i++) {
			sum = sum + arr[i];
			avg = sum/arr.length;
		}
		System.out.println("Average value: "+avg);
		
		sc.close();
	}
}
