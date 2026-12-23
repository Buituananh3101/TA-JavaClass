package v07_TryCatchFinally;

import java.util.HashMap;

public class Set {
    public static void main(String[] args) {
        // HashMap<String, Integer> map = new HashMap<>();

        // map.put("Java", 1);
        // map.put("Python", 2);
        // map.put("C++", 3);

        // for (Map.Entry<String, Integer> entry : map.entrySet()) {
        //     System.out.println(entry.getKey() + " : " + entry.getValue());
        // }

        // for(String k : map.keySet()){
        //     System.out.println(map.get(k));
        // }

        // System.out.println(map.containsKey("Java"));
        // System.out.println(map.containsValue(4));

        // // Khong co ham contains(key, value) truc tiep, phai dung get hoac remove
        // System.out.println(map.get("Java") != null && map.get("Java").equals(1));

        String s = "        // // Khong co ham contains(key, value) truc tiep, phai dung get hoac remove\r\n";
        String[] a = s.split("\\s+");

        HashMap<String, Integer> map = new HashMap<>();

        for (String word : a) {
            if (map.containsKey(word)) {
                map.put(word, map.get(word) + 1);
            } else {
                map.put(word, 1);
            }
        }

        System.out.println(map);
    }
}
