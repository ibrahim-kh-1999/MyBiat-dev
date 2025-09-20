package tn.mybiat.ocr;

import lombok.Data;

@Data
public class OcrResult {
    private String cin;
    private String firstName;
    private String lastName;
    private String birthDate; // dd/MM/yyyy
    private String rawText;
}