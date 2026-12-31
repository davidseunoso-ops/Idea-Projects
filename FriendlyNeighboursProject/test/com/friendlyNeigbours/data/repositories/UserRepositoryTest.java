package com.friendlyNeigbours.data.repositories;

import com.friendlyNeigbours.data.models.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserRepositoryTest {

    private UserRepository userRepository;
    private User user;

    @BeforeEach
    public void setUp() {
        userRepository = new UserRepository();
        user = new User(
                1,
                "Olalekan",
                "08168758641",
                "A012");
    }

    @Test
    public void testSaveUser() {
        userRepository.save(user);

        assertEquals(1, userRepository.findAll().size());
    }

    @Test
    public void testFindUserById() {
        userRepository.save(user);

        User foundUser = userRepository.findWithId(1);

        assertEquals("Olalekan", foundUser.getFullName());
    }

    @Test
    public void testFindAllUsers() {
        userRepository.save(user);

        assertEquals(1, userRepository.findAll().size());
    }

    @Test
    public void testDeleteUserById() {
        userRepository.save(user);

        userRepository.deleteWithId(1);

        assertEquals(0, userRepository.findAll().size());
    }

    @Test
    public void testFindUserWithId_WhenUserDoesNotExist() {
        assertNull(userRepository.findWithId(5));
    }
}