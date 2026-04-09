package com.example.hospital;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller

public class HospitalController {

    @Autowired
    private HospitalService hs;

    @GetMapping("/")
    public String Redpage() {
        return "Red";
    }

    @GetMapping("/insert")
    public String demo(Model model) {
        model.addAttribute("doctor", new Hospital());
        return "Home";
    }

    @PostMapping("/save")
    public String Storedata(@ModelAttribute("doctor") Hospital hos) {
        hs.savedata(hos);
        return "Home";
    }

    @GetMapping("/view")
    public String viewdata(Model m) {
        m.addAttribute("Alldata", hs.getdata());
        return "View";
    }

    @GetMapping("delete/{id}")
    public String Delete(@PathVariable("id") int i) {
        hs.Deletedata(i);
        return "redirect:/view";
    }

    @GetMapping("/edit/{id}")
    public String Update(@PathVariable("id") int i, Model m) {
        Hospital hospital = hs.findid(i);
        m.addAttribute("doctor", hospital);
        return "editdata";
    }

}
