import React, { useState } from "react";

const CustomDropdown = ({ options, value, onChange, placeholder }) => {
  const [open, setOpen] = useState(false);
  const selectedLabel = options.find(o => o.value === value)?.label || placeholder;

  return (
    <div className="dropdown-container">
      <button onClick={() => setOpen(!open)}>{selectedLabel}</button>
      {open && (
        <div className="dropdown-menu">
          {options.map(o => (
            <div key={o.value} onClick={() => { onChange(o.value); setOpen(false); }}>
              {o.label}
            </div>
          ))}
        </div>
      )}
    </div>
  );
};

export default CustomDropdown;
