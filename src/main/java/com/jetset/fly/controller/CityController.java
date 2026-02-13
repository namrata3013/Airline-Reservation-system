package com.jetset.fly.controller;

import com.jetset.fly.model.City;
import com.jetset.fly.model.Class;
import com.jetset.fly.service.CityService;
import com.jetset.fly.service.ClassService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/cities")
public class CityController {

    @Autowired
    private CityService cityService;

    @Autowired
    private ClassService classService;

    @GetMapping("/add")
    public String showAddCityForm() {
        return "admin/addCity";
    }

    @PostMapping("/add")
    public String addCity(@RequestParam("cityname") String cityname, Model model) {
        String result = cityService.addCity(cityname);

        if ("DUPLICATE".equals(result)) {
            model.addAttribute("errorMessage", "City already exists!");
        } else if ("RESTORED".equals(result)) {
            model.addAttribute("successMessage", "City restored successfully!");
        }

        // Reload data for city/class view
        List<City> cities = cityService.getAllActiveCities();
        List<Class> classes = classService.getAllActiveClasses();
        model.addAttribute("cities", cities);
        model.addAttribute("classes", classes);

        return "admin/viewCity";
    }

    @GetMapping("/class/delete/{id}")
    public String deleteClass(@PathVariable("id") Long id) {
        classService.softDeleteClass(id);
        return "redirect:/admin/cities/view";
    }

    @PostMapping("/class/add")
    public String addClass(@RequestParam("classname") String classname, Model model) {
        String result = classService.addClass(classname);

        if ("DUPLICATE".equals(result)) {
            model.addAttribute("errorMessage", "Class already exists!");
        } else if ("RESTORED".equals(result)) {
            model.addAttribute("successMessage", "Class restored successfully!");
        } else if ("SUCCESS".equals(result)) {
            model.addAttribute("successMessage", "Class added successfully!");
        }

        List<City> cities = cityService.getAllActiveCities();
        List<Class> classes = classService.getAllActiveClasses();
        model.addAttribute("cities", cities);
        model.addAttribute("classes", classes);

        return "admin/viewCity";
    }


    @GetMapping("/view")
    public String viewCities(Model model) {
        List<City> cities = cityService.getAllActiveCities();
        List<Class> classes = classService.getAllActiveClasses();
        model.addAttribute("cities", cities);
        model.addAttribute("classes", classes);
        return "admin/viewCity";
    }

    @GetMapping("/edit/{id}")
    public String showEditCityForm(@PathVariable Long id, Model model) {
        City city = cityService.getById(id);
        model.addAttribute("city", city);
        return "admin/updateCity";
    }

    @PostMapping("/update")
    public String updateCity(@RequestParam("id") Long id,
                             @RequestParam("cityname") String cityname) {
        cityService.updateCity(id, cityname);
        return "redirect:/admin/cities/view";
    }

    @GetMapping("/delete/{id}")
    public String deleteCity(@PathVariable("id") Long id) {
        cityService.softDeleteCity(id);
        return "redirect:/admin/cities/view";
    }
}
