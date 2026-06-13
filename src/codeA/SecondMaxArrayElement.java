package codeA;

import java.util.Scanner;

public class SecondMaxArrayElement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Size: ");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		for(int i = 0; i<arr.length; i++) {
			System.out.print("Enter elements: ");
			arr[i] = sc.nextInt();
		}
		
		int max = Integer.MIN_VALUE;
		
		int smax = Integer.MIN_VALUE;
		
		for(int i = 0; i<arr.length; i++) {
			if(arr[i] > max) {
				smax = max;
				max = arr[i];
			} else if(arr[i] > smax && arr[i] != max) {
				smax = arr[i];
			}
		}
		System.out.print("Second max: "+smax);
		
		sc.close();
	}
}
