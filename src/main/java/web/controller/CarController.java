package web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.model.Car;
import web.service.CarService;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CarController {
    private final CarService carService;

    @Autowired
    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/cars")
    public String printCar(@RequestParam(name = "count", defaultValue = "5") int count, Model model) {
        List<Car> cars = new ArrayList<>();
        cars.add(new Car(1, "BMW", "Black"));
        cars.add(new Car(2, "Toyota", "Red"));
        cars.add(new Car(3, "Renault", "Black"));
        cars.add(new Car(4, "Kia", "White"));
        cars.add(new Car(5, "Lada", "Red"));
        model.addAttribute("cars", carService.getCars(cars, count));
        return "cars";
    }
}
