package com.frigate_admin.frigate_admin.repositories;

import com.frigate_admin.frigate_admin.entities.AccessibilitySettings;
import com.frigate_admin.frigate_admin.entities.AdminProfile;
import org.springframework.data.jpa.repository.JpaRepository;

//import java.util.List;
import java.util.Optional;

public interface AccessibilitySettingsRepository extends JpaRepository<AccessibilitySettings, Long> {
    Optional<AccessibilitySettings> findByAdminProfile(AdminProfile adminProfile);
}