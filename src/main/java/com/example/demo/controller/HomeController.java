package com.example.demo.controller;

import com.example.demo.model.Profile;
import com.example.demo.repo.ProfileRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class HomeController {

    private final ProfileRepository profileRepository;

    public HomeController(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @GetMapping({"/", "/index"})
    public String index(Model model) {
        List<Profile> profiles = profileRepository.findAll();
        model.addAttribute("profiles", profiles);
        return "index";
    }

    @PostMapping("/selectProfile")
    public String selectProfile(@RequestParam("profileId") Long profileId) {
        return "redirect:/main?profileId=" + profileId;
    }

    @GetMapping("/main")
    public String mainPage(@RequestParam("profileId") Long profileId, Model model) {

        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        model.addAttribute("profile", profile);
        return "main";
    }

    // simple embedded chat redirect
    @GetMapping("/chat/{profileId}")
    public String chatRedirect(@PathVariable Long profileId) {
        Optional<Profile> p = profileRepository.findById(profileId);
        return "redirect:" + p.map(Profile::getChatbotLink).orElse("#");
    }
}
