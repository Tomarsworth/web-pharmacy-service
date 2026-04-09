package com.tomholder.pharmacy.service;

import com.tomholder.pharmacy.entity.Medicine;
import com.tomholder.pharmacy.repository.MedicineRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicineService{

    private final MedicineRepository repository;

    public MedicineService(MedicineRepository repository){
        this.repository = repository;
    }

    public List<Medicine> getAll(){
        return repository.findAll();
    }

    public Medicine save(Medicine medicine){
        return repository.save(medicine);
    }

    public List<Medicine> findByName(String name){
        return repository.findByName(name);
    }
}
