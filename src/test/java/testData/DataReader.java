package testData;
import org.apache.commons.io.FileUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.HashMap;
import java.io.File;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class DataReader {
	
	public static List<HashMap<String, String>> getJsonDatatoMap(String filepath) throws IOException {
		
		String jsonContent = FileUtils.readFileToString(new File(filepath), StandardCharsets.UTF_8);
		
		ObjectMapper mapper = new ObjectMapper();
		
		return mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
		
		
	}
}
