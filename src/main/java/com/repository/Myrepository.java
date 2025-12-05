package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.model.MyModel;

public interface Myrepository extends JpaRepository<MyModel, Integer> {

}
