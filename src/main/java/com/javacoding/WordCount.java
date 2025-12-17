package com.javacoding;

import java.util.HashMap;
import java.util.Map;

public class WordCount {
    public static Map<String, Integer> solution(String sentence) {
        String[] words = sentence.toLowerCase().replaceAll("[^a-zA-Z ]", "").split("\\s+");

        Map<String, Integer> map = new HashMap<>();

        for(String s : words) {
//            if (map.containsKey(words[i])) {
//                map.put(words[i], map.get(words[i])+1);
//            } else {
//                map.put(words[i], 1);
//            }
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        return map;
    }

    public static void main(String[] args) {
        System.out.println("exemplo: " + solution("mais uma frase uma aqui uma ola"));
    }
}
