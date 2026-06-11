package jobportal.service;

import jobportal.entity.User;
import jobportal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;

import java.net.MalformedURLException;
import java.nio.file.Path;
@Service
@RequiredArgsConstructor
public class ResumeService {

    private final UserRepository userRepository;

    public String uploadResume(MultipartFile file) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        String fileName =
                System.currentTimeMillis()
                        + "_"
                        + file.getOriginalFilename();

        String uploadPath =
                System.getProperty("user.dir")
                        + File.separator
                        + "uploads";

        File uploadDir = new File(uploadPath);

        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        File destination =
                new File(uploadDir, fileName);

        System.out.println("PROJECT DIR = "
                + System.getProperty("user.dir"));
        System.out.println("File Name = " + file.getOriginalFilename());
        System.out.println("Destination = " + destination.getAbsolutePath());
        System.out.println("Exists = " + destination.exists());
        try {
            Path path = destination.toPath();

            Files.copy(
                    file.getInputStream(),
                    destination.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );
            System.out.println("FILE SAVED SUCCESSFULLY");
        }
        catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Upload Failed: " + e.getMessage());
        }


        user.setResumeUrl(fileName);

        userRepository.save(user);

        return "Resume Uploaded Successfully";
    }
    public ResponseEntity<Resource> downloadResume(
            String fileName) {

        try {

            Path path =
                    new File("uploads",
                            fileName)
                            .toPath();

            Resource resource =
                    new UrlResource(
                            path.toUri());

            if (!resource.exists()) {
                throw new RuntimeException(
                        "File not found");
            }

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" +
                                    resource.getFilename() +
                                    "\"")
                    .body(resource);

        } catch (MalformedURLException e) {

            throw new RuntimeException(
                    "Error downloading file");
        }
    }
}