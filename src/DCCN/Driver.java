package DCCN;

import java.util.*;
import java.io.*;

class Driver {
//Method to count number of ones in the data 
	static int countOnes(int data[], int b) {
		int count = 0;
		for (int i = 0; i < b; i++) {
			if (data[i] == 1)
				count++;
		}
		return count;
	}

//Method to check whether the count is even or not 
	static boolean isEven(int count) {
		if (count % 2 == 0)
			return true;
		else
			return false;
	}

//Method to calculate the parity bit of received data 
	static int checkEvenParity(int data[], int b) {
		int count = countOnes(data, b);
		int bit = 0;
		if (isEven(count) == false)
			bit = 1;
		else
			bit = 0;
		return bit;
	}

	public static void main(String[] args) throws IOException {
		System.out.println("How many bits you want to send? ");
		Scanner input = new Scanner(System.in);
		int b = input.nextInt();
//One extra bit to store parity 
		int data[] = new int[b + 1];
//Read input data 
		System.out.println("Enter the bits, each bit must be separated by a space: ");
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//Read input data as single line of text 
		StringTokenizer bits = new StringTokenizer(br.readLine());
		int i = 0;
//Extract each bit from the string 
		while (bits.hasMoreTokens()) {
			data[i] = Integer.parseInt(bits.nextToken());
			i++;
		}
		int count = countOnes(data, b);
//Set the parity bit 
		if (isEven(count) == false)
			data[b] = 1;
		else
			data[b] = 0;
//Print the data 
		System.out.println("Original data to be sent is: ");
		for (i = 0; i < b + 1; i++)
			System.out.print(data[i] + " ");
//Read the bit position to change 
		System.out.println("\nEnter the bit position to change it.");
		System.out.println("Position should be less than " + b + ": ");
		int pos = input.nextInt();
		if (data[pos] == 0)
			data[pos] = 1;
		else
			data[pos] = 0;
//Print the data 
		System.out.println("Data to be sent is: ");
		for (i = 0; i < b + 1; i++)
			System.out.print(data[i] + " ");
//Check for even parity 
		int bit = checkEvenParity(data, b);
		if (data[b] == bit)
			System.out.println("\nNo Errors. Data is accepted.");
		else
			System.out.println("\nError found. Data is corrupted.");
	}
}