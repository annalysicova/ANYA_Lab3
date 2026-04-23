package org.example.MissionRelated;

public class EconomicAssessmentBlock extends Block{
    private Integer commercialDamage;
    private Integer transportDamage;
    private Integer recoveryEstimateDays;
    private Boolean insuranceCovered;

    public int getCommercialDamage() {
        return commercialDamage;
    }

    public void setCommercialDamage(int commercialDamage) {
        this.commercialDamage = commercialDamage;
    }

    public int getTransportDamage() {
        return transportDamage;
    }

    public void setTransportDamage(int transportDamage) {
        this.transportDamage = transportDamage;
    }

    public int getRecoveryEstimateDays() {
        return recoveryEstimateDays;
    }

    public void setRecoveryEstimateDays(int recoveryEstimateDays) {
        this.recoveryEstimateDays = recoveryEstimateDays;
    }

    public boolean isInsuranceCovered() {
        return insuranceCovered;
    }

    public void setInsuranceCovered(boolean insuranceCovered) {
        this.insuranceCovered = insuranceCovered;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nEconomicAssessmentBlock:\n");

        if (commercialDamage != null) {
            sb.append("  - Commercial Damage: ").append(commercialDamage).append("\n");
        }

        if (transportDamage != null) {
            sb.append("  - Transport Damage: ").append(transportDamage).append("\n");
        }

        if (recoveryEstimateDays != null) {
            sb.append("  - Recovery Estimate Days: ").append(recoveryEstimateDays).append("\n");
        }

        if (insuranceCovered != null) {
            sb.append("  - Insurance Covered: ").append(insuranceCovered ? "YES" : "NO");
        }

        return sb.toString();
    }
}
