package org.example.MissionRelated;

import java.util.List;

public class Mission{
    String missionId;
    String date;
    String location;
    String comment = "";

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    String outcome;
    int damageCost;
    Curse curse;

    private EconomicAssessmentBlock economicAssessment;
    private EnemyActivityBlock enemyActivity;

    public String getComment() {
        return comment;
    }

    public EnemyActivityBlock getEnemyActivity() {
        return enemyActivity;
    }

    public void setEnemyActivity(EnemyActivityBlock enemyActivity) {
        this.enemyActivity = enemyActivity;
    }

    List<Sorcerer> sorcerers;
    List<Technique> techniques;

    public EconomicAssessmentBlock getEconomicAssessment() {
        return economicAssessment;
    }

    public void setEconomicAssessment(EconomicAssessmentBlock economicAssessment) {
        this.economicAssessment = economicAssessment;
    }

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

    public Curse getCurse() {
        return curse;
    }

    public void setCurse(Curse curse) {
        this.curse = curse;
    }

    public int getDamageCost() {
        return damageCost;
    }

    public void setDamageCost(int damageCost) {
        this.damageCost = damageCost;
    }

    public String getOutcome() {
        return outcome;
    }

    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getMissionId() {
        return missionId;
    }

    public void setMissionId(String missionId) {
        this.missionId = missionId;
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
