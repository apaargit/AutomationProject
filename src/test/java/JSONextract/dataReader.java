package JSONextract;

import net.bytebuddy.jar.asm.Handle;
import org.apache.commons.io.FileUtils;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class dataReader {
    public List<HashMap<String,String>> getJsonDatatoMap() throws IOException {
        //reading JSON to string
        String jsonContent=FileUtils.readFileToString(new File("src/test/java/JSONextract/PurchaseOrder.json"));

        //Convert String to Hashmap
        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String,String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>() {
        });
        //{map,map}
        return data;


    }

}
