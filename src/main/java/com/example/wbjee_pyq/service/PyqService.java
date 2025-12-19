package com.example.wbjee_pyq.service;

import com.example.wbjee_pyq.model.PyqPaper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;


@Service
public class PyqService {

    @Value("${pyq.storage.path}")
    private String basePath;

    // 📌 List all years + papers
    public Map<Integer, List<PyqPaper>> getAllPyqs() {

        Map<Integer, List<PyqPaper>> data = new TreeMap<>();

        File root = new File(basePath);
        File[] yearDirs = root.listFiles(File::isDirectory);

        if (yearDirs != null) {
            for (File yearDir : yearDirs) {
                int year = Integer.parseInt(yearDir.getName());
                List<PyqPaper> papers = new ArrayList<>();

                if (new File(yearDir, "paper1.pdf").exists()) {
                    papers.add(new PyqPaper(year, "paper1", "Mathematics"));
                }
                if (new File(yearDir, "paper2.pdf").exists()) {
                    papers.add(new PyqPaper(year, "paper2", "Physics & Chemistry"));
                }

                data.put(year, papers);
            }
        }
        return data;
    }

    // 📥 Download
    public Resource loadPaper(int year, String paper) throws Exception {
        Path path = Paths.get(basePath, String.valueOf(year), paper + ".pdf");
        return new UrlResource(path.toUri());
    }
}
