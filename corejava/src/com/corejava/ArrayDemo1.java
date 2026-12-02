package com.corejava;

public class ArrayDemo1 {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 3, 4, 5,6,0};
		int target = 6;
		System.out.println("pairs whose sum is " + target);
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] + arr[j] == target) {
					System.out.println("(" + arr[i] + "," + arr[j] + ")");
				}
			}
		}
	}
}