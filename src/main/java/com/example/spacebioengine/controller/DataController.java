package com.example.spacebioengine.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;  // <- Ye import zaruri hai
import java.util.Arrays;
public class DataController {

    @GetMapping("/api/experiments")
    public List<String> getExperiments() {
        return List.of(
                "Plant growth in zero gravity",
                "Microbial resistance study",
                "Radiation effect on human cells");
    }
}