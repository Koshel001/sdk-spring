package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import javax.validation.Valid;
import javax.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import javax.annotation.Generated;

/**
 * AppointmentUpdate
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-20T06:01:26.152681400+02:00[Europe/Kiev]", comments = "Generator version: 7.17.0")
public class AppointmentUpdate {

  private @Nullable Integer doctorId;

  private @Nullable String patientName;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private @Nullable LocalDate date;

  private @Nullable String time;

  private @Nullable String notes;

  public AppointmentUpdate doctorId(@Nullable Integer doctorId) {
    this.doctorId = doctorId;
    return this;
  }

  /**
   * Get doctorId
   * @return doctorId
   */
  
  @Schema(name = "doctorId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("doctorId")
  public @Nullable Integer getDoctorId() {
    return doctorId;
  }

  public void setDoctorId(@Nullable Integer doctorId) {
    this.doctorId = doctorId;
  }

  public AppointmentUpdate patientName(@Nullable String patientName) {
    this.patientName = patientName;
    return this;
  }

  /**
   * Get patientName
   * @return patientName
   */
  
  @Schema(name = "patientName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("patientName")
  public @Nullable String getPatientName() {
    return patientName;
  }

  public void setPatientName(@Nullable String patientName) {
    this.patientName = patientName;
  }

  public AppointmentUpdate date(@Nullable LocalDate date) {
    this.date = date;
    return this;
  }

  /**
   * Get date
   * @return date
   */
  @Valid 
  @Schema(name = "date", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("date")
  public @Nullable LocalDate getDate() {
    return date;
  }

  public void setDate(@Nullable LocalDate date) {
    this.date = date;
  }

  public AppointmentUpdate time(@Nullable String time) {
    this.time = time;
    return this;
  }

  /**
   * Get time
   * @return time
   */
  
  @Schema(name = "time", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("time")
  public @Nullable String getTime() {
    return time;
  }

  public void setTime(@Nullable String time) {
    this.time = time;
  }

  public AppointmentUpdate notes(@Nullable String notes) {
    this.notes = notes;
    return this;
  }

  /**
   * Get notes
   * @return notes
   */
  
  @Schema(name = "notes", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("notes")
  public @Nullable String getNotes() {
    return notes;
  }

  public void setNotes(@Nullable String notes) {
    this.notes = notes;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AppointmentUpdate appointmentUpdate = (AppointmentUpdate) o;
    return Objects.equals(this.doctorId, appointmentUpdate.doctorId) &&
        Objects.equals(this.patientName, appointmentUpdate.patientName) &&
        Objects.equals(this.date, appointmentUpdate.date) &&
        Objects.equals(this.time, appointmentUpdate.time) &&
        Objects.equals(this.notes, appointmentUpdate.notes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(doctorId, patientName, date, time, notes);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AppointmentUpdate {\n");
    sb.append("    doctorId: ").append(toIndentedString(doctorId)).append("\n");
    sb.append("    patientName: ").append(toIndentedString(patientName)).append("\n");
    sb.append("    date: ").append(toIndentedString(date)).append("\n");
    sb.append("    time: ").append(toIndentedString(time)).append("\n");
    sb.append("    notes: ").append(toIndentedString(notes)).append("\n");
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

