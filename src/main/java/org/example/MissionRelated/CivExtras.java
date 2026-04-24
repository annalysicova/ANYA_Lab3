package org.example.MissionRelated;

public class CivExtras extends Extras {
    private Integer injured;
    private Integer missing;
    private Integer evacuate;
    private EXPenum publicExposureRisk;

    public enum EXPenum {HIGH, LOW}

    public Integer getInjured() {
        return injured;
    }

    public void setInjured(Integer injured) {
        this.injured = injured;
    }

    public Integer getMissing() {
        return missing;
    }

    public void setMissing(Integer missing) {
        this.missing = missing;
    }

    public Integer getEvacuate() {
        return evacuate;
    }

    public void setEvacuate(Integer evacuate) {
        this.evacuate = evacuate;
    }

    public EXPenum getPublicExposureRisk() {
        return publicExposureRisk;
    }

    public void setPublicExposureRisk(EXPenum publicExposureRisk) {
        this.publicExposureRisk = publicExposureRisk;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nCivBlock:\n");

        if (injured != null) {
            sb.append("  - Injured: ").append(injured).append("\n");
        }

        if (missing != null) {
            sb.append("  - Missing: ").append(missing).append("\n");
        }

        if (evacuate != null) {
            sb.append("  - Evacuated: ").append(evacuate).append("\n");
        }

        if (publicExposureRisk != null) {
            sb.append("  - Public Exposure Risk: ").append(publicExposureRisk);
        }

        return sb.toString();
    }
}
