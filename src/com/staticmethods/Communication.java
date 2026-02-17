package com.staticmethods;

public class Communication {

	public static void main(String[] args) {
		Communication.call("Rukmini Vasanth","Abhista");
		Communication.call("Rashmika","Sushan");
	}

	private static void call(String heroine, String hero)
	{
		System.out.println("heroine" +heroine+" is continously talking on mobile with "+hero);
		
	}
}
