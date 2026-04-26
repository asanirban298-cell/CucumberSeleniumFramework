package programs;

import java.util.Collections;

public class Sample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "Anirban";
		name = "JEET";
		name = name.toLowerCase();
		System.out.println(name);
		

		float a = (float) 5.6;

		//Reversing a String using Char Array
		char[] charArr = new char[name.length()];
		for (int i = 0; i < name.length(); i++) {

			charArr[i] = name.charAt(name.length()-1-i);
		}

		
		String names[] = {"Anirban","Sayani"};
		System.out.println(names[1].length());

	}

}
