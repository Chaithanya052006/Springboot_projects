package org.example.students.Controller;

import org.example.students.Entity.SEntity;
import org.example.students.Service.SService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Scon {
    @Autowired
    private SService ser;

    @PostMapping("/std")
    public SEntity std(@RequestBody SEntity s)
    {
        return ser.storeData(s);
    }
   @GetMapping("/getAll")
    public List<SEntity> std()
   {
       return ser.getAll();
   }




}
