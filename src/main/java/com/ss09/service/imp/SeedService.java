package com.ss09.service.imp;

import com.ss09.model.Seed;
import com.ss09.repository.ISeedRepository;
import com.ss09.repository.imp.SeedRepository;
import com.ss09.service.ISeedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
public class SeedService implements ISeedService {
    @Autowired
    private ISeedRepository seedRepository;

    @Override
    public List<Seed> findAll(int age,int size,String searchName) {
        return seedRepository.findAll(age,size,searchName);
    }

    @Override
    public Seed findSeedById(long id) {
        return seedRepository.findSeedById(id);
    }

    @Override
    public long countSeed(String searchName) {
        return seedRepository.countSeed(searchName);
    }

    @Override
    @Transactional
    public boolean saveSeed(Seed seed) {
        return seedRepository.addSeed(seed);
    }

    @Override
    @Transactional
    public boolean deleteSeed(long id) {
        return seedRepository.deleteSeed(id);
    }

    @Override
    @Transactional
    public boolean updateSeed(Seed seed) {
        return seedRepository.updateSeed(seed);
    }
}
