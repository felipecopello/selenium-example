package com.example.providers;

import com.example.utils.JsonUtils;
import java.util.List;
import java.util.Map;
import org.testng.annotations.DataProvider;

public class LoginDataProvider {

  @DataProvider(name = "loginFromJson")
  public static Object[][] loginFromJson() {
    List<Map<String, String>> data =
        JsonUtils.readJsonArray("src/main/resources/data/invalidLoginCredentials.json");
    Object[][] result = new Object[data.size()][2];

    for (int i = 0; i < data.size(); i++) {
      result[i][0] = data.get(i).get("username");
      result[i][1] = data.get(i).get("password");
    }

    return result;
  }
}
