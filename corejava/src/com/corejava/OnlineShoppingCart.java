package com.corejava;

public class OnlineShoppingCart {

	public static void main(String[] args) {

		double[] price = { 250, 750, 1200, 450, 600, 143,560,420 };
		double total = 0;
		double max = price[0];
		double min = price[0];
		for (int i = 0; i < price.length; i++) {
			total = total + price[i];
			if (price[i] > max) {
				max = price[i];
			}
			if (price[i] < min) {
				min = price[i];
			}

		}
		System.out.println("total bill:" + total);
		System.out.println("lowest price product: " + min);
		System.out.println("highest price product: " + max);
		for (int i = 0; i < price.length; i++) {
			if (price[i] > 500) {
				System.out.println("price more than 500 :" + price[i]);
			}
		}
	}

}
