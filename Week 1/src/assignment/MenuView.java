package assignment;

// TODO: Auto-generated Javadoc
/**
 * @author Min Thet Ko
 * Class description: This class encapsulates the behavior of a view. It container essential behaviors such as displaying messages and menus.
 * 
 */
public abstract class MenuView {

	/**
	 * Display continue message.
	 */
	public void displayContinueMessage() {
		System.out.println("Enter # to continue - ");
	}

	/**
	 * Display error message.
	 *
	 * @param Error message that needs to be displayed to the user
	 */
	public void displayErrorMessage(String message) {
		System.err.println(message);
	}

	/**
	 * Display message.
	 *
	 * @param Error message that needs to be displayed to the user
	 */
	public void displayMessage(String message) {
		System.out.println(message);
	}

	/**
	 * An abstract menu that needs to be implemented by the subclasses to display a desired menu.
	 */
	public abstract void displayMenu();

}
