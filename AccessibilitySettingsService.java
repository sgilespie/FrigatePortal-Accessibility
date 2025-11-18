package com.frigate_admin.frigate_admin.services;

import com.frigate_admin.frigate_admin.DTOs.responses.AccessibilityResponseDTO;
import com.frigate_admin.frigate_admin.DTOs.requests.AccessibilityRequestDTO;
import com.frigate_admin.frigate_admin.entities.AccessibilitySettings;
import com.frigate_admin.frigate_admin.entities.AdminProfile;
import com.frigate_admin.frigate_admin.repositories.AccessibilitySettingsRepository;
import com.frigate_admin.frigate_admin.repositories.AdminProfileRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AccessibilitySettingsService {

    private final AccessibilitySettingsRepository repository;
    private final AdminProfileRepository adminRepository;

    public AccessibilitySettingsService(AccessibilitySettingsRepository repository,
                                        AdminProfileRepository adminRepository) {
        this.repository = repository;
        this.adminRepository = adminRepository;
    }

     // GET settings by Admin ID
    public AccessibilitySettings getSettingsByAdminId(Long adminId) {
        Optional<AdminProfile> adminOpt = adminRepository.findById(adminId);
        if (adminOpt.isEmpty()) return null; // Admin doesn't exist

        return repository.findByAdminProfile(adminOpt.get())
                .orElseGet(() -> createDefaultSettings(adminOpt.get()));
    }

     // POST / PUT: Save settings by Admin ID
    public AccessibilitySettings saveSettingsByAdminId(Long adminId, AccessibilityRequestDTO requestDTO) {
        Optional<AdminProfile> optionalAdmin = adminRepository.findById(adminId);
        if (optionalAdmin.isEmpty()) return null;

        AdminProfile admin = optionalAdmin.get();

        AccessibilitySettings settings = repository.findByAdminProfile(admin)
                .orElse(new AccessibilitySettings());

        settings.setAdminProfile(admin);  // make sure it matches your entity
        settings.setDarkMode(requestDTO.getDarkMode());
        settings.setHighContrast(requestDTO.getHighContrast());
        settings.setFontSize(requestDTO.getFontSize());
        settings.setAudioDescription(requestDTO.getAudioDescription());
        settings.setLanguage(requestDTO.getLanguage());

        return repository.save(settings);
    }

    // Helper: Create default settings
    private AccessibilitySettings createDefaultSettings(AdminProfile admin) {
        AccessibilitySettings settings = new AccessibilitySettings();
        settings.setAdminProfile(admin);
        settings.setDarkMode(false);
        settings.setHighContrast(false);
        settings.setAudioDescription(false);
        settings.setFontSize("medium");
        settings.setLanguage("es"); // default language
        return repository.save(settings);
    }
}