import React from "react";
import { FaSun, FaMoon } from "react-icons/fa";

export default function DarkModeSwitch({ enabled, onToggle }) {
  return (
    <div className="flex items-center space-x-3">
      <FaSun className="text-gray-400" aria-hidden="true" />
      <button
        type="button"
        role="switch"
        aria-checked={enabled}
        onClick={onToggle}
        onKeyDown={(e) => {
          if (e.key === "Enter" || e.key === " ") onToggle();
        }}
        tabIndex={0}
        className={`relative inline-flex h-6 w-11 items-center rounded-full transition-all duration-300 ease-in-out focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-blue-500 ${
          enabled ? "bg-gray-600" : "bg-gray-200"
        }`}
      >
        <span
          className={`inline-block h-4 w-4 transform rounded-full transition-transform duration-300 ease-in-out ${
            enabled ? "translate-x-6 bg-orange-500" : "translate-x-1 bg-orange-500"
          }`}
        />
      </button>
      <FaMoon className="text-gray-400" aria-hidden="true" />
    </div>
  );
}
