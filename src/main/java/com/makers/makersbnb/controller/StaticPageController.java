package com.makers.makersbnb.controller;
import com.makers.makersbnb.repository.SpaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;
import java.util.List;
import com.makers.makersbnb.model.Space;
import org.springframework.web.servlet.view.RedirectView;


@Controller
public class StaticPageController {
    @Autowired
    SpaceRepository spaceRepository;

    @GetMapping("/")
    public ModelAndView landingPage(@AuthenticationPrincipal OidcUser oidcUser) {
        ModelAndView modelAndView = new ModelAndView("LandingPage");
        long nSpaces = spaceRepository.count();
        Integer nBookings = 123;
        modelAndView.addObject("nSpaces", nSpaces);
        modelAndView.addObject("nBookings", nBookings);
        String[] reviews = new String[] {"Awesome", "Nice", "Perfect"};
        modelAndView.addObject("reviews", reviews);
        modelAndView.addObject("isLoggedIn", oidcUser != null);
        modelAndView.addObject("user", oidcUser);

        return modelAndView;

    }
    @GetMapping("/contactus")
    public ModelAndView contactUs() {
        ModelAndView modelAndView = new ModelAndView("ContactUs");
        String email = "info@makers.com";
        modelAndView.addObject("email", email);
        return modelAndView;
    }

    @GetMapping("/termsandconditions")
    public ModelAndView termsAndConditions() {
        ModelAndView modelAndView = new ModelAndView("TermsAndCondition");
        String message = "Coming Soon! In the meantime, please behave yourselves.";
        modelAndView.addObject("message", message);
        return modelAndView;
    }
    @GetMapping("/spaces")
    public ModelAndView spaces(){
        ModelAndView modelAndView = new ModelAndView("spaces");
        Iterable<Space> listOfSpaces = spaceRepository.findAll();
        modelAndView.addObject("listOfSpaces", listOfSpaces);
        return modelAndView;

    }
    @GetMapping("/spaces/new")
    public ModelAndView newSpaceForm() {
        // this is the space referred to in th:object (look back at the form code)
        Space space = new Space();
        ModelAndView newSpaceForm = new ModelAndView("spaces/new");
        newSpaceForm.addObject("space", space);
        return newSpaceForm;
    }
    @PostMapping("/spaces")
// Spring Boot uses the form data to create an instance of space
// which is then passed in as an arg here
    public RedirectView create(Space space) {
        spaceRepository.save(space);
        // assumes you already created a method to handle `GET "/spaces"`
        return new RedirectView("/spaces");
    }






}



