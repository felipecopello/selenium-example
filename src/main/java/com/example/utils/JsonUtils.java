package com.example.utils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

public class JsonUtils {

  public static List<Map<String, String>> readJsonArray(String filePath) {
    try (FileReader reader = new FileReader(filePath)) {
      Type listType = new TypeToken<List<Map<String, String>>>() {}.getType();
      return new Gson().fromJson(reader, listType);
    } catch (IOException e) {
      throw new RuntimeException("Failed to read JSON file: " + filePath, e);
    }
  }
}
