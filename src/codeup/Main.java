package codeup;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Scanner;

public class Main {

	public static void over() {
		System.out.println("무인자");
	}
	
	public static void over(int a) {
		System.out.println("인트"+a);
	}
	
	public static void over(double b) {
		System.out.println("더블:"+b);
	}
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		Scanner        sc = new Scanner(System.in);
		
		over();
		over(1);
		over(1.1);
		
		char a = 1;
		over(a);
		
		bw.flush();
		br.close();
	}
}