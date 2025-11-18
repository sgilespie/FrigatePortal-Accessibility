package com.frigate_admin.frigate_admin.DTOs.responses;

import com.frigate_admin.frigate_admin.entities.AccessibilitySettings;

public class AccessibilityResponseDTO {
    private Long id;
    private Boolean darkMode;
    private Boolean highContrast;
    private String fontSize;
    private Boolean audioDescription;
    private String language;

    public AccessibilityResponseDTO(AccessibilitySettings accessibility) {
        this.id = accessibility.getId();
        this.darkMode = accessibility.getDarkMode();
        this.highContrast = accessibility.getHighContrast();
        this.fontSize = accessibility.getFontSize();
        this.audioDescription = accessibility.getAudioDescription();
        this.language = accessibility.getLanguage();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Boolean getDarkMode() { return darkMode; }
    public void setDarkMode(Boolean darkMode) { this.darkMode = darkMode; }

    public Boolean getHighContrast() { return highContrast; }
    public void setHighContrast(Boolean highContrast) { this.highContrast = highContrast; }

    public Boolean getAudioDescription() { return audioDescription; }
    public void setAudioDescription(Boolean audioDescription) { this.audioDescription = audioDescription; }

    public String getFontSize() { return fontSize; }
    public void setFontSize(String fontSize) { this.fontSize = fontSize; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }
}