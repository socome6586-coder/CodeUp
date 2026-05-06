package codeup;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Scanner;

public class Main {

	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		Scanner        sc = new Scanner(System.in);
		
		
		int [][] num = { {3, 2, 6}, {5, 2, 3, 12}, {1, 2, 2}, {5, 2, 3} };
		System.out.println("배열 길이 : " + num[2].length);
		
		
		
		bw.flush();
		br.close();
	}
}