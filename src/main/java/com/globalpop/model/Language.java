
package com.globalpop.model;

/**
 * Model class representing a Language Report record.
 * Contains languageName name, estimated speakers,
 * and percentage of world population.
 */
public class Language {

    private String languageName;
    private long speakers;
    private double worldPercentage;

    public Language() {
    }

    public Language(
            String languageName,
            long speakers,
            double worldPercentage) {

        this.languageName = languageName;
        this.speakers = speakers;
        this.worldPercentage = worldPercentage;
    }

    public String getLanguageName() {
        return languageName;
    }

    public void setLanguageName(String languageName) {
        this.languageName = languageName;
    }

    public long getSpeakers() {
        return speakers;
    }

    public void setSpeakers(long speakers) {
        this.speakers = speakers;
    }

    public double getWorldPercentage() {
        return worldPercentage;
    }

    public void setWorldPercentage(double worldPercentage) {
        this.worldPercentage = worldPercentage;
    }

    @Override
    public String toString() {
        return "Language{" +
                "language='" + languageName + '\'' +
                ", speakers=" + speakers +
                ", worldPercentage=" +
                String.format("%.2f", worldPercentage) + "%" +
                '}';
    }
}
