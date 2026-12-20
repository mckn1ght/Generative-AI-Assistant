package controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import service.UploadService;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final UploadService uploadService;

    public DocumentController(UploadService uploadService) {
        this.uploadService = uploadService;
    }

    @PostMapping("/upload")
    public ResponseEntity<Map<String, Object>> upload(@RequestParam("file") MultipartFile file) throws IOException {
        int chunks = uploadService.ingest(file);
        return ResponseEntity.ok(Map.of("file", String.valueOf(file.getOriginalFilename()), "chunks", chunks));
    }


    //get ALL
}
