package ProjectUtils;

import org.apache.commons.io.FileUtils;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class DataExtraction {

    public List<HashMap<String, String>> getJsonData(String jsonFilePath) throws IOException {
        // converting json file content to JSON String
        String jsonString = FileUtils.readFileToString(new File(jsonFilePath));

        //converting JSON String to List of HashMaps
        ObjectMapper objectMapper = new ObjectMapper();
        List<HashMap<String, String>> data = objectMapper.readValue(jsonString, new TypeReference<List<HashMap<String, String>>>() {
        });
        return data;
    }

    public List<HashMap<String, String>> getJsonDataByFileName(String jsonFileName) throws IOException {
        String jsonFilePath = System.getProperty("user.dir") + "/src/test/resources/RequestBodies/" + jsonFileName;
        return getJsonData(jsonFilePath);
    }


}
