package com.dsa;

import java.util.Arrays;
import java.util.Scanner;

public class BubbleSort {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array length");
		int n = sc.nextInt();
		int arr[] = new int[n];
		System.out.println("Enter values to the Array");
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Before Sorting"+ Arrays.toString(arr));
		int temp = 0;
		for(int i = 0; i < arr.length - 1; i++) {
			boolean swapped = false;
			for(int j = 0; j < arr.length - i - 1; j++) {
				if(arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					swapped = true;
				}
			}
			if(!swapped) {
				break;
			}
		}
		System.out.println("After Sorting"+ Arrays.toString(arr));
		System.out.println("Main method ended");

	}

}
