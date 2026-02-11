package com.helpaa.errand_api.controller;

import com.helpaa.errand_api.dto.ErrandRequest;
import com.helpaa.errand_api.entity.Errand;
import com.helpaa.errand_api.service.ErrandService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/errands")
public class ErrandController {

    private final ErrandService errandService;

    public ErrandController(ErrandService errandService) {
        this.errandService = errandService;
    }

    @PostMapping("/create")
    public Errand create(@RequestBody ErrandRequest request) {
        return errandService.createErrand(request);
    }

    @GetMapping
    public List<Errand> getAll() {
        return errandService.getAllErrands();
    }
}
