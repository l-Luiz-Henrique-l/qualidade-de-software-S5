import React from "react";

/**
 * Labeled text input matching the markup that was copy-pasted across the
 * pet/lost-pet/profile forms (label + `mt-1` wrapper + input with the same
 * Tailwind classes). Centralizing it here means a future style change only
 * needs to happen in one place.
 */
const FormField = ({
    id,
    label,
    type = "text",
    value,
    onChange,
    placeholder,
    autoComplete = "text",
    required = true,
    size,
}) => (
    <div>
        <label htmlFor={id} className="text-sm font-medium leading-6 text-gray-900 flex">
            {label}
        </label>
        <div className="mt-1">
            <input
                id={id}
                name={id}
                type={type}
                value={value}
                onChange={onChange}
                autoComplete={autoComplete}
                required={required}
                size={size}
                className="block w-full rounded-md border-0 py-1.5 text-gray-900 shadow-sm ring-1 ring-inset ring-gray-300 placeholder:text-gray-400 focus:ring-2 focus:ring-inset focus:ring-indigo-600 sm:text-sm sm:leading-6"
                placeholder={placeholder}
            />
        </div>
    </div>
);

export default FormField;
