package com.noy.hr.finance.file.controller;

import com.noy.hr.finance.file.FileService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/file")
public class FileController {

    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    @PostMapping("/upload")
    public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file,
                                    @RequestParam(value = "object", required = false) String object) throws Exception {
        String objectName = (object != null && !object.isEmpty()) ? object : file.getOriginalFilename();
        fileService.upload(objectName, file.getInputStream(), file.getSize(), file.getContentType());
        return ResponseEntity.ok(objectName);
    }

    @GetMapping("/download/{object}")
    public ResponseEntity<byte[]> download(@PathVariable("object") String object) throws Exception {
        try (InputStream is = fileService.get(object)) {
            byte[] bytes = is.readAllBytes();
            String filename = URLEncoder.encode(object, StandardCharsets.UTF_8.name());
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .body(bytes);
        }
    }

    @GetMapping("/presigned/{object}")
    public ResponseEntity<String> presigned(@PathVariable("object") String object,
                                            @RequestParam(value = "minutes", defaultValue = "60") int minutes) throws Exception {
        String url = fileService.presignedGet(object, minutes);
        return ResponseEntity.ok(url);
    }
}