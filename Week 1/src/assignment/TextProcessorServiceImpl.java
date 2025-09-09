/*
 * 
 */
package assignment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Class description: The implementation of the TextProcessorService interface that will process alphanumeric text.
 * @author Min Thet Ko
 */
public class TextProcessorServiceImpl implements TextProcessorService {
	

	/**
	 * Create a HashMap for each character in the input text and their frequency
	 *
	 * @param inputText the input text
	 * @return the character map
	 */
	private HashMap<Character, Integer> getCharacterMap(String inputText) {
		// Count the occurrence of every character in the input text.
		HashMap<Character, Integer> characterCountMap = new HashMap<Character, Integer>();
		for (Character c : inputText.toCharArray()) {
			if (characterCountMap.containsKey(c)) {
				characterCountMap.computeIfPresent(c, (key, value) -> value + 1);
			} else {
				characterCountMap.put(c, 1);
			}
		}
		return characterCountMap;
	}

	/**
	 * Remove the whitespaces and periods and convert it to lowercase
	 *
	 * @param inputText the input text
	 * @return the string
	 */
	private String prepareText(String inputText) {
		return inputText.replace(" ", "").replace(".", "").trim().toLowerCase();
	}

	/**
	 * Count the number of characters in the input string, including whitespaces and symbols
	 *
	 * @param inputText the input text
	 * @return the character count
	 */
	@Override
	public int getCharacterCount(String inputText) {
		return inputText.length();
	}

	/**
	 * Count the number of words in the input string
	 *
	 * @param inputText the input text
	 * @return the word count
	 */
	@Override
	public int getWordCount(String inputText) {

		return inputText.split(" ").length;
	}

	/**
	 * Gets the most common character.
	 *
	 * @param inputText the input text
	 * @return the most common character or characters
	 */
	@Override
	public String getMostCommonCharacter(String inputText) {



		// Remove whitespaces and periods in the text.
		String refinedString = this.prepareText(inputText);
		HashMap<Character, Integer> characterCountMap = this.getCharacterMap(refinedString);

		Character key = Collections
				.max(characterCountMap.entrySet(), (entry1, entry2) -> entry1.getValue() - entry2.getValue()).getKey();
		return key.toString();
	}

	/**
	 * Gets the character frequency.
	 *
	 * @param inputText the input text
	 * @param targetCharacter the target character
	 * @return the character frequency
	 */
	@Override
	public int getCharacterFrequency(String inputText, String targetCharacter) {
		String preparedText = this.prepareText(inputText);
		HashMap<Character, Integer> characterCountMap = this.getCharacterMap(preparedText);
		return characterCountMap.get(targetCharacter.charAt(0));
	}

	/**
	 * Gets the word frequency.
	 *
	 * @param inputText the input text
	 * @param targetWord the target word
	 * @return the word frequency
	 */
	@Override
	public int getWordFrequency(String inputText, String targetWord) {
		List<String> worList = Arrays.asList(inputText.toLowerCase().split(" "));
		int wordFrequency = 0;
		for (String word : worList) {
			if (word.replace(".", "").equalsIgnoreCase(targetWord)) {
				wordFrequency++;
			}
		}
		return wordFrequency;
	}

	/**
	 * Gets the unique words.
	 *
	 * @param inputText the input text
	 * @return the unique words
	 */
	@Override
	public List<String> getUniqueWords(String inputText) {
//		List<String> wordList = Arrays.asList(inputText.split(" "));
//		wordList = wordList.stream().map(word -> word.strip().replace(".", "")).toList();
//		Set<String> uniqueWords = new HashSet<String>(wordList);
//		return uniqueWords.size();
		List<String> uniqueWords = new ArrayList<String>();
		List<String> wordList = Arrays.asList(inputText.split(" "));
		wordList = wordList.stream().map(word -> word.strip().replace(".", "").replace(",", "").toLowerCase()).toList();
		for(String word: wordList) {
			if (!uniqueWords.contains(word)) {
				uniqueWords.add(word);
			} else {
				uniqueWords.remove(word);
			}
		}
		return uniqueWords;
	}

}
