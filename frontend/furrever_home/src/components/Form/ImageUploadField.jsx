import React from "react";

/**
 * The "Upload Image" block repeated verbatim in every pet/lost-pet form.
 */
const ImageUploadField = ({ onImageSelected, required = true }) => (
    <div>
        <label htmlFor="petImageUpload" className="block text-sm font-medium leading-6 text-gray-900">Upload Image</label>
        <input
            id="petImageUpload"
            type="file"
            name="petImage"
            required={required}
            onChange={(event) => onImageSelected(event.target.files[0])}
            className="w-full text-black text-sm bg-white border file:cursor-pointer cursor-pointer file:border-0 file:py-2.5 file:px-4 file:bg-gray-100 file:hover:bg-gray-200 file:text-black rounded"
        />
        <p className="text-xs text-gray-400 mt-2">PNG, JPG are Allowed.</p>
    </div>
);

export default ImageUploadField;
