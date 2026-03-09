package com.example.challenge03;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Sample: Poor naming and complex flow
 * Challenge: Better names, extract methods, type safety
 */
public class DataService {
    public Map<String, Object> proc(List<Map<String, Object>> d, Map<String, Object> c) {
        Map<String, Object> r = new HashMap<>();
        List<Map<String, Object>> rd = new ArrayList<>();
        int tc = 0;
        double ts = 0;
        
        for (Map<String, Object> i : d) {
            String t = (String) i.get("t");
            Object v = i.get("v");
            
            if (t != null && v != null && (t.equals("A") || t.equals("B"))) {
                double dv = v instanceof Integer ? ((Integer) v).doubleValue() : (Double) v;
                
                if (dv > 0) {
                    if (c.containsKey("m")) {
                        dv = dv * ((Double) c.get("m"));
                    }
                    rd.add(Map.of("id", i.get("id"), "val", dv));
                    tc++;
                    ts += dv;
                }
            }
        }
        
        r.put("results", rd);
        r.put("count", tc);
        r.put("sum", ts);
        
        return r;
    }
    
    // Example usage
    public static void main(String[] args) {
        DataService service = new DataService();
        
        List<Map<String, Object>> data = List.of(
            Map.of("id", 1, "t", "A", "v", 100),
            Map.of("id", 2, "t", "B", "v", 200.5),
            Map.of("id", 3, "t", "C", "v", 50)
        );
        
        Map<String, Object> config = Map.of("m", 1.5);
        
        Map<String, Object> result = service.proc(data, config);
        System.out.println("Results: " + result);
    }
}
