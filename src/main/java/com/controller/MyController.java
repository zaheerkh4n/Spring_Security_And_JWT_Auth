package com.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Optional;

import java.util.List;
import com.model.MyModel;
import com.service.MyService;

@RestController
@RequestMapping("api")
public class MyController {

    @Autowired
    private MyService service;

    @GetMapping
    public ResponseEntity<List<MyModel>> getUser() {
        return ResponseEntity.ok(service.getData());
    }

    @GetMapping("{id}")
    public ResponseEntity<MyModel> getOneUser(@PathVariable int id) {
        Optional<MyModel> optional = service.getData(id);
        if (optional.isPresent()) {
            return ResponseEntity.ok(optional.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<MyModel> createUser(@RequestBody MyModel mymodel) {
        return ResponseEntity.ok(service.createData(mymodel));
    }

    @PutMapping("{id}")
    public ResponseEntity<MyModel> updateUser(@RequestBody MyModel mymodel, @PathVariable int id) {
        MyModel updated = service.updateData(mymodel, id);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        } else {
           return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable int id) {
        boolean deleted = service.deleteData(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
