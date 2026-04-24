package org.example.MissionRelated;

import java.sql.Timestamp;

public class OperationTimelineExtras extends Extras {
    private Timestamp timestamp;
    private String type;
    private String description;

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nOperationTimelineBlock:\n");
        sb.append("  - Timestamp: ").append(timestamp).append("\n");
        sb.append("  - Type: ").append(type).append("\n");
        sb.append("  - Description: ").append(description);
        return sb.toString();
    }
}
