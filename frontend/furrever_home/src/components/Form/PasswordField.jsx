import React from "react";

const PASSWORD_RULES_MESSAGE = "* Your Password must be 8 characters long,should contain a digit, Uppercase Letter, Special and should not contain numerical sequence, alphabetical sequence,keyboard sequence and empty space.";

/**
 * Password input + validation error message, identical in both register
 * forms (PetAdopterRegister and ShelterRegister).
 */
const PasswordField = ({ value, onChange, showError }) => (
    <div>
        <div className="flex items-center justify-between">
            <label htmlFor="password" className="block text-sm font-medium leading-6 text-gray-900">
                Password
            </label>
        </div>
        <div className="mt-1">
            <input
                id="password"
                name="password"
                type="password"
                value={value}
                onChange={onChange}
                autoComplete="current-password"
                required
                className="block w-full rounded-md border-0 py-1.5 text-gray-900 shadow-sm ring-1 ring-inset ring-gray-300 placeholder:text-gray-400 focus:ring-2 focus:ring-inset focus:ring-indigo-600 sm:text-sm sm:leading-6"
                placeholder='Enter a Password'
            />
        </div>
        <div className='text-red-500 text-sm'>
            {showError && <p>{PASSWORD_RULES_MESSAGE}</p>}
        </div>
    </div>
);

export default PasswordField;
