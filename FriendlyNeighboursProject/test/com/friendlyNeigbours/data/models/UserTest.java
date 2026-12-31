package com.friendlyNeigbours.data.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserTest {

    private User user;

    @BeforeEach
    public void setUp() {
        user = new User(
                1,
                "Olalekan",
                "08168758641",
                "A012",
                UserRole.NEIGHBOUR);
    }

    @Test
    public void testUserConstructor() {
        assertEquals(1, user.getId());
        assertEquals("Olalekan", user.getFullName());
        assertEquals("08168758641", user.getPhoneNumber());
        assertEquals("A012", user.getRoomNumber());
        assertEquals(UserRole.NEIGHBOUR, user.getRole());

    }

    @Test
    public void testSetFullName() {
        user.setFullName("Bayo");

        assertEquals("Bayo", user.getFullName());
    }

    @Test
    public void testSetPhoneNumber() {
        user.setPhoneNumber("09161087333");

        assertEquals("09161087333", user.getPhoneNumber());
    }

    @Test
    public void testSetRoomNumber() {
        user.setRoomNumber("B121");

        assertEquals("B121", user.getRoomNumber());
    }
}
