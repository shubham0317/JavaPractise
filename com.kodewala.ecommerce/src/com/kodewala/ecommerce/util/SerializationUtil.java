package com.kodewala.ecommerce.util;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SerializationUtil {

	
	 public static void saveObject(Object object, String filePath)
	            throws IOException {

	        try (
	            FileOutputStream fos = new FileOutputStream(filePath);
	            ObjectOutputStream oos = new ObjectOutputStream(fos)
	        ) {

	            oos.writeObject(object);

	        }
	    }
	 
	 public static Object readObject(String filePath)
		        throws IOException, ClassNotFoundException {
		 
		 try (
			 FileInputStream fis = new FileInputStream(filePath);
			 ObjectInputStream ois = new ObjectInputStream(fis);
			 
			 
		 ){
			 Object obj = ois.readObject();
			 return obj;
		 }
	 }
	 
}

