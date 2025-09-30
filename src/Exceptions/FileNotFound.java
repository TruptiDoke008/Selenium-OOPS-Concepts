package Exceptions;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileNotFound {

	public static void main(String[] args) throws FileNotFoundException {
		//FileNotFoundException is checked Exception.
		//Do not need Explicit hanling
		
	            // Attempting to open a file that may not exist
	            FileReader file = new FileReader("config.txt");
	            BufferedReader reader = new BufferedReader(file);
	            
	}
}