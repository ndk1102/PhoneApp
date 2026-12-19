package com.example.project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Nguồn dữ liệu duy nhất cho danh sách địa danh (in-memory). */
public final class Database {
    private static final List<Destination> DESTINATIONS = new ArrayList<>();

    static {
        DESTINATIONS.add(new Destination("1", "Vịnh Hạ Long", "Quảng Ninh",
                "Di sản thiên nhiên thế giới", R.drawable.vhl));
        DESTINATIONS.add(new Destination("2", "Phố cổ Hội An", "Quảng Nam",
                "Nét đẹp cổ kính bên sông Hoài", R.drawable.pcha));
        DESTINATIONS.add(new Destination("3", "Đà Lạt", "Lâm Đồng",
                "Thành phố sương mù mộng mơ", R.drawable.dpq));
        DESTINATIONS.add(new Destination("4", "Đảo Phú Quốc", "Kiên Giang",
                "Thiên đường đảo ngọc", R.drawable.vhl));
    }

    private Database() {}

    /** Bản sao chỉ-đọc, tránh bên ngoài sửa trực tiếp danh sách gốc. */
    public static List<Destination> getDestinations() {
        return Collections.unmodifiableList(DESTINATIONS);
    }

    public static List<Destination> getPopular(int limit) {
        return new ArrayList<>(DESTINATIONS.subList(0, Math.min(limit, DESTINATIONS.size())));
    }

    public static Destination findById(String id) {
        for (Destination d : DESTINATIONS) if (d.getId().equals(id)) return d;
        return null;
    }

    public static void addDestination(Destination d) {
        DESTINATIONS.add(d);
    }

    public static void deleteDestination(String id) {
        DESTINATIONS.removeIf(d -> d.getId().equals(id));
    }
}
