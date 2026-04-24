package org.example.MissionRelated;

public class OtherExtras extends Extras {
    private String operationTags;
    private String supportUnits;
    private String recommendations;
    private String notes;
    private String artifactsRecovered;
    private String evacuationZones;
    private String statusEffects;

    public String getOperationTags() {
        return operationTags;
    }

    public void setOperationTags(String operationTags) {
        this.operationTags = operationTags;
    }

    public String getSupportUnits() {
        return supportUnits;
    }

    public void setSupportUnits(String supportUnits) {
        this.supportUnits = supportUnits;
    }

    public String getRecommendations() {
        return recommendations;
    }

    public void setRecommendations(String recommendations) {
        this.recommendations = recommendations;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getArtifactsRecovered() {
        return artifactsRecovered;
    }

    public void setArtifactsRecovered(String artifactsRecovered) {
        this.artifactsRecovered = artifactsRecovered;
    }

    public String getEvacuationZones() {
        return evacuationZones;
    }

    public void setEvacuationZones(String evacuationZones) {
        this.evacuationZones = evacuationZones;
    }

    public String getStatusEffects() {
        return statusEffects;
    }

    public void setStatusEffects(String statusEffects) {
        this.statusEffects = statusEffects;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nOtherBlock:\n");

        if (operationTags != null) {
            sb.append("  - Operation Tags: ").append(operationTags).append("\n");
        }

        if (supportUnits != null) {
            sb.append("  - Support Units: ").append(supportUnits).append("\n");
        }

        if (recommendations != null) {
            sb.append("  - Recommendations: ").append(recommendations).append("\n");
        }

        if (notes != null) {
            sb.append("  - Notes: ").append(notes).append("\n");
        }

        if (artifactsRecovered != null) {
            sb.append("  - Artifacts Recovered: ").append(artifactsRecovered).append("\n");
        }

        if (evacuationZones != null) {
            sb.append("  - Evacuation Zones: ").append(evacuationZones).append("\n");
        }

        if (statusEffects != null) {
            sb.append("  - Status Effects: ").append(statusEffects);
        }

        return sb.toString();
    }
}
