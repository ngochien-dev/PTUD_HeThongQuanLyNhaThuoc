/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.util.HashMap;
import java.util.Map;

public class Session {
    private static Session instance;
    private Map<String, Object> sessionData;

    // Constructor
    private Session() {
        sessionData = new HashMap<>();
    }

    public static Session getInstance() {
        if (instance == null) {
            instance = new Session();
        }
        return instance;
    }

    // Phương thức để lấy giá trị
    public Object get(String key) {
        return sessionData.get(key);
    }

    // Phương thức để lưu giá trị
    public void put(String key, Object value) {
        sessionData.put(key, value);
    }

    // Phương thức để lấy giá trị hoặc giá trị mặc định nếu không tìm thấy
    public Object getOrDefault(String key, Object defaultValue) {
        return sessionData.getOrDefault(key, defaultValue);
    }
}
