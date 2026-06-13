package codeA;

import java.util.Scanner;

public class SumOfArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int sum = 0;
		System.out.println("Enter Size of an array: ");
		int size = sc.nextInt();
		int arr[] = new int[size];
		
		for(int i = 0; i<arr.length; i++) {
			System.out.print("Enter element in array ");
			arr[i] = sc.nextInt();
		}
		
		for(int i = 0; i<arr.length; i++) {
			System.out.println("Elements in array: "+arr[i]);
		}
		
		for(int i = 0; i<arr.length; i++) {
			sum = sum + arr[i];
		}
		System.out.print("Sum of an array: "+sum);
		sc.close();
	}
}
