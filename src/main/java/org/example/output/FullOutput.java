package org.example.output;

import org.example.MissionRelated.Mission;
import org.example.MissionRelated.OperationTimelineExtras;
import org.example.MissionRelated.Sorcerer;
import org.example.MissionRelated.Technique;

public class FullOutput implements Printer {
    public void print(Mission mission) {
        StringBuilder sb = new StringBuilder();

        sb.append("\n=== Mission Report ===\n");
        sb.append("ID: ").append(mission.getMissionId()).append("\n");
        sb.append("Date: ").append(mission.getDate()).append("\n");
        sb.append("Location: ").append(mission.getLocation()).append("\n");
        sb.append("Outcome: ").append(mission.getOutcome()).append("\n");
        sb.append("Damage Cost: ").append(mission.getDamageCost()).append("\n\n");
        sb.append("Curse:\n  ").append(mission.getCurse()).append("\n\n");
        sb.append("Sorcerers:\n");

        if (mission.getSorcerers() != null) {
            for (Sorcerer s : mission.getSorcerers()) {
                sb.append("  - ").append(s).append("\n");
            }
        }

        sb.append("\nTechniques:\n");
        if (mission.getTechniques() != null) {
            for (Technique t : mission.getTechniques()) {
                sb.append("  - ").append(t).append("\n");
            }
        }

        if (mission.getComment() != null && !mission.getComment().isEmpty()) {
            sb.append("\nComment:\n  ").append(mission.getComment()).append("\n");
        }

        if (mission.getEconomicAssessment() != null) {
            sb.append(mission.getEconomicAssessment());
        }

        if (mission.getEnemyActivity() != null) {
            sb.append(mission.getEnemyActivity());
        }

        if (mission.getCivilianImpact() != null) {
            sb.append(mission.getCivilianImpact());
        }

        if (mission.getOperationTimeline() != null) {
            for (OperationTimelineExtras otb : mission.getOperationTimeline()) {
                sb.append(otb);
            }
        }

        if (mission.getEnvironmentConditions() != null) {
            sb.append(mission.getEnvironmentConditions());
        }

        if (mission.getOther() != null) {
            sb.append(mission.getOther());
        }

        System.out.print(sb);
    }
}