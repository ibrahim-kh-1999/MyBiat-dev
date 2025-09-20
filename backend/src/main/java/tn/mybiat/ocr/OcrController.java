package tn.mybiat.ocr;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tn.mybiat.ocr.OcrService;

@RestController @RequestMapping("/api/ocr") @RequiredArgsConstructor
public class OcrController {
    private final OcrService ocrService;

    @PostMapping("/extract")
    @PreAuthorize("hasAnyRole('SUPERADMIN','BRANCH_ADMIN','CLIENT')")
    public ResponseEntity<?> extract(@RequestParam("file") MultipartFile file) throws Exception {
        String text = ocrService.extractText(file);
        return ResponseEntity.ok().body(new OcrResponse(text));
    }

    record OcrResponse(String text){}
}
