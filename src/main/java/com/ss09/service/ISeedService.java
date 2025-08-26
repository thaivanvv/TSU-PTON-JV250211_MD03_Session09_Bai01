package com.ss09.service;

import com.ss09.model.Seed;

import java.util.List;

public interface ISeedService {
    List<Seed> findAll(int age,int size,String searchName);
    Seed findSeedById(long id);
    long countSeed(String searchName);
    boolean saveSeed(Seed seed);
    boolean deleteSeed(long id);
    boolean updateSeed(Seed seed);
}
