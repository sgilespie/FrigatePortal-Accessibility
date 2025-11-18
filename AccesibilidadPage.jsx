import React, { useState, useEffect } from "react";
import DarkModeSwitch from "./DarkModeSwitch.jsx";
import HighContrastSwitch from "./HighContrastSwitch.jsx";
import CustomDropdown from "./CustomDropdown.jsx";
import { useTranslation } from "react-i18next";
import { toast } from "sonner";
import { useAuth } from "$/context/authContext";
import { useUpdateAccessibilitySettings } from "$/services/mutations/accessibility-service";
import { useNavigate } from "react-router-dom";

import "./AccesibilidadPage.css";

const AccesibilidadPage = () => {
  const { t, i18n } = useTranslation();
  const { currentUser } = useAuth();
  const { trigger, isMutating } = useUpdateAccessibilitySettings();
  const navigate = useNavigate();

  const [settings, setSettings] = useState({
    darkMode: false,
    highContrast: false,
    audioDescription: false,
    fontSize: "medium",
    language: i18n.language,
  });

  const handleCancel = () => {
    navigate("/"); // go back to home or desired route
  };

  // Load initial settings
  useEffect(() => {
    const savedDark = localStorage.getItem("darkMode") === "enabled";
    const savedContrast = localStorage.getItem("highContrast") === "enabled";
    const savedFont = localStorage.getItem("fontSize") || "medium";
    const savedLanguage = i18n.language;

    setSettings({
      darkMode: savedDark,
      highContrast: savedContrast,
      audioDescription: false,
      fontSize: savedFont,
      language: savedLanguage,
    });

    document.documentElement.classList.toggle("dark", savedDark);
    document.documentElement.classList.toggle("high-contrast", savedContrast);
    document.documentElement.style.fontSize = getFontSize(savedFont);
  }, [i18n]);

  const getFontSize = (size) => {
    switch (size) {
      case "small":
        return "14px";
      case "large":
        return "18px";
      default:
        return "16px";
    }
  };

  const autoSave = async (newSettings) => {
    if (!currentUser?.id) {
      toast.error(t("user-info-not-available"));
      return;
    }

    try {
      const result = await trigger({
        adminId: currentUser.id,
        settings: newSettings,
      });

      if (result?.success) {
        toast.success(t("accessibility-settings-updated"));
      }
    } catch (error) {
      console.error("Failed to update accessibility settings:", error);
      toast.error(t("accessibility-settings-update-failed"));
    }
  };

  const handleDarkModeToggle = () => {
    const newValue = !settings.darkMode;
    const updated = { ...settings, darkMode: newValue };
    setSettings(updated);
    document.documentElement.classList.toggle("dark", newValue);
    localStorage.setItem("darkMode", newValue ? "enabled" : "disabled");
    autoSave(updated);
  };

  const handleHighContrastToggle = () => {
    const newValue = !settings.highContrast;
    const updated = { ...settings, highContrast: newValue };
    setSettings(updated);
    document.documentElement.classList.toggle("high-contrast", newValue);
    localStorage.setItem("highContrast", newValue ? "enabled" : "disabled");
    autoSave(updated);
  };

  const handleAudioDescriptionToggle = () => {
    const newValue = !settings.audioDescription;
    const updated = { ...settings, audioDescription: newValue };
    setSettings(updated);

    if (newValue) {
      const text = document.querySelector(".accesibilidad-container")?.innerText;
      if (text) {
        const utterance = new SpeechSynthesisUtterance(text);
        utterance.lang = i18n.language;
        window.speechSynthesis.speak(utterance);
      }
    } else {
      window.speechSynthesis.cancel();
    }

    autoSave(updated);
  };

  const handleFontChange = (size) => {
    const updated = { ...settings, fontSize: size };
    setSettings(updated);
    document.documentElement.style.fontSize = getFontSize(size);
    localStorage.setItem("fontSize", size);
    autoSave(updated);
  };

  const handleLanguageChange = async (lang) => {
    i18n.changeLanguage(lang);
    const updated = { ...settings, language: lang };
    setSettings(updated);
    autoSave(updated);
  };

  return (
    <div className="accesibilidad-container">
      <h1 className="accesibilidad-title">{t("title")}</h1>

      <div className="accesibilidad-option">
        <span>{t("modo-oscuro")}</span>
        <DarkModeSwitch enabled={settings.darkMode} onToggle={handleDarkModeToggle} />
      </div>

      <div className="accesibilidad-option">
        <span>{t("modo-alto-contraste")}</span>
        <HighContrastSwitch enabled={settings.highContrast} onToggle={handleHighContrastToggle} />
      </div>

      <div className="accesibilidad-option">
        <span>{t("audio-descriptivo")}</span>
        <label className="switch">
          <input
            type="checkbox"
            checked={settings.audioDescription}
            onChange={handleAudioDescriptionToggle}
          />
          <span className="slider" />
        </label>
      </div>

      <div className="accesibilidad-option">
        <span>{t("idioma-para-mostrar")}</span>
        <CustomDropdown
          placeholder={t("idioma-para-mostrar")}
          options={[
            { label: "Español", value: "es" },
            { label: "English", value: "en" },
          ]}
          value={settings.language}
          onChange={handleLanguageChange}
        />
      </div>

      <div className="accesibilidad-option">
        <span>{t("tamano-de-fuente")}</span>
        <CustomDropdown
          placeholder={t("fuente")}
          options={[
            { label: t("pequena"), value: "small" },
            { label: t("mediana"), value: "medium" },
            { label: t("grande"), value: "large" },
          ]}
          value={settings.fontSize}
          onChange={handleFontChange}
        />
      </div>

      {/* Centered Cancel Button */}
      <div className="accesibilidad-buttons">
        <button
          type="button"
          onClick={handleCancel}
          disabled={isMutating}
          className="cancel-button"
        >
          {t("cancel")}
        </button>
      </div>

      {isMutating && (
        <div className="mt-4 text-center text-sm text-gray-500">
          {t("saving-preferences")}
        </div>
      )}
    </div>
  );
};

export default AccesibilidadPage;
