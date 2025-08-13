package web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.model.Car;
import web.service.CarService;
import web.service.CarServiceImpl;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

@Controller

public class CarController {

    CarService carService = new CarServiceImpl();

    @GetMapping("/cars")
    public String getCarswithCount(@RequestParam(value = "count", required = false) Integer count, Model model) {
        List<Car> cars;
        if(count == null) cars = carService.getAll();
        else cars = carService.getCars(count);
        model.addAttribute("cars",cars);
        return "cars";
    }
}
