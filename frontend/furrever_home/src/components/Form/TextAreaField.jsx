import React from "react";

/**
 * Textarea variant of FormField — used by the Address field in both
 * register forms (PetAdopterRegister and ShelterRegister).
 */
const TextAreaField = ({ id, label, value, onChange, placeholder, rows = 2, autoComplete = "text", required = true }) => (
    <div>
        <label htmlFor={id} className="text-sm font-medium leading-6 text-gray-900 flex">
            {label}
        </label>
        <div className="mt-1">
            <textarea
                id={id}
                name={id}
                value={value}
                onChange={onChange}
                rows={rows}
                autoComplete={autoComplete}
                required={required}
                className="block w-full rounded-md border-0 py-1.5 text-gray-900 shadow-sm ring-1 ring-inset ring-gray-300 placeholder:text-gray-400 focus:ring-2 focus:ring-inset focus:ring-indigo-600 sm:text-sm sm:leading-6"
                placeholder={placeholder}
            />
        </div>
    </div>
);

export default TextAreaField;
