package com.example.project;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.List;
import org.junit.Test;

public class DestinationFilterTest {
    private final List<Destination> data = Arrays.asList(
            new Destination("1", "Vịnh Hạ Long", "Quảng Ninh", "", 0),
            new Destination("2", "Đà Lạt", "Lâm Đồng", "", 0));

    @Test public void emptyQueryReturnsAll() {
        assertEquals(2, DestinationFilter.filter(data, "").size());
    }
    @Test public void ignoresDiacriticsAndCase() {
        assertEquals("2", DestinationFilter.filter(data, "da lat").get(0).getId());
        assertEquals("1", DestinationFilter.filter(data, "QUANG NINH").get(0).getId());
    }
    @Test public void noMatch() {
        assertEquals(0, DestinationFilter.filter(data, "xyz").size());
    }
}
