package org.example.students.Service;


import org.example.students.Entity.SEntity;
import org.example.students.Repo.Srepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Service
public class SService {
    @Autowired
    private Srepo srepo;
    public SEntity storeData(SEntity s)
    {
        if(s.getAge()>0)
        {
            return srepo.save(s);
        }
        return null;

    }

    public List<SEntity> getAll()
    {
        return srepo.findAll();
    }

}
