package tn.mybiat.blacklist;

import jakarta.persistence.*;

@Entity
@Table(name = "blacklist_entry")
public class BlacklistEntry {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "id_number", nullable = false)   // <-- DB: id_number
  private String idNumber;

  @Column(name = "full_name", nullable = false)   // <-- DB: full_name
  private String fullName;

  @Column(name = "reason")
  private String reason;
  // getters/setters


  public Long getId() {
    return id;
  }

  public String getIdNumber() {
    return idNumber;
  }

  public String getFullName() {
    return fullName;
  }

  public String getReason() {
    return reason;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public void setIdNumber(String idNumber) {
    this.idNumber = idNumber;
  }

  public void setFullName(String fullName) {
    this.fullName = fullName;
  }

  public void setReason(String reason) {
    this.reason = reason;
  }
}
