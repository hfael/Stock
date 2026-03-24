package fr.fael.stock.utils;

import java.util.Date;

public class Functions {
	
    public static void logRecieveCall(String ipAdress, String call) {
    	Date now = new Date();
    	System.out.println(now + " | OK | Appel reçu depuis " + ipAdress + " pour " + call);
    }

}
