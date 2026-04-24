package org.example.parsers;

import org.example.MissionRelated.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;

public class NoFormatParser extends BaseHandler {

    static NoFormatParser instance;

    static NoFormatParser getInstance() {
        if (instance == null) {
            instance = new NoFormatParser();
        }
        return instance;
    }

    @Override
    public Mission parse(File file) throws IOException {
        try {
            return this.ActualParse(file);
        } catch (Exception e) {
            return super.parse(file);
        }
    }

    private Mission ActualParse(File filePath) throws IOException {
        Mission mission = new Mission();
        mission.setSorcerers(new ArrayList<>());
        mission.setTechniques(new ArrayList<>());
        mission.setOperationTimeline(new ArrayList<>());

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                String[] parts = line.split("\\|");
                if (parts.length == 0) continue;

                String type = parts[0].trim().toUpperCase();

                switch (type) {
                    case "MISSION_CREATED":
                        if (parts.length > 1) mission.setMissionId(parts[1]);
                        if (parts.length > 2) mission.setDate(parts[2]);
                        if (parts.length > 3) mission.setLocation(parts[3]);
                        break;

                    case "CURSE_DETECTED":
                        if (mission.getCurse() == null) mission.setCurse(new Curse());
                        if (parts.length > 1) mission.getCurse().setName(parts[1]);
                        if (parts.length > 2) mission.getCurse().setThreatLevel(parts[2]);
                        break;

                    case "SORCERER_ASSIGNED":
                        Sorcerer s = new Sorcerer();
                        if (parts.length > 1) s.setName(parts[1]);
                        if (parts.length > 2) s.setRank(parts[2]);
                        mission.getSorcerers().add(s);
                        break;

                    case "TECHNIQUE_USED":
                        Technique t = new Technique();
                        if (parts.length > 1) t.setName(parts[1]);
                        if (parts.length > 2) t.setType(parts[2]);
                        if (parts.length > 3) t.setOwner(parts[3]);
                        if (parts.length > 4) t.setDamage(safeInt(parts[4]));
                        mission.getTechniques().add(t);
                        break;

                    case "TIMELINE_EVENT":
                        OperationTimelineExtras ot = new OperationTimelineExtras();
                        if (parts.length > 1) ot.setTimestamp(safeTimestamp(parts[1]));
                        if (parts.length > 2) ot.setType(parts[2]);
                        if (parts.length > 3) ot.setDescription(parts[3]);
                        mission.getOperationTimeline().add(ot);
                        break;

                    case "ENEMY_ACTION":
                        if (mission.getEnemyActivity() == null) mission.setEnemyActivity(new EnemyActivityExtras());
                        if (mission.getEnemyActivity().getAttackPatterns() == null)
                            mission.getEnemyActivity().setAttackPatterns(new ArrayList<>());
                        if (parts.length > 1) mission.getEnemyActivity().setBehaviorType(parts[1]);
                        if (parts.length > 2) mission.getEnemyActivity().getAttackPatterns().add(parts[2]);
                        break;

                    case "CIVILIAN_IMPACT":
                        if (mission.getCivilianImpact() == null) mission.setCivilianImpact(new CivExtras());
                        for (int i = 1; i < parts.length; i++) {
                            parseCivKeyValue(parts[i], mission.getCivilianImpact());
                        }
                        break;

                    case "MISSION_RESULT":
                        if (parts.length > 1) mission.setOutcome(parts[1]);
                        for (int i = 2; i < parts.length; i++) {
                            String[] kv = parts[i].split("=");
                            if (kv.length == 2) {
                                switch (kv[0].trim().toUpperCase()) {
                                    case "DAMAGECOST":
                                        mission.setDamageCost(safeInt(kv[1]));
                                        break;
                                }
                            }
                        }
                        break;

                    default:
                        break;
                }
            }
        }
        if (mission.getMissionId() == null) throw new RuntimeException("wrong file type");
        return mission;
    }

    private void parseCivKeyValue(String kv, CivExtras c) {
        String[] pair = kv.split("=");
        if (pair.length != 2) return;
        String key = pair[0].trim().toUpperCase();
        String val = pair[1].trim();

        switch (key) {
            case "EVACUATED":
            case "EVACUATE":
                c.setEvacuate(safeInt(val));
                break;
            case "INJURED":
                c.setInjured(safeInt(val));
                break;
            case "MISSING":
                c.setMissing(safeInt(val));
                break;
            case "PUBLICEXPOSURERISK":
                c.setPublicExposureRisk(parseExpEnum(val));
                break;
        }
    }

    private int safeInt(String v) {
        try { return Integer.parseInt(v); } catch (NumberFormatException e) { return 0; }
    }

    private Timestamp safeTimestamp(String v) {
        try {
            return Timestamp.valueOf(v.replace('T', ' '));
        } catch (Exception e) { return null; }
    }

    private CivExtras.EXPenum parseExpEnum(String v) {
        try { return CivExtras.EXPenum.valueOf(v.trim().toUpperCase()); } catch (Exception e) { return null; }
    }
}