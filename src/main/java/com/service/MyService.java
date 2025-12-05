package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import com.model.MyModel;
import com.repository.Myrepository;

@Service
public class MyService {

    @Autowired
    private Myrepository repo;
    public List<MyModel> getData() {
        return repo.findAll();
    }

    public Optional<MyModel> getData(int id) {
        return repo.findById(id);
    }

    public MyModel createData(MyModel mymodel) {
        return repo.save(mymodel);
    }

    public MyModel updateData(MyModel mymodel, int id) {
        Optional<MyModel> optional = repo.findById(id);
        if (optional.isPresent()) {
            MyModel existing = optional.get();
            existing.setName(mymodel.getName());
            existing.setMarks(mymodel.getMarks());
            existing.setCity(mymodel.getCity());
            return repo.save(existing);
        } else {
            return null;
        }
    }

    public boolean deleteData(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
