package com.example.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

  private static final Properties properties = new Properties();

  static {
    try (InputStream fis = new FileInputStream("src/test/resources/config.properties")) {
      properties.load(fis);
    } catch (IOException e) {
      e.printStackTrace();
      throw new RuntimeException("Failed to load config.properties");
    }
  }

  public static String get(String key) {
    return properties.getProperty(key);
  }
}
