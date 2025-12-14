package com.whatevervalue.parsingcsv.mvvm;

public class DiagnosticCode {
    private String code;
    private String description;
    private String severity;

    public DiagnosticCode(String code, String description, String severity) {
        this.code = code;
        this.description = description;
        this.severity = severity;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public String getSeverity() {
        return severity;
    }

    @Override
    public String toString() {
        return code + " - " + severity + ": " + description;
    }
}
