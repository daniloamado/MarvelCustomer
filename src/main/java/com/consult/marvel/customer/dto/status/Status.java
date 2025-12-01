package com.consult.marvel.customer.dto.status;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder( {"serverStatusCode", "severity", "statusCode", "statusDesc" } )
public class Status {
    public enum Severity {
        ERROR(0),
        WARNING(1),
        INFO(2);

        private final int severityLevel;

        Severity(int severityLevel) {
            this.severityLevel = severityLevel;
        }

        public int getSeverityLevel() {
            return severityLevel;
        }

    }

    @JsonProperty("serverStatusCode")
    private String serverStatusCode;

    @JsonProperty("severity")
    private Severity severity = Severity.INFO;

    @JsonProperty("statusDesc")
    private String statusDesc;

    @JsonProperty("statusCode")
    public int getStatusCode() {
        return severity.getSeverityLevel();
    }

}
