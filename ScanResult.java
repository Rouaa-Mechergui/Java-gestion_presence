package Models;

import java.time.LocalDateTime;

public class ScanResult {
    private final boolean success;
    private final String message;
    private final Etudiant etudiant;
    private final ScanType type;
    private final LocalDateTime time;

    public ScanResult(boolean success, String message, Etudiant etudiant, ScanType type, LocalDateTime time) {
        this.success = success;
        this.message = message;
        this.etudiant = etudiant;
        this.type = type;
        this.time = time;
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public Etudiant getEtudiant() { return etudiant; }
    public ScanType getType() { return type; }
    public LocalDateTime getTime() { return time; }
}

