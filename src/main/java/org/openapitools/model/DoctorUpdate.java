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
 * DoctorUpdate
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-20T06:01:26.152681400+02:00[Europe/Kiev]", comments = "Generator version: 7.17.0")
public class DoctorUpdate {

  private @Nullable String fullName;

  private @Nullable String specialty;

  private @Nullable Integer experienceYears;

  public DoctorUpdate fullName(@Nullable String fullName) {
    this.fullName = fullName;
    return this;
  }

  /**
   * Get fullName
   * @return fullName
   */
  
  @Schema(name = "fullName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("fullName")
  public @Nullable String getFullName() {
    return fullName;
  }

  public void setFullName(@Nullable String fullName) {
    this.fullName = fullName;
  }

  public DoctorUpdate specialty(@Nullable String specialty) {
    this.specialty = specialty;
    return this;
  }

  /**
   * Get specialty
   * @return specialty
   */
  
  @Schema(name = "specialty", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("specialty")
  public @Nullable String getSpecialty() {
    return specialty;
  }

  public void setSpecialty(@Nullable String specialty) {
    this.specialty = specialty;
  }

  public DoctorUpdate experienceYears(@Nullable Integer experienceYears) {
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
    DoctorUpdate doctorUpdate = (DoctorUpdate) o;
    return Objects.equals(this.fullName, doctorUpdate.fullName) &&
        Objects.equals(this.specialty, doctorUpdate.specialty) &&
        Objects.equals(this.experienceYears, doctorUpdate.experienceYears);
  }

  @Override
  public int hashCode() {
    return Objects.hash(fullName, specialty, experienceYears);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DoctorUpdate {\n");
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

