package utils;

import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class DataDriven {
    private static JSONObject jsonData;

    static {
        try {
            String path="src//main//resources//loginData.json";
            String content= Files.readString(new File(path).toPath());
            jsonData=new JSONObject(content);
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
    public static JSONObject getValidUser() {
        return jsonData.getJSONObject("validUser");
    }

    public static JSONObject getInvalidUser() {
        return jsonData.getJSONObject("invalidUser");
    }

    public static JSONObject getEmptyPassword() {
        return jsonData.getJSONObject("emptyPassword");
}
}
