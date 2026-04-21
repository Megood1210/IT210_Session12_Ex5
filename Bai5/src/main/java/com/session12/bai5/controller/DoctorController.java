package com.session12.bai5.controller;

import com.session12.bai5.model.Doctor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/doctors")
public class DoctorController {
    private List<Doctor> list = new ArrayList<>();

    @Value("${hospital.name}")
    private String hospitalName;

    @GetMapping
    public String listDoctors(Model model) {
        model.addAttribute("doctors", list);
        model.addAttribute("hospital", hospitalName);
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "add";
    }

    @PostMapping("/add")
    public String addDoctor(@ModelAttribute Doctor doctor) {
        list.add(doctor);
        return "redirect:/doctors";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable String id, Model model) {
        for (Doctor d : list) {
            if (d.getId().equals(id)) {
                model.addAttribute("doctor", d);
                break;
            }
        }
        return "edit";
    }

    @PostMapping("/edit")
    public String updateDoctor(@ModelAttribute Doctor doctor) {
        for (Doctor d : list) {
            if (d.getId().equals(doctor.getId())) {
                list.remove(d);
                list.add(doctor);
                break;
            }
        }
        return "redirect:/doctors";
    }

    @GetMapping("/search")
    public String search(@RequestParam String phone, Model model) {
        List<Doctor> result = new ArrayList<>();
        for (Doctor d : list) {
            if (d.getPhone().contains(phone)) {
                result.add(d);
            }
        }
        model.addAttribute("doctors", result);
        return "list";
    }
}