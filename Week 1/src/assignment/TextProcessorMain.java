package assignment;

// TODO: Auto-generated Javadoc
/**
 * The Class TextProcessorMain.
 * @author Min Thet Ko
 */
public class TextProcessorMain {

	/**
	 * The entry point of the program
	 *
	 * @param args the arguments
	 */
	public static void main(String[] args) {
		TextProcessorMenu menu = new TextProcessorMenu();
		TextProcessorService service = new TextProcessorServiceImpl();
		TextProcessorController controller = new TextProcessorController(menu, service);
		controller.handleMainProcess();
	}

}
