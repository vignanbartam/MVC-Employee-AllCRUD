package com.lpu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.lpu.Entity.Employee;
import com.lpu.dao.Employeedao;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private Employeedao dao;

    @RequestMapping("/home")
    public String home(Model model) {
        model.addAttribute("list", dao.getAll());
        return "displayall";
    }

    @RequestMapping("/savePage")
    public String savePage(Model model) {
        model.addAttribute("emp", new Employee());
        return "save";
    }

    @RequestMapping(value="/save", method=RequestMethod.POST)
    public String save(@ModelAttribute("emp") Employee e, Model model) {
        dao.save(e);
        model.addAttribute("list", dao.getAll());
        return "displayall";
    }

    @RequestMapping("/edit")
    public String edit(@RequestParam("id") int id, Model model) {
        model.addAttribute("emp", dao.getById(id));
        return "update";
    }

    @RequestMapping(value="/update", method=RequestMethod.POST)
    public String update(@ModelAttribute("emp") Employee e, Model model) {
        dao.update(e);
        model.addAttribute("list", dao.getAll());
        return "displayall";
    }

    @RequestMapping("/delete")
    public String delete(@RequestParam("id") int id, Model model) {
        dao.delete(id);
        model.addAttribute("list", dao.getAll());
        return "displayall";
    }
}