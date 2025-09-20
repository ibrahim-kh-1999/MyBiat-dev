package tn.mybiat.ocr;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.util.UUID;

@Service
public class OcrService {

    @Value("${feature.ocr.enabled:false}")
    private boolean ocrEnabled;

    @Value("${feature.ocr.lang:eng+fra+ara}")
    private String ocrLang;

    public String extractText(MultipartFile file) throws Exception {
        if (!ocrEnabled) return ""; // feature flag off = noop

        File in = File.createTempFile("ocr-in-", "-" + file.getOriginalFilename());
        file.transferTo(in);
        File outBase = new File(in.getParentFile(), "ocr-out-" + UUID.randomUUID());
        ProcessBuilder pb = new ProcessBuilder("tesseract", in.getAbsolutePath(), outBase.getAbsolutePath(), "-l", ocrLang);
        Process p = pb.start();
        int code = p.waitFor();

        if (code != 0) {
            String err = new String(p.getErrorStream().readAllBytes());
            throw new RuntimeException("Tesseract error: " + err);
        }
        File outTxt = new File(outBase.getAbsolutePath() + ".txt");
        String text = Files.readString(outTxt.toPath());
        in.delete(); outTxt.delete(); // clean
        return text;
    }
}
