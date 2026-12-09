package br.com.mfap.sgpd.util;

public class StringManager {
	public static String Left(String text, int length) {
		if (text == null)
	    	return null;	
	    else if (length <= 0 || text.length() == 0)
	        return "";
	    else if (text.length() <= length)
	        return text;
	    else
	        return text.substring(0, length);
	}
	public static String Right(String text, int length) {
	    if (text == null)
	    	return null;	
	    else if (length <= 0 || text.length() == 0)
	        return "";
	    else if (text.length() <= length)
	        return text;
	    else
	    	return text.substring(text.length() - length, length);
	} 
}