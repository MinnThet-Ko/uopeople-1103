package assignment;

/**
 * Class description: This class is the subclass of the MenuView that acts as the user interface of the text processing program.
 * @author Min Thet Ko
 */
public class TextProcessorMenu extends MenuView {

	/**
	 * Display the available features of the text processing program.
	 */
	@Override
	public void displayMenu() {
		System.out.println("Choose an operation");
		System.out.println("1. Count characters");
		System.out.println("2. Count words");
		System.out.println("3. Get most common character");
		System.out.println("4. Get character frequency");
		System.out.println("5. Get word frequency");
		System.out.println("6. Get unique words");
		System.out.println("7. Quit menu");
	}

	/**
	 * Prompt input text.
	 */
	public void promptInputText() {
		System.out.println("Enter input text:");
	}

	/**
	 * Prompt input character.
	 */
	public void promptInputCharacter() {
		System.out.println("Enter target character:");
	}

	/**
	 * Prompt input word.
	 */
	public void promptInputWord() {
		System.out.println("Enter target word:");
	}
}
