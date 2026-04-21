package com.app.controller;

import com.app.entity.JobForm;
import com.app.repository.JobRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    @PostMapping("/apply")
    public Object applyJob(
            @RequestParam("name") String name,
            @RequestParam("phone") String phone,
            @RequestParam("email") String email,
            @RequestParam("qualification") String qualification,
            @RequestParam("position") String position,
            @RequestParam("address") String address,
            @RequestParam("file") MultipartFile file
    ) {

        try {
            // ✅ File Save
            String fileName = file.getOriginalFilename();
            String uploadDir = System.getProperty("user.dir") + "/uploads/";

            File dir = new File(uploadDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            File dest = new File(uploadDir + fileName);
            file.transferTo(dest);

            // ✅ Database Save
            JobForm form = new JobForm();
            form.setName(name);
            form.setPhone(phone);
            form.setEmail(email);
            form.setQualification(qualification);
            form.setPosition(position);
            form.setAddress(address);

            jobRepository.save(form);

            return "Saved Successfully with file: " + fileName;

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}