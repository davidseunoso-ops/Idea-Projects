package com.friendlyNeigbours.data.repositories;

import com.friendlyNeigbours.data.models.Neighbour;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NeighbourRepositoryTest {

    private NeighbourRepository neighbourRepository;
    private Neighbour neighbour;

    @BeforeEach
    public void setUp() {
        neighbourRepository = new NeighbourRepository();
        neighbour = new Neighbour(
                1,
                "Olalekan",
                "08168758641",
                "A012");
    }

    @Test
    public void testSaveNeighbour() {
        neighbourRepository.save(neighbour);

        assertEquals(1, neighbourRepository.findAll().size());
    }

    @Test
    public void testFindNeighbourById() {
        neighbourRepository.save(neighbour);

        Neighbour foundNeighbour = neighbourRepository.findWithId(1);

        assertEquals("Olalekan", foundNeighbour.getFullName());
    }

    @Test
    public void testFindAllNeighbours() {
        neighbourRepository.save(neighbour);

        assertEquals(1, neighbourRepository.findAll().size());
    }

    @Test
    public void testDeleteNeighbourById() {
        neighbourRepository.save(neighbour);

        neighbourRepository.deleteWithId(1);

        assertEquals(0, neighbourRepository.findAll().size());
    }

    @Test
    public void testFindNeighbourByIdWhenNeighbourDoesNotExist() {
        assertNull(neighbourRepository.findWithId(5));
    }
}