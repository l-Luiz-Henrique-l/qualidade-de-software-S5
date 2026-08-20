import React from 'react'
import verifyAuthentication from '../hooks/verifyAuthentication'
import { Outlet, Navigate } from 'react-router-dom'

const PublicRoutes = ({ children }) => {
    const userToken = verifyAuthentication()

    if (!userToken) {
        return <Outlet />
    }

    const { userRole } = userToken;

    if (userRole === "SHELTER") {
        return <Navigate to="/shelter/home" />;
    }
    if (userRole === "PETADOPTER") {
        return <Navigate to="/adopter/home" />;
    }
    if (userRole === "ADMIN") {
        return <Navigate to="/admin/home" />;
    }

    return <Outlet />
}

export default PublicRoutes