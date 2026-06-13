package codeA;

public class EvenMaxValueInArrayElement {
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6};
		
		int min = Integer.MAX_VALUE;
		
		for(int i = 0; i<arr.length; i++) {
			if(arr[i]%2 == 0 && arr[i] < min) {
				min = arr[i];
			}
		}
		System.out.println("Min even value: "+min);
	}
}
