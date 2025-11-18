package com.frigate_admin.frigate_admin.DTOs.requests;

public class AccessibilityRequestDTO {
    private Boolean darkMode;
    private Boolean highContrast;
    private String fontSize;
    private Boolean audioDescription;
    private String language;

    // Getters and setters
    public Boolean getDarkMode() { return darkMode; }
    public void setDarkMode(Boolean darkMode) { this.darkMode = darkMode; }

    public Boolean getHighContrast() { return highContrast; }
    public void setHighContrast(Boolean highContrast) { this.highContrast = highContrast; }

    public String getFontSize() { return fontSize; }
    public void setFontSize(String fontSize) { this.fontSize = fontSize; }

    public Boolean getAudioDescription() { return audioDescription; }
    public void setAudioDescription(Boolean audioDescription) { this.audioDescription = audioDescription; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
}
