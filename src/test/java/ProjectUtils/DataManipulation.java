package ProjectUtils;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class DataManipulation {



    public String getValueByKey(List<HashMap<String, String>> dataList, String key) {

        HashMap<String, String> myUser = dataList.get(0); // Get the first user block from the list
        String requiredString = myUser.get(key); // Get the value associated with the key from the first user block
        return requiredString;
    }
}
