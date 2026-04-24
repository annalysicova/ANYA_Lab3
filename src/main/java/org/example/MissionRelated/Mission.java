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

    private EconomicAssessmentExtras economicAssessment;
    private EnemyActivityExtras enemyActivity;
    private CivExtras civilianImpact;
    private List<OperationTimelineExtras> operationTimeline;
    private WeatherExtras environmentConditions;
    private OtherExtras other;

    List<Sorcerer> sorcerers;
    List<Technique> techniques;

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

    public EconomicAssessmentExtras getEconomicAssessment() {
        return economicAssessment;
    }

    public void setEconomicAssessment(EconomicAssessmentExtras economicAssessment) {
        this.economicAssessment = economicAssessment;
    }

    public EnemyActivityExtras getEnemyActivity() {
        return enemyActivity;
    }

    public void setEnemyActivity(EnemyActivityExtras enemyActivity) {
        this.enemyActivity = enemyActivity;
    }

    public CivExtras getCivilianImpact() {
        return civilianImpact;
    }

    public void setCivilianImpact(CivExtras civilianImpact) {
        this.civilianImpact = civilianImpact;
    }

    public List<OperationTimelineExtras> getOperationTimeline() {
        return operationTimeline;
    }

    public void setOperationTimeline(List<OperationTimelineExtras> operationTimeline) {
        this.operationTimeline = operationTimeline;
    }

    public WeatherExtras getEnvironmentConditions() {
        return environmentConditions;
    }

    public void setEnvironmentConditions(WeatherExtras environmentConditions) {
        this.environmentConditions = environmentConditions;
    }

    public OtherExtras getOther() {
        return other;
    }

    public void setOther(OtherExtras other) {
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
}