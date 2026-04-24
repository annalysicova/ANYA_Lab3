package org.example.MissionRelated;

public class WeatherExtras extends Extras {

    private String weather;
    private String timeOfDay;
    private Integer cursedEnergyDensity;
    public VISenum visibility;

    public enum VISenum {HIGH, LOW, MEDIUM}

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }

    public String getTimeOfDay() {
        return timeOfDay;
    }

    public void setTimeOfDay(String timeOfDay) {
        this.timeOfDay = timeOfDay;
    }

    public Integer getCursedEnergyDensity() {
        return cursedEnergyDensity;
    }

    public void setCursedEnergyDensity(Integer cursedEnergyDensity) {
        this.cursedEnergyDensity = cursedEnergyDensity;
    }

    public VISenum getVisibility() {
        return visibility;
    }

    public void setVisibility(VISenum visibility) {
        this.visibility = visibility;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nWeatherBlock:\n");

        if (weather != null) {
            sb.append("  - Weather: ").append(weather).append("\n");
        }

        if (timeOfDay != null) {
            sb.append("  - Time of Day: ").append(timeOfDay).append("\n");
        }

        if (cursedEnergyDensity != null) {
            sb.append("  - Cursed Energy Density: ").append(cursedEnergyDensity).append("\n");
        }

        if (visibility != null) {
            sb.append("  - Visibility: ").append(visibility);
        }

        return sb.toString();
    }
}
