package com.makers.makersbnb.controller;
import com.makers.makersbnb.model.Space;
import com.makers.makersbnb.model.Staff;
import com.makers.makersbnb.repository.SpaceRepository;
import com.makers.makersbnb.repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;


@Controller
public class StaffController {
    @Autowired
    StaffRepository staffRepository;

    @GetMapping("/team")
    public ModelAndView team(){
        ModelAndView modelAndView = new ModelAndView("/team");
        Iterable<Staff> listOfStaff = staffRepository.findAll();
        modelAndView.addObject("listOfStaff", listOfStaff);
        return modelAndView;
    }

    @GetMapping("/team/new")
    public ModelAndView newTeamMemberForm() {
        ModelAndView modelAndView = new ModelAndView("team/new");
        modelAndView.addObject("staff", new Staff());
        return modelAndView;
    }
    @PostMapping("/team/new")
    public RedirectView create(Staff staff) {
        staffRepository.save(staff);
        return new RedirectView("/team");
    }


}