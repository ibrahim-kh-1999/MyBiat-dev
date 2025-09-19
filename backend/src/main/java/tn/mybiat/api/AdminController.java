package tn.mybiat.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tn.mybiat.blacklist.BlacklistService;
import tn.mybiat.onboarding.AccountApplication;
import tn.mybiat.onboarding.AccountApplicationRepository;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
  private final AccountApplicationRepository apps;

  private final BlacklistService svc;
  private final BlacklistService bl;

  public AdminController(AccountApplicationRepository apps, BlacklistService svc, BlacklistService bl) {
    this.apps = apps; this.svc = svc; this.bl = bl;
  }

  @GetMapping("/applications")
  public List<AccountApplication> all() { return apps.findAll(); }

  @PostMapping("/applications/{id}/approve")
  public ResponseEntity<?> approve(@PathVariable Long id) {
    var app = apps.findById(id).orElse(null);
    if (app == null) return ResponseEntity.notFound().build();
    app.setStatus("APPROVED");
    apps.save(app);
    return ResponseEntity.ok(Map.of("status","APPROVED"));
  }

  @PostMapping("/applications/{id}/reject")
  public ResponseEntity<?> reject(@PathVariable Long id, @RequestBody Map<String,String> body) {
    var app = apps.findById(id).orElse(null);
    if (app == null) return ResponseEntity.notFound().build();
    app.setStatus("REJECTED");
    apps.save(app);
    return ResponseEntity.ok(Map.of("status","REJECTED","reason", body.getOrDefault("reason","")));
  }




  @PreAuthorize("hasAnyRole('BRANCH_ADMIN','SUPERADMIN')")
  @Operation(summary = "Import BlackList")
  @PostMapping(
          value = "/blacklist/upload",
          consumes = MediaType.MULTIPART_FORM_DATA_VALUE
  )
  public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file) throws Exception {
    bl.importCsv(file);
    int n = svc.importCsv(file);
    return ResponseEntity.ok().body("{\"imported\":"+n+"}");
  }



  @PreAuthorize("hasAnyRole('BRANCH_ADMIN','SUPERADMIN')")
  @Operation(summary = "Vérifie si un CIN est blacklisté")
  @GetMapping("/blacklist/{cin}")
  public ResponseEntity<Map<String, Boolean>> check(
          @Parameter(description = "Le CIN du client à vérifier", example = "12345678")
          @PathVariable("cin") String cin) {  // préciser le nom du path variable

    boolean hit = svc.isBlacklisted(cin);
    return ResponseEntity.ok(Map.of("blacklisted", hit));
  }
}
