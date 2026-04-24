package org.example.output;

import org.example.MissionRelated.Mission;
import org.example.MissionRelated.Sorcerer;
import org.example.MissionRelated.Technique;

public class PrimaryOutput implements Printer {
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

        for (Sorcerer s : mission.getSorcerers()) {
            sb.append("  - ").append(s).append("\n");
        }

        sb.append("\nTechniques:\n");
        for (Technique t : mission.getTechniques()) {
            sb.append("  - ").append(t).append("\n");
        }

        System.out.print(sb);
    }
}