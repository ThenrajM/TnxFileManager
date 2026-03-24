package com.netz.ReconTxns.Service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.netz.ReconTxns.Model.SampleModel;
import com.netz.ReconTxns.Model.Student;
import com.netz.ReconTxns.Repository.SampleRepository;

@Service
public class SampleService {

    @Autowired
    private SampleRepository repo;

    public List<Student>getAllData() 
    {
        return (List<Student>) repo.findAll();
    }

}
