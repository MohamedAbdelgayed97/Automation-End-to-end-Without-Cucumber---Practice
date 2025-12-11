package data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Utility class for reading test data from JSON files.
 * Converts JSON content to Java data structures for use in tests.
 */
public class DataReader {
	
	/**
	 * Reads JSON file and converts it to a list of HashMaps.
	 * Note: This method uses a hardcoded path. Consider using relative paths instead.
	 * 
	 * @return List of HashMaps containing test data from JSON file
	 * @throws IOException if the JSON file cannot be read
	 */
	public List<HashMap<String, String>> getJsonDataToMap() throws IOException {
		// Note: This path is hardcoded and may not work in all environments
		// Consider using relative path: System.getProperty("user.dir") + "/src/test/java/data/purchaseOrder.json"
		String jsonContent = FileUtils.readFileToString(
				new File(System.getProperty("user.dir") + "/src/test/java/data/purchaseOrder.json"),
				StandardCharsets.UTF_8);
		
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(
				jsonContent, 
				new TypeReference<List<HashMap<String, String>>>() {});
		
		return data;
	}
}
