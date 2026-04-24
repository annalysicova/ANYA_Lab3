package org.example.MissionRelated;

import java.util.List;

public class EnemyActivityExtras extends Extras {
    private String behaviorType;
    private String targetPriority;
    private List<String> attackPatterns;
    private List<String> countermeasuresUsed;
    private MOBenum mobility;
    private ESCenum escalationRisk;

    public enum MOBenum {LOW, HIGH}
    public enum ESCenum {LOW, HIGH, MEDIUM}

    public String getBehaviorType() {
        return behaviorType;
    }

    public void setBehaviorType(String behaviorType) {
        this.behaviorType = behaviorType;
    }

    public String getTargetPriority() {
        return targetPriority;
    }

    public void setTargetPriority(String targetPriority) {
        this.targetPriority = targetPriority;
    }

    public List<String> getAttackPatterns() {
        return attackPatterns;
    }

    public void setAttackPatterns(List<String> attackPatterns) {
        this.attackPatterns = attackPatterns;
    }

    public List<String> getCountermeasuresUsed() {
        return countermeasuresUsed;
    }

    public void setCountermeasuresUsed(List<String> countermeasuresUsed) {
        this.countermeasuresUsed = countermeasuresUsed;
    }

    public MOBenum getMobility() {
        return mobility;
    }

    public void setMobility(MOBenum mobility) {
        this.mobility = mobility;
    }

    public ESCenum getEscalationRisk() {
        return escalationRisk;
    }

    public void setEscalationRisk(ESCenum escalationRisk) {
        this.escalationRisk = escalationRisk;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nEnemyActivityBlock:\n");

        if (behaviorType != null) {
            sb.append("  - Behavior Type: ").append(behaviorType).append("\n");
        }

        if (targetPriority != null) {
            sb.append("  - Target Priority: ").append(targetPriority).append("\n");
        }

        if (attackPatterns != null && !attackPatterns.isEmpty()) {
            sb.append("  - Attack Patterns: ").append(attackPatterns).append("\n");
        }

        if (countermeasuresUsed != null && !countermeasuresUsed.isEmpty()) {
            sb.append("  - Countermeasures Used: ").append(countermeasuresUsed).append("\n");
        }

        if (mobility != null) {
            sb.append("  - Mobility: ").append(mobility).append("\n");
        }

        if (escalationRisk != null) {
            sb.append("  - Escalation Risk: ").append(escalationRisk);
        }

        return sb.toString();
    }
}
