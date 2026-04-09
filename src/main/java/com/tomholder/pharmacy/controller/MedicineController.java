package com.tomholder.pharmacy.controller;

import com.tomholder.pharmacy.entity.Medicine;
import com.tomholder.pharmacy.service.MedicineService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicines")
public class MedicineController{

    private final MedicineService service;

    public MedicineController(MedicineService service){
        this.service = service;
    }

    @GetMapping
    public List<Medicine> getAll(){
        return service.getAll();
    }

    @PostMapping
    public Medicine create(@RequestBody Medicine medicine){
        return service.save(medicine);
    }

    @GetMapping("/search")
    public List<Medicine> search(@RequestParam String name){
        return service.findByName(name);
    }
}
