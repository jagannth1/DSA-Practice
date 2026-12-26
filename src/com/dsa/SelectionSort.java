package com.dsa;

import java.util.Arrays;
import java.util.Scanner;

public class SelectionSort {

	public static void main(String[] args) {
		System.out.println("Main Method Started");
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter legth of an Array");
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		System.out.println("Enter Elements to the Array");
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		 int temp = 0;
		for(int i = 0; i < arr.length - 1;i++) {
			int minIndex = i;
			for(int j = i + 1;j < arr.length ; j++) {
				if(arr[j] < arr[minIndex]) {
					minIndex = j;
				}
			}
			temp = arr[i];
			arr[i] = arr[minIndex];
			arr[minIndex] = temp;
		}
		System.out.println("After Sorting" + Arrays.toString(arr) );
		System.out.println("Main Method Ended");

	}

}
