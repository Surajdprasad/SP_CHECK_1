package com.example.demo.controller;

import com.example.demo.model.Profile;
import com.example.demo.repo.ProfileRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Controller
@RequestMapping("/admin/profiles")
public class AdminController {

    private final ProfileRepository profileRepository;

    public AdminController(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("profiles", profileRepository.findAll());
        return "admin/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("profile", new Profile());
        return "admin/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        profileRepository.findById(id).ifPresent(p -> model.addAttribute("profile", p));
        return "admin/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        profileRepository.deleteById(id);
        return "redirect:/admin/profiles";
    }

    // ONLY ONE SAVE METHOD → handles file upload + saving
    @PostMapping("/save")
    public String save(@ModelAttribute Profile profile,
                       @RequestParam("logoFile") MultipartFile logoFile) {

        try {
            if (!logoFile.isEmpty()) {
                String uploadDir = "uploads/";
                String fileName = System.currentTimeMillis() + "_" + logoFile.getOriginalFilename();

                Path uploadPath = Paths.get(uploadDir);
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                Files.copy(
                        logoFile.getInputStream(),
                        Paths.get(uploadDir + fileName),
                        StandardCopyOption.REPLACE_EXISTING
                );

                profile.setLogoPath("/uploads/" + fileName);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        profileRepository.save(profile);
        return "redirect:/admin/profiles";
    }
}
