package com.example.project;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Tìm kiếm địa danh, không phân biệt hoa/thường và dấu tiếng Việt. */
public final class DestinationFilter {
    private DestinationFilter() {}

    public static String normalize(String s) {
        if (s == null) return "";
        String n = Normalizer.normalize(s, Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "")
                .replace('đ', 'd').replace('Đ', 'D');
        return n.toLowerCase(Locale.ROOT).trim();
    }

    public static List<Destination> filter(List<Destination> source, String query) {
        String q = normalize(query);
        List<Destination> result = new ArrayList<>();
        for (Destination d : source) {
            if (q.isEmpty()
                    || normalize(d.getName()).contains(q)
                    || normalize(d.getLocation()).contains(q)) {
                result.add(d);
            }
        }
        return result;
    }
}
