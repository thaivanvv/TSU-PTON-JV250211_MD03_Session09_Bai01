package com.ss09.repository;

import com.ss09.model.Seed;

import java.util.List;

public interface ISeedRepository {
    List<Seed> findAll(int page, int size,String searchName);
    boolean addSeed(Seed seed);
    boolean updateSeed(Seed seed);
    boolean deleteSeed(long id);
    Seed findSeedById(long id);
    long countSeed(String searchName);
}
