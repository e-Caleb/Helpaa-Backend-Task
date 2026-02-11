package com.helpaa.errand_api.service;

import com.helpaa.errand_api.dto.ErrandRequest;
import com.helpaa.errand_api.entity.Errand;
import com.helpaa.errand_api.repository.ErrandRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ErrandService {

    private final ErrandRepository errandRepository;

    public ErrandService(ErrandRepository errandRepository) {
        this.errandRepository = errandRepository;
    }

    public Errand createErrand(ErrandRequest request) {
        if (request.title == null || request.title.isEmpty()) {
            throw new RuntimeException("Title must not be empty");
        }

        Errand errand = new Errand();
        errand.setTitle(request.title);
        errand.setDescription(request.description);

        return errandRepository.save(errand);
    }

    public List<Errand> getAllErrands() {
        return errandRepository.findAll();
    }
}
