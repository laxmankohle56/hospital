package com.example.hospital;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HospitalService {

    @Autowired
    private HospitalRepo hr;

    public void savedata(Hospital hos) {
        hr.save(hos);
    }

    public List<Hospital> getdata() {
        return hr.findAll();
    }

    public void Deletedata (int i) {
        hr.deleteById(i);
    }
     public Hospital findid(int i) {
        Optional<Hospital> opt = hr.findById(i);
        Hospital hos ;
        if (opt.isPresent()) {
            hos = opt.get();
            return hos;
        } else {
            throw new RuntimeException("Hospiatal id is not found = " + i);
        }

    }

}
// public List<Employee> getallEmp()
// {
// return er.findAll();
// }