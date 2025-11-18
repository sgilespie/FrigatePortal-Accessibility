package com.frigate_admin.frigate_admin.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "accessibility_settings")
public class AccessibilitySettings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "admin_profile_id", referencedColumnName = "id", unique = true, nullable = false)
    private AdminProfile adminProfile;

    @Column(name = "dark_mode")
    private Boolean darkMode = false;

    @Column(name = "high_contrast")
    private Boolean highContrast = false;

    @Column(name = "font_size")
    private String fontSize = "medium";

    @Column(name = "audio_description")
    private Boolean audioDescription = false;

    @Column(name = "language")
    private String language = "en";

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public AdminProfile getAdminProfile() { return adminProfile; }
    public void setAdminProfile(AdminProfile adminProfile) { this.adminProfile = adminProfile; }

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