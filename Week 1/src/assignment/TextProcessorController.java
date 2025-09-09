package assignment;

import java.io.IOException;
import java.util.List;

/**
 * Class description: The controller that coordinates the view and service
 * classed depending on the user input.
 */
public class TextProcessorController {

	/** The instance of the TextProcessorMenu */
	private TextProcessorMenu menuView;

	/** The instance of the TextProcessorService */
	private TextProcessorService textProcessorService;

	/** The variable that will store the text input */
	private String textInput;

	/** The variable that will store type of operation the user has selected */
	private int menuInput;

	/** The flag variable that will terminal the program */
	private String continueFlag;

	/**
	 * Instantiates a new TextProcessorController
	 *
	 * @param menuView             the menu view
	 * @param textProcessorService the text processor service
	 */
	public TextProcessorController(TextProcessorMenu menuView, TextProcessorService textProcessorService) {
		this.menuView = menuView;
		this.textProcessorService = textProcessorService;
	}

	/**
	 * This function is the main loop of the program. It will continue to run until
	 * the user chooses to terminate it.
	 */
	public void handleMainProcess() {
		try {
			while (true) {
				this.handleTextInput();
				
				// Guard condition for checking empty string
				if (this.textInput == null || this.textInput.isEmpty()) {
					this.menuView.displayErrorMessage("Please enter a text or a phrase");
					continue;
				}
				this.handleMenuInput();
				this.handleContinueInput();
				if (!this.continueFlag.equals("#")) {
					break;
				}
				this.textInput = "";
			}
		} catch (IOException e) {
			e.printStackTrace();
			this.menuView.displayErrorMessage("Error reading input.");
		} catch (NumberFormatException e) {
			e.printStackTrace();
			this.menuView.displayErrorMessage("Please select a valid menu number.");
		} finally {
			try {
				TextInputReader.getInstance().closeReader();
			} catch (IOException e) {
				e.printStackTrace();
				this.menuView.displayErrorMessage("Error closing reader.");
			}
		}

	}

	/**
	 * Prompts the user to enter the text to be analyzed, and store it in the
	 * textInput variable.
	 *
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	public void handleTextInput() throws IOException {
		this.menuView.promptInputText();
		this.textInput = TextInputReader.getInstance().readText();

	}

	/**
	 * Displays the menu, and calls the appropriate services depending on the user
	 * input
	 *
	 * @throws NumberFormatException Signals that the user has entered an invalid
	 *                               input for menu.
	 * @throws IOException           Signals that an I/O exception has occurred.
	 */
	public void handleMenuInput() throws NumberFormatException, IOException {

		while (true) {
			this.menuView.displayMenu();
			this.menuInput = TextInputReader.getInstance().readInt();

			String inputCharacter;

			switch (this.menuInput) {
			case 1:
				this.menuView.displayMessage(
						"Number of characters: " + this.textProcessorService.getCharacterCount(this.textInput));
				break;
			case 2:
				this.menuView
						.displayMessage("Number of word: " + this.textProcessorService.getWordCount(this.textInput));
				break;

			case 3:
				this.menuView.displayMessage(this.textProcessorService.getMostCommonCharacter(this.textInput));
				break;
			case 4:
				this.menuView.promptInputCharacter();
				inputCharacter = TextInputReader.getInstance().readText();
				this.menuView.displayMessage("Occurance of character " + inputCharacter + ": "
						+ this.textProcessorService.getCharacterFrequency(this.textInput, inputCharacter));
				break;
			case 5:
				this.menuView.promptInputWord();
				inputCharacter = TextInputReader.getInstance().readText();
				this.menuView.displayMessage("Occurance of word " + inputCharacter + ": "
						+ this.textProcessorService.getWordFrequency(this.textInput, inputCharacter));
				break;
			case 6:
				List<String> uniqueWords = this.textProcessorService.getUniqueWords(this.textInput);
				this.menuView.displayMessage("Number of unique words: "+uniqueWords.size());
				uniqueWords.forEach((s) -> System.out.println(s));
				break;
			case 7:
				return;
			default:
				throw new NumberFormatException();
			}

		}
	}

	/**
	 * Prompts the user to continue or not and store the input in the continueFlag
	 *
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	public void handleContinueInput() throws IOException {

		this.menuView.displayContinueMessage();
		this.continueFlag = TextInputReader.getInstance().readText();
	}

}
