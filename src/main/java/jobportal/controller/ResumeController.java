package jobportal.controller;

import org.springframework.core.io.Resource;
import jobportal.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/resume")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    @PostMapping("/upload")
    public String uploadResume(
            @RequestParam("file")
            MultipartFile file) {

        return resumeService.uploadResume(file);
    }
    @GetMapping("/{fileName}")
    public ResponseEntity<Resource> downloadResume(
            @PathVariable String fileName) {

        return resumeService.downloadResume(fileName);
    }
}