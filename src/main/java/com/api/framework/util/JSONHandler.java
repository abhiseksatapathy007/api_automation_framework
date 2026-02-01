package com.api.framework.util;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;

/**
 * Utility class for JSON operations
 */
public class JSONHandler {

    public String readFileAsString(String file) throws Exception {
        return new String(Files.readAllBytes(Paths.get(file)));
    }

    @SuppressWarnings("unchecked")
    public void writeinJSONFile(String filePath, String Key, String Value)
            throws JsonIOException, JsonSyntaxException, IOException, ParseException {
        JSONParser jsonParser = new JSONParser();
        Object obj = jsonParser.parse(new FileReader(filePath));
        JSONArray jsonArray = (JSONArray) obj;

        System.out.println(jsonArray);

        JSONObject jobj = new JSONObject();
        jobj.put(Key, Value);
        jsonArray.add(jobj);

        System.out.println(jsonArray);
        FileWriter file = new FileWriter(filePath);
        file.write(jsonArray.toJSONString());
        file.flush();
        file.close();

    }
}

