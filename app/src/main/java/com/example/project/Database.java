package com.example.project;
import java.util.ArrayList;
import java.util.List;
public class Database {
    private static final List<Destination> destinations = new ArrayList<>();

    static {
        destinations.add(new Destination("1", "Vịnh Hạ Long", "Quảng Ninh", "Di sản thiên nhiên thế giới", R.drawable.vhl));
        destinations.add(new Destination("2", "Phố cổ Hội An", "Quảng Nam", "Nét đẹp cổ kính bên sông Hoài", R.drawable.vhl));
        destinations.add(new Destination("3", "Đà Lạt", "Lâm Đồng", "Thành phố sương mù mộng mơ", R.drawable.vhl));
    }

    public static List<Destination> getDestinations() {
        return destinations;
    }

    public static void addDestination(Destination d) {
        destinations.add(d);
    }

    public static void deleteDestination(String id) {
        destinations.removeIf(d -> d.getId().equals(id));
    }
}

