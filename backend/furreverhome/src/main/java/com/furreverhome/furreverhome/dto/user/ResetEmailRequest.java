package com.furreverhome.furreverhome.dto.user;

import com.furreverhome.furreverhome.validation.ValidEmail;

public record ResetEmailRequest(@ValidEmail String email) {
}
