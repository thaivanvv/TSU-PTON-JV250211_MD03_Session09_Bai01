package com.ss09.repository.imp;

//import com.ss09.model.Seed;
//import com.ss09.repository.SeedRepositoryImp;
//import org.springframework.stereotype.Repository;
//
//import javax.persistence.EntityManager;
//import javax.persistence.PersistenceContext;
//import javax.transaction.Transactional;
//import java.util.List;
import com.ss09.model.Seed;
import com.ss09.repository.ISeedRepository;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Repository;


import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class SeedRepository implements ISeedRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void display(){
        System.out.println("xin chao");
    }

    @Override
    public List<Seed> findAll(int page, int size, String searchName) {
        int offset = (page -1 )*size;
        return entityManager.createQuery("from Seed where seedName like concat('%',:searchName,'%') ", Seed.class)
                .setParameter("searchName",searchName)
                .setFirstResult(offset)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public boolean addSeed(Seed seed) {
        try{
            entityManager.persist(seed);
            return true;
        } catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updateSeed(Seed seed) {
        try{
            entityManager.merge(seed);
            return true;
        } catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteSeed(long id) {
        try{
            Seed seed = findSeedById(id);
            entityManager.remove(seed);
            return true;
        }  catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Seed findSeedById(long id) {
        return entityManager.createQuery("from Seed where id = :id",Seed.class)
                .setParameter("id",id)
                .getSingleResult();
    }

    @Override
    public long countSeed(String searchName) {
        return entityManager.createQuery("select count(s) from Seed s where seedName like concat('%',:searchName,'%') ",Long.class)
                .setParameter("searchName",searchName)
                .getSingleResult();
    }
}
