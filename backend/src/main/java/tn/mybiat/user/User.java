package tn.mybiat.user;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "app_user")
public class User {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String email;
  private String password_hash;
  private String full_name;
  private String role;
  private Long agency_id;
  private Instant created_at = Instant.now();
  // getters/setters omitted for brevity


  public Long getId() {
    return id;
  }

  public String getEmail() {
    return email;
  }

  public String getPassword_hash() {
    return password_hash;
  }

  public String getFull_name() {
    return full_name;
  }

  public String getRole() {
    return role;
  }

  public Long getAgency_id() {
    return agency_id;
  }

  public Instant getCreated_at() {
    return created_at;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public void setPassword_hash(String password_hash) {
    this.password_hash = password_hash;
  }

  public void setFull_name(String full_name) {
    this.full_name = full_name;
  }

  public void setRole(String role) {
    this.role = role;
  }

  public void setAgency_id(Long agency_id) {
    this.agency_id = agency_id;
  }

  public void setCreated_at(Instant created_at) {
    this.created_at = created_at;
  }
}
