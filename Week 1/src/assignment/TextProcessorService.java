package assignment;

import java.util.List;

// TODO: Auto-generated Javadoc
/**
 * Interface description: This interface encapsulates the behaviors of a text process.
 * @author Min Thet Ko
 */
public interface TextProcessorService {
	
	/**
	 * Counts the number of characters from the string in the parameter
	 *
	 * @param inputText the input text
	 * @return the character count
	 */
	public int getCharacterCount(String inputText);
	
	/**
	 * Counts the number of words from the string in the parameter
	 *
	 * @param inputText the input text
	 * @return the word count
	 */
	public int getWordCount(String inputText);
	
	/**
	 * Search most common character in the input string
	 *
	 * @param inputText the input text
	 * @return the most common character
	 */
	public String getMostCommonCharacter(String inputText);
	
	/**
	 * Gets the number of time the target character has appeared in the input text
	 *
	 * @param inputText the input text
	 * @param targetCharacter the target character
	 * @return the character frequency
	 */
	public int getCharacterFrequency(String inputText, String targetCharacter);
	
	/**
	 * Gets the number of time the target word has appeared in the input text
	 *
	 * @param inputText the input text
	 * @param targetWord the target word
	 * @return the word frequency
	 */
	public int getWordFrequency(String inputText, String targetWord);
	
	/**
	 * Gets the number of unique words
	 *
	 * @param inputText the input text
	 * @return the unique words
	 */
	public List<String> getUniqueWords(String inputText);
	

}
