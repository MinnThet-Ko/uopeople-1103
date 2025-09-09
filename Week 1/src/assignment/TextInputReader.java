package assignment;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Class description: A class that is implemented using the singleton pattern that will handle reading user inputs.
 * @author Min Thet Ko
 */
public class TextInputReader {
	
	/** A BufferedReader instance that  will read input from the console */
	private BufferedReader reader;
	
	/** The unique TextInputReader instance. */
	private static TextInputReader uniqueInstance;
	
	/**
	 * Instantiates a BufferedReader instance.
	 */
	private TextInputReader() {
		this.reader = new BufferedReader(new InputStreamReader(System.in));
	}
	
	/**
	 * Gets the single instance of TextInputReader.
	 *
	 * @return single instance of TextInputReader
	 */
	public static synchronized TextInputReader getInstance() {
		if( uniqueInstance == null) {
			uniqueInstance = new TextInputReader();
		}
		return uniqueInstance;
	}
	
	/**
	 * Read text.
	 *
	 * @return the string
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	public String readText() throws IOException {
		return this.reader.readLine();
	}
	
	/**
	 * Read multi line.
	 *
	 * @return the string
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	// Fix here to read line
	public String readMultiLine() throws IOException {
		StringBuilder stringBuilder = new StringBuilder();
		String line = this.reader.readLine();
		while(line != null && !line.isEmpty()) {
			stringBuilder.append(line);
			stringBuilder.append("/n");
			line = this.reader.readLine();
		}
		return stringBuilder.toString().strip();
	}
	
	/**
	 * Read numeric input 
	 *
	 * @return the integer input
	 * @throws NumberFormatException Signals that the user has entered a non-numeric value.
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	public int readInt() throws NumberFormatException, IOException {
		return Integer.parseInt(this.reader.readLine());
	}
	
	/**
	 * Close the BufferedReader instance
	 *
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	public void closeReader() throws IOException {
		this.reader.close();
	}
	
	

}
