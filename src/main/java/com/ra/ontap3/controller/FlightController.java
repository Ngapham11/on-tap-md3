package com.ra.ontap3.controller;

import com.ra.ontap3.dto.FlightDto;
import com.ra.ontap3.model.Flight;
import com.ra.ontap3.model.Status;
import com.ra.ontap3.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/")
public class FlightController {
    @Autowired
    private FlightService flightService;
    @GetMapping("")
    public String flightList(@RequestParam(name = "page",defaultValue = "1")int page,
                             @RequestParam(name = "size",defaultValue = "3")int size,
                             @RequestParam(name = "searchFlightName",defaultValue = "")String searchFlightName,
                             @RequestParam(name = "searchStartingPoint",defaultValue = "")String searchStartingPoint,
                             @RequestParam(name = "searchDestination",defaultValue = "")String searchDestination,
                             Model model) {
        int totalFlight=flightService.getFlightsCount(searchFlightName,searchStartingPoint,searchDestination);
        int totalPage=(int) Math.ceil((double)totalFlight/size);
        List<Flight>flightList=flightService.getFlightsPagination(page,size,searchFlightName,searchStartingPoint,searchDestination);
        model.addAttribute("flightList",flightList);
        model.addAttribute("totalPage",totalPage);
        model.addAttribute("page",page);
        return "flight_home";
    }
    @GetMapping("update/{id}")
    public String updateFlight(@PathVariable int id, Model model) {
        FlightDto flightDto = flightService.findFlightDtoById(id);
        model.addAttribute("statusList", Status.values());
        model.addAttribute("flightDto",flightDto);
        return "update_flight";
    }
    @PostMapping("update")
    public String updateFlight(@Valid @ModelAttribute("flightDto") FlightDto flightDto, BindingResult bindingResult,
                               Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("flightDto", flightDto);
            return "update_flight";
        }flightService.updateFlight(flightDto);
        return "redirect:/";
    }
    @GetMapping("add_flight")
    public String addFlight(Model model) {
        model.addAttribute("statusList", Status.values());
        model.addAttribute("flightDto", new FlightDto());
        return "add_flight";
    }
    @PostMapping("add_flight")
    public String addFlight(@Valid @ModelAttribute("flightDto")FlightDto flightDto, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("flightDto", flightDto);
            return "add_flight";
        }flightService.addFlight(flightDto);
        return "redirect:/";

    }
    @GetMapping("delete/{id}")
    public String deleteFlight(@PathVariable int id, Model model) {
        flightService.deleteFlight(id);
        return "redirect:/";
    }
}
