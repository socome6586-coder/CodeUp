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

		String [] a = sc.nextLine().split("-");
		
		int aa = Integer.parseInt(a[0]);
		int bb = Integer.parseInt(a[1]);
		
		String str  = String.format("%06d%07d", aa, bb);
		
		System.out.println(str);
		
		bw.flush();
		br.close();
 
	}
}