package com.friendlyNeigbours.data.repositories;

import com.friendlyNeigbours.data.models.Neighbour;

import java.util.ArrayList;
import java.util.List;

public class NeighbourRepository {

    private List<Neighbour> neighbours = new ArrayList<>();

    public void save(Neighbour neighbour) {
        neighbours.add(neighbour);
    }

    public Neighbour findWithId(int id) {
        for (Neighbour neighbour : neighbours) {
            if (neighbour.getId() == id) {
                return neighbour;
            }
        }
        return null;
    }

    public List<Neighbour> findAll() {
        return neighbours;
    }

    public void deleteWithId(int id) {
        for (int index = 0; index < neighbours.size(); index++) {
            if (neighbours.get(index).getId() == id) {
                neighbours.remove(index);
                break;
            }
        }
    }
}
