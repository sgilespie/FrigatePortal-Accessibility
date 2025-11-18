package com.frigate_admin.frigate_admin.controller;

import com.frigate_admin.frigate_admin.DTOs.requests.AccessibilityRequestDTO;
import com.frigate_admin.frigate_admin.DTOs.responses.AccessibilityResponseDTO;
import com.frigate_admin.frigate_admin.DTOs.responses.ApiResponse;
import com.frigate_admin.frigate_admin.entities.AccessibilitySettings;
import com.frigate_admin.frigate_admin.entities.AdminProfile;
import com.frigate_admin.frigate_admin.services.AccessibilitySettingsService;
import com.frigate_admin.frigate_admin.services.AdminProfileService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/settings/accessibility")
@CrossOrigin(origins = "http://localhost:5173")
public class AccessibilitySettingsController {

    private final AccessibilitySettingsService accessibilityService;

    public AccessibilitySettingsController(AccessibilitySettingsService accessibilityService) {
        this.accessibilityService = accessibilityService;
    }

    @GetMapping("/admin/{adminId}")
    public ResponseEntity<ApiResponse<AccessibilityResponseDTO>> getSettingsByAdminId(@PathVariable Long adminId) {
        AccessibilitySettings settings = accessibilityService.getSettingsByAdminId(adminId);

        if (settings == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>("Accessibility settings not found for this admin", false, null));
        }

        AccessibilityResponseDTO responseDTO = new AccessibilityResponseDTO(settings);
        return ResponseEntity.ok(new ApiResponse<>("Accessibility settings fetched", true, responseDTO));
    }

@PostMapping("/admin/{adminId}")
public ResponseEntity<ApiResponse<AccessibilityResponseDTO>> saveSettingsByAdminId(
        @PathVariable Long adminId,
        @RequestBody AccessibilityRequestDTO requestDTO 
) {
    AccessibilitySettings saved = accessibilityService.saveSettingsByAdminId(adminId, requestDTO);

    if (saved == null) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Admin not found", false, null));
    }

    AccessibilityResponseDTO responseDTO = new AccessibilityResponseDTO(saved);
    return ResponseEntity.ok(new ApiResponse<>("Accessibility settings updated", true, responseDTO));
}

}