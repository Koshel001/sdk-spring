package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * Doctor
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-20T06:01:26.152681400+02:00[Europe/Kiev]", comments = "Generator version: 7.17.0")
public class Doctor {

  private Integer id;

  private String fullName;

  private String specialty;

  private @Nullable Integer experienceYears;

  public Doctor() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public Doctor(Integer id, String fullName, String specialty) {
    this.id = id;
    this.fullName = fullName;
    this.specialty = specialty;
  }

  public Doctor id(Integer id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  @NotNull 
  @Schema(name = "id", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("id")
  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public Doctor fullName(String fullName) {
    this.fullName = fullName;
    return this;
  }

  /**
   * Get fullName
   * @return fullName
   */
  @NotNull 
  @Schema(name = "fullName", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("fullName")
  public String getFullName() {
    return fullName;
  }

  public void setFullName(String fullName) {
    this.fullName = fullName;
  }

  public Doctor specialty(String specialty) {
    this.specialty = specialty;
    return this;
  }

  /**
   * Get specialty
   * @return specialty
   */
  @NotNull 
  @Schema(name = "specialty", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("specialty")
  public String getSpecialty() {
    return specialty;
  }

  public void setSpecialty(String specialty) {
    this.specialty = specialty;
  }

  public Doctor experienceYears(@Nullable Integer experienceYears) {
    this.experienceYears = experienceYears;
    return this;
  }

  /**
   * Get experienceYears
   * @return experienceYears
   */
  
  @Schema(name = "experienceYears", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("experienceYears")
  public @Nullable Integer getExperienceYears() {
    return experienceYears;
  }

  public void setExperienceYears(@Nullable Integer experienceYears) {
    this.experienceYears = experienceYears;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Doctor doctor = (Doctor) o;
    return Objects.equals(this.id, doctor.id) &&
        Objects.equals(this.fullName, doctor.fullName) &&
        Objects.equals(this.specialty, doctor.specialty) &&
        Objects.equals(this.experienceYears, doctor.experienceYears);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, fullName, specialty, experienceYears);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Doctor {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    fullName: ").append(toIndentedString(fullName)).append("\n");
    sb.append("    specialty: ").append(toIndentedString(specialty)).append("\n");
    sb.append("    experienceYears: ").append(toIndentedString(experienceYears)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

