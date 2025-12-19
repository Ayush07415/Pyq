package com.example.wbjee_pyq.controller;

import com.example.wbjee_pyq.service.PyqService;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/pyq")
public class PyqController {

    private final PyqService pyqService;

    public PyqController(PyqService pyqService) {
        this.pyqService = pyqService;
    }

    @GetMapping
    public Map<Integer, ?> getAllPyqs() {
        return pyqService.getAllPyqs();
    }

    @GetMapping("/view/{year}/{paper}")
    public ResponseEntity<Resource> viewPaper(
            @PathVariable Integer year,
            @PathVariable String paper) throws Exception {

        Resource resource = pyqService.loadPaper(year, paper);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }

    @GetMapping("/download/{year}/{paper}")
    public ResponseEntity<Resource> downloadPaper(
            @PathVariable Integer year,
            @PathVariable String paper) throws Exception {

        Resource resource = pyqService.loadPaper(year, paper);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }
}
