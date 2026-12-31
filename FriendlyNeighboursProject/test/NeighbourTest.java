package com.friendlyNeigbours.data.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NeighbourTest {

    private Neighbour neighbour;

    @BeforeEach
    public void setUp() {
        neighbour = new Neighbour(
                1,
                "Olalekan",
                "08168758641",
                "A012");
    }

    @Test
    public void testNeighbourConstructor() {
        assertEquals(1, neighbour.getId());
        assertEquals("Olalekan", neighbour.getFullName());
        assertEquals("08168758641", neighbour.getPhoneNumber());
        assertEquals("A012", neighbour.getRoomNumber());
    }

    @Test
    public void testNeighbourCanUpdateFullName() {
        neighbour.setFullName("Bayo");

        assertEquals("Bayo", neighbour.getFullName());
    }

    @Test
    public void testNeighbourCanUpdatePhoneNumber() {
        neighbour.setPhoneNumber("09161087333");

        assertEquals("09161087333", neighbour.getPhoneNumber());
    }

    @Test
    public void testNeighbourCanUpdateRoomNumber() {
        neighbour.setRoomNumber("B121");

        assertEquals("B121", neighbour.getRoomNumber());
    }
}