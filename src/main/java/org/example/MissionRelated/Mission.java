package org.example.MissionRelated;

import java.util.List;

public class Mission{
    String missionId;
    String date;
    String location;
    String comment = "";
    String outcome;
    int damageCost;
    Curse curse;

    private EconomicAssessmentBlock economicAssessment;
    private EnemyActivityBlock enemyActivity;
    private CivBlock civilianImpact;
    private List<OperationTimelineBlock> operationTimeline;
    private WeatherBlock environmentConditions;
    private OtherBlock other;

    List<Sorcerer> sorcerers;
    List<Technique> techniques;

    // Getters and Setters for basic fields
    public String getMissionId() {
        return missionId;
    }

    public void setMissionId(String missionId) {
        this.missionId = missionId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getOutcome() {
        return outcome;
    }

    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }

    public int getDamageCost() {
        return damageCost;
    }

    public void setDamageCost(int damageCost) {
        this.damageCost = damageCost;
    }

    public Curse getCurse() {
        return curse;
    }

    public void setCurse(Curse curse) {
        this.curse = curse;
    }

    // Getters and Setters for Block fields
    public EconomicAssessmentBlock getEconomicAssessment() {
        return economicAssessment;
    }

    public void setEconomicAssessment(EconomicAssessmentBlock economicAssessment) {
        this.economicAssessment = economicAssessment;
    }

    public EnemyActivityBlock getEnemyActivity() {
        return enemyActivity;
    }

    public void setEnemyActivity(EnemyActivityBlock enemyActivity) {
        this.enemyActivity = enemyActivity;
    }

    public CivBlock getCivilianImpact() {
        return civilianImpact;
    }

    public void setCivilianImpact(CivBlock civilianImpact) {
        this.civilianImpact = civilianImpact;
    }

    public List<OperationTimelineBlock> getOperationTimeline() {
        return operationTimeline;
    }

    public void setOperationTimeline(List<OperationTimelineBlock> operationTimeline) {
        this.operationTimeline = operationTimeline;
    }

    public WeatherBlock getEnvironmentConditions() {
        return environmentConditions;
    }

    public void setEnvironmentConditions(WeatherBlock environmentConditions) {
        this.environmentConditions = environmentConditions;
    }

    public OtherBlock getOther() {
        return other;
    }

    public void setOther(OtherBlock other) {
        this.other = other;
    }

    // Getters and Setters for Sorcerers and Techniques
    public List<Sorcerer> getSorcerers() {
        return sorcerers;
    }

    public void setSorcerers(List<Sorcerer> sorcerers) {
        this.sorcerers = sorcerers;
    }

    public List<Technique> getTechniques() {
        return techniques;
    }

    public void setTechniques(List<Technique> techniques) {
        this.techniques = techniques;
    }

    @Override
    public String toString() {
        String result =
                "\n=== Mission Report ===\n" +
                        "ID: " + missionId + "\n" +
                        "Date: " + date + "\n" +
                        "Location: " + location + "\n" +
                        "Outcome: " + outcome + "\n" +
                        "Damage Cost: " + damageCost + "\n\n" +
                        "Curse:\n  " + curse + "\n\n" +
                        "Sorcerers:\n";

        for (Sorcerer s : sorcerers) { result += "  - " + s + "\n"; }

        result += "\nTechniques:\n";
        for (Technique t : techniques) { result += "  - " + t + "\n"; }

        result += comment.isEmpty() ? "" : "\nComment:\n  " + comment + "\n";

        result += getEconomicAssessment();
        result += getEnemyActivity();

        return result;
    }
}