package codeA;

import java.util.Scanner;

public class MinArrayElement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter size of an array: ");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		for(int i = 0; i<arr.length; i++) {
			System.out.print("Enter elements ");
			arr[i] = sc.nextInt();
		}
		
		int min = arr[0];
		
		for(int i = 0; i<arr.length; i++) {
			if(arr[i] < min) {
				min = arr[i];
			}
		}
		
		System.out.print("Minimum value "+min);
		
		sc.close();
	}
}
