package org.example.parsers;

import org.example.MissionRelated.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class NEWTXTParser extends BaseHandler{

    static NEWTXTParser instance;

    static NEWTXTParser getInstance() {
        if (instance == null)
        {
            instance = new NEWTXTParser();
        }
        return instance;
    }

    @Override
    public Mission parse (File file) throws IOException {
        try {
            return this.ActualParse(file);
        }
        catch (Exception e)
        {
            return super.parse(file);
        }
    }

    private Mission ActualParse(File filePath) throws IOException {
        Mission mission = new Mission();
        mission.setSorcerers(new ArrayList<>());
        mission.setTechniques(new ArrayList<>());
        mission.setOperationTimeline(new ArrayList<>());

        Sorcerer currentSorcerer = null;
        Technique currentTechnique = null;
        OperationTimelineExtras currentTimeline = null;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            String section = null;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                if (line.startsWith("[") && line.endsWith("]")) {
                    section = line.substring(1, line.length() - 1).trim().toUpperCase();

                    if (section.equals("SORCERER")) {
                        currentSorcerer = new Sorcerer();
                        mission.getSorcerers().add(currentSorcerer);
                    } else if (section.equals("TECHNIQUE")) {
                        currentTechnique = new Technique();
                        mission.getTechniques().add(currentTechnique);
                    } else if (section.equals("TIMELINE") || section.equals("OPERATION_TIMELINE")) {
                        currentTimeline = new OperationTimelineExtras();
                        mission.getOperationTimeline().add(currentTimeline);
                    }
                    continue;
                }

                // Parse key=value pairs
                int eqIdx = line.indexOf('=');
                if (eqIdx == -1) continue;

                String key = line.substring(0, eqIdx).trim().toUpperCase();
                String val = line.substring(eqIdx + 1).trim();

                switch (section) {
                    case "MISSION":
                        parseMission(key, val, mission);
                        break;
                    case "CURSE":
                        parseCurse(key, val, mission);
                        break;
                    case "SORCERER":
                        if (currentSorcerer != null) parseSorcerer(key, val, currentSorcerer);
                        break;
                    case "TECHNIQUE":
                        if (currentTechnique != null) parseTechnique(key, val, currentTechnique);
                        break;
                    case "ENVIRONMENT":
                    case "WEATHER":
                        if (mission.getEnvironmentConditions() == null) mission.setEnvironmentConditions(new WeatherExtras());
                        parseWeather(key, val, mission.getEnvironmentConditions());
                        break;
                    case "CIV":
                    case "CIVILIAN_IMPACT":
                        if (mission.getCivilianImpact() == null) mission.setCivilianImpact(new CivExtras());
                        parseCiv(key, val, mission.getCivilianImpact());
                        break;
                    case "ECONOMIC":
                    case "ECONOMIC_ASSESSMENT":
                        if (mission.getEconomicAssessment() == null) mission.setEconomicAssessment(new EconomicAssessmentExtras());
                        parseEconomic(key, val, mission.getEconomicAssessment());
                        break;
                    case "ENEMY":
                    case "ENEMY_ACTIVITY":
                        if (mission.getEnemyActivity() == null) mission.setEnemyActivity(new EnemyActivityExtras());
                        parseEnemy(key, val, mission.getEnemyActivity());
                        break;
                    case "TIMELINE":
                    case "OPERATION_TIMELINE":
                        if (currentTimeline != null) parseTimeline(key, val, currentTimeline);
                        break;
                    case "OTHER":
                        if (mission.getOther() == null) mission.setOther(new OtherExtras());
                        parseOther(key, val, mission.getOther());
                        break;
                    default:
                        // Игнорируем другой ввод
                        break;
                }
            }
        }

        if (mission.getMissionId() == null) throw new RuntimeException("wrong file type");
        return mission;
    }


    private static void parseMission(String k, String v, Mission m) {
        switch (k) {
            case "MISSIONID": m.setMissionId(v); break;
            case "DATE": m.setDate(v); break;
            case "LOCATION": m.setLocation(v); break;
            case "COMMENT": m.setComment(v); break;
            case "OUTCOME": m.setOutcome(v); break;
            case "DAMAGECOST": m.setDamageCost(safeInt(v)); break;
        }
    }

    private static void parseCurse(String k, String v, Mission m) {
        if (m.getCurse() == null) m.setCurse(new Curse());
        switch (k) {
            case "NAME": m.getCurse().setName(v); break;
            case "THREATLEVEL": m.getCurse().setThreatLevel(v); break;
        }
    }

    private static void parseSorcerer(String k, String v, Sorcerer s) {
        switch (k) {
            case "NAME": s.setName(v); break;
            case "RANK": s.setRank(v); break;
        }
    }

    private static void parseTechnique(String k, String v, Technique t) {
        switch (k) {
            case "NAME": t.setName(v); break;
            case "TYPE": t.setType(v); break;
            case "OWNER": t.setOwner(v); break;
            case "DAMAGE": t.setDamage(safeInt(v)); break;
        }
    }

    private static void parseWeather(String k, String v, WeatherExtras w) {
        switch (k) {
            case "WEATHER": w.setWeather(v); break;
            case "TIMEOFDAY": w.setTimeOfDay(v); break;
            case "CURSEENERGYDENSITY": w.setCursedEnergyDensity(safeInt(v)); break;
            case "VISIBILITY": w.setVisibility(parseVisEnum(v)); break;
        }
    }

    private static void parseCiv(String k, String v, CivExtras c) {
        switch (k) {
            case "INJURED": c.setInjured(safeInt(v)); break;
            case "MISSING": c.setMissing(safeInt(v)); break;
            case "EVACUATE": c.setEvacuate(safeInt(v)); break;
            case "PUBLICEXPOSURERISK": c.setPublicExposureRisk(parseExpEnum(v)); break;
        }
    }

    private static void parseEconomic(String k, String v, EconomicAssessmentExtras e) {
        switch (k) {
            case "COMMERCIALDAMAGE": e.setCommercialDamage(safeInt(v)); break;
            case "TRANSPORTDAMAGE": e.setTransportDamage(safeInt(v)); break;
            case "RECOVERYESTIMATEDAYS": e.setRecoveryEstimateDays(safeInt(v)); break;
            case "INSURANCECOVERED": e.setInsuranceCovered(Boolean.parseBoolean(v)); break;
        }
    }

    private static void parseEnemy(String k, String v, EnemyActivityExtras e) {
        switch (k) {
            case "BEHAVIORTYPE": e.setBehaviorType(v); break;
            case "TARGETPRIORITY": e.setTargetPriority(v); break;
            case "ATTACKPATTERNS": e.setAttackPatterns(splitToList(v)); break;
            case "COUNTERMEASURESUSED": e.setCountermeasuresUsed(splitToList(v)); break;
            case "MOBILITY": e.setMobility(parseMobEnum(v)); break;
            case "ESCALATIONRISK": e.setEscalationRisk(parseEscEnum(v)); break;
        }
    }

    private static void parseTimeline(String k, String v, OperationTimelineExtras t) {
        switch (k) {
            case "TIMESTAMP": t.setTimestamp(safeTimestamp(v)); break;
            case "TYPE": t.setType(v); break;
            case "DESCRIPTION": t.setDescription(v); break;
        }
    }

    private static void parseOther(String k, String v, OtherExtras o) {
        switch (k) {
            case "OPERATIONTAGS": o.setOperationTags(v); break;
            case "SUPPORTUNITS": o.setSupportUnits(v); break;
            case "RECOMMENDATIONS": o.setRecommendations(v); break;
            case "NOTES": o.setNotes(v); break;
            case "ARTIFACTSRECOVERED": o.setArtifactsRecovered(v); break;
            case "EVACUATIONZONES": o.setEvacuationZones(v); break;
            case "STATUSEFFECTS": o.setStatusEffects(v); break;
        }
    }


    private static int safeInt(String v) {
        try { return Integer.parseInt(v); } catch (NumberFormatException e) { return 0; }
    }

    private static Timestamp safeTimestamp(String v) {
        try { return Timestamp.valueOf(v); } catch (Exception e) { return null; }
    }

    private static List<String> splitToList(String v) {
        List<String> result = new ArrayList<>();
        if (v == null) return result;

        int start = 0;
        int commaPos;
        while ((commaPos = v.indexOf(',', start)) != -1) {
            String token = v.substring(start, commaPos).trim();
            if (!token.isEmpty()) {
                result.add(token);
            }
            start = commaPos + 1;
        }
        String lastToken = v.substring(start).trim();
        if (!lastToken.isEmpty()) {
            result.add(lastToken);
        }
        return result;
    }

    private static WeatherExtras.VISenum parseVisEnum(String v) {
        try { return WeatherExtras.VISenum.valueOf(v.trim().toUpperCase()); } catch (Exception e) { return null; }
    }

    private static CivExtras.EXPenum parseExpEnum(String v) {
        try { return CivExtras.EXPenum.valueOf(v.trim().toUpperCase()); } catch (Exception e) { return null; }
    }

    private static EnemyActivityExtras.MOBenum parseMobEnum(String v) {
        try { return EnemyActivityExtras.MOBenum.valueOf(v.trim().toUpperCase()); } catch (Exception e) { return null; }
    }

    private static EnemyActivityExtras.ESCenum parseEscEnum(String v) {
        try { return EnemyActivityExtras.ESCenum.valueOf(v.trim().toUpperCase()); } catch (Exception e) { return null; }
    }
}