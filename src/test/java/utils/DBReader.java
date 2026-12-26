package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

public class DBReader {

    // WHY: test passes TC number, gets that row's data. No hard-coded data in test.
    public static Map<String, String> getDataByTC(String tcNumber) {
        Map<String, String> data = new HashMap<>(); // HOW: column name -> value
        String query = "SELECT * FROM DemographicData WHERE TCNumber = ?";

        // HOW try-with-resources: connection auto-closes after use, no leak
        try (Connection con = DriverManager.getConnection(
                ConfigReader.get("dbUrl"),
                ConfigReader.get("dbUser"),
                ConfigReader.get("dbPassword"));
             PreparedStatement ps = con.prepareStatement(query)) {

            // WHY PreparedStatement with ?: prevents SQL injection, safe way to pass value
            ps.setString(1, tcNumber);
            ResultSet rs = ps.executeQuery(); // HOW: ResultSet = rows returned by query

            if (rs.next()) { // HOW: move to first row; false means TC not found
                data.put("firstName", rs.getString("FirstName"));
                data.put("lastName", rs.getString("LastName"));
                data.put("email", rs.getString("Email"));
                data.put("mobile", rs.getString("Mobile"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }
}