package tn.mybiat.ocr;


import java.util.regex.*;

public final class OcrParser {
    private static final Pattern CIN = Pattern.compile("(CIN|N°)[:\\s]*([0-9]{8})");
    private static final Pattern DOB = Pattern.compile("(Né\\s*le|Date\\s*Naissance)[:\\s]*([0-9]{2}/[0-9]{2}/[0-9]{4})", Pattern.CASE_INSENSITIVE);

    public static OcrResult parse(String raw) {
        OcrResult r = new OcrResult();
        var m1 = CIN.matcher(raw); if (m1.find()) r.setCin(m1.group(2));
        var m2 = DOB.matcher(raw); if (m2.find()) r.setBirthDate(m2.group(2));
        // Option: heuristiques pour Nom/Prénom à partir des lignes
        return r;
    }
}
