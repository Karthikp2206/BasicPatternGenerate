package com;

import java.util.Scanner;

public class BasicPatternGenerator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc = new Scanner(System.in);
int choice;
do {
	System.out.println("\n------------Pattern Generator----------------");
	System.out.println("1. star pyramid");
	System.out.println("2. Number Triangle");
	System.out.println("3. Reverse Star Triangle ");
	System.out.println("4. exit ");
	System.out.println("Enter your choice ");
	choice = sc.nextInt();
	System.out.println("Enter number of rows ");
	int rows = sc.nextInt();
	switch(choice) {
	case 1:
		System.out.println("\n star Pyramid ");
		for(int i=1;i<=rows;i++) {
			for(int j=1;j<=rows-i;j++) {
				System.out.print(" ");
			}
				for(int k=1;k<=2*i-1;k++) {
					System.out.print("*");
				}
				System.out.println();
			}
			break;
	case 2:
		System.out.println("\n Number Triangle ");
		for(int i=1;i<=rows;i++) {
			for(int j =1;j<=i;j++) {
				System.out.print(j+" ");
				
			}
			System.out.println();
		}
		break;
	case 3:
		System.out.println("\n Reverse Star Triangle ");
		for(int i= rows;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		break;
	case 4:
		System.out.println("Thank You! ");
		break;
		default:
			System.out.println("Invalid choice " );
		}
	}while(choice !=4);
sc.close();
}
	}


