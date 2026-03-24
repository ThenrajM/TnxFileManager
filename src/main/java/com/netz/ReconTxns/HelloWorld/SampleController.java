package com.netz.ReconTxns.HelloWorld;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.Student;
import com.netz.ReconTxns.Service.SampleService;

@RestController
@RequestMapping("/api")
public class SampleController {

    @Autowired
    private SampleService service;

    @GetMapping("/data")
    public List<Student> getAll() {
        return service.getAllData();
    }


}
