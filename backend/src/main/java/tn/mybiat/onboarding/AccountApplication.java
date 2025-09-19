package tn.mybiat.onboarding;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Instant;

@Entity
@Table(name = "account_application")
public class AccountApplication {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String status;
  private Long agency_id;
  private Long created_by;

  // core PDF-derived fields
  private String civility;
  private String last_name;
  private String first_name;
  private String maiden_name;
  private String email;
  private String confirm_email;
  private Boolean existing_client;

  private String id_type;
  private String id_number;
  private LocalDate id_issued_date;
  private LocalDate id_expiry_date;
  private LocalDate birth_date;
  private String birth_place;
  private String nationality;

  private String address_line;
  private String city;
  private String postal_code;
  private String phone;

  private String employment_status;
  private String employer;
  private BigDecimal monthly_income;

  private Boolean pep;
  private Boolean fatca;
  private Double risk_score;

  private Instant created_at = Instant.now();
  private Instant updated_at = Instant.now();
  // getters/setters


  public Long getId() {
    return id;
  }

  public String getStatus() {
    return status;
  }

  public Long getAgency_id() {
    return agency_id;
  }

  public Long getCreated_by() {
    return created_by;
  }

  public String getCivility() {
    return civility;
  }

  public String getLast_name() {
    return last_name;
  }

  public String getFirst_name() {
    return first_name;
  }

  public String getMaiden_name() {
    return maiden_name;
  }

  public String getEmail() {
    return email;
  }

  public String getConfirm_email() {
    return confirm_email;
  }

  public Boolean getExisting_client() {
    return existing_client;
  }

  public String getId_type() {
    return id_type;
  }

  public String getId_number() {
    return id_number;
  }

  public LocalDate getId_issued_date() {
    return id_issued_date;
  }

  public LocalDate getId_expiry_date() {
    return id_expiry_date;
  }

  public LocalDate getBirth_date() {
    return birth_date;
  }

  public String getBirth_place() {
    return birth_place;
  }

  public String getNationality() {
    return nationality;
  }

  public String getAddress_line() {
    return address_line;
  }

  public String getCity() {
    return city;
  }

  public String getPostal_code() {
    return postal_code;
  }

  public String getPhone() {
    return phone;
  }

  public String getEmployment_status() {
    return employment_status;
  }

  public String getEmployer() {
    return employer;
  }

  public BigDecimal getMonthly_income() {
    return monthly_income;
  }

  public Boolean getPep() {
    return pep;
  }

  public Boolean getFatca() {
    return fatca;
  }

  public Double getRisk_score() {
    return risk_score;
  }

  public Instant getCreated_at() {
    return created_at;
  }

  public Instant getUpdated_at() {
    return updated_at;
  }


  public void setStatus(String status) {
    this.status = status;
  }

  public void setAgency_id(Long agency_id) {
    this.agency_id = agency_id;
  }

  public void setCreated_by(Long created_by) {
    this.created_by = created_by;
  }

  public void setCivility(String civility) {
    this.civility = civility;
  }

  public void setLast_name(String last_name) {
    this.last_name = last_name;
  }

  public void setFirst_name(String first_name) {
    this.first_name = first_name;
  }

  public void setMaiden_name(String maiden_name) {
    this.maiden_name = maiden_name;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public void setConfirm_email(String confirm_email) {
    this.confirm_email = confirm_email;
  }

  public void setExisting_client(Boolean existing_client) {
    this.existing_client = existing_client;
  }

  public void setId_type(String id_type) {
    this.id_type = id_type;
  }

  public void setId_number(String id_number) {
    this.id_number = id_number;
  }

  public void setId_issued_date(LocalDate id_issued_date) {
    this.id_issued_date = id_issued_date;
  }

  public void setId_expiry_date(LocalDate id_expiry_date) {
    this.id_expiry_date = id_expiry_date;
  }

  public void setBirth_date(LocalDate birth_date) {
    this.birth_date = birth_date;
  }

  public void setBirth_place(String birth_place) {
    this.birth_place = birth_place;
  }

  public void setNationality(String nationality) {
    this.nationality = nationality;
  }

  public void setAddress_line(String address_line) {
    this.address_line = address_line;
  }

  public void setCity(String city) {
    this.city = city;
  }

  public void setPostal_code(String postal_code) {
    this.postal_code = postal_code;
  }

  public void setPhone(String phone) {
    this.phone = phone;
  }

  public void setEmployment_status(String employment_status) {
    this.employment_status = employment_status;
  }

  public void setEmployer(String employer) {
    this.employer = employer;
  }

  public void setMonthly_income(BigDecimal monthly_income) {
    this.monthly_income = monthly_income;
  }

  public void setPep(Boolean pep) {
    this.pep = pep;
  }

  public void setFatca(Boolean fatca) {
    this.fatca = fatca;
  }

  public void setRisk_score(Double risk_score) {
    this.risk_score = risk_score;
  }

  public void setCreated_at(Instant created_at) {
    this.created_at = created_at;
  }

  public void setUpdated_at(Instant updated_at) {
    this.updated_at = updated_at;
  }
}
