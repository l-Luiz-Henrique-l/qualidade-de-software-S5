package com.furreverhome.Furrever_Home.exception;

/**
 * Thrown when a Stream Chat channel cannot be created or updated. Wraps the
 * underlying StreamException from the Stream SDK so callers do not have to
 * depend on a generic RuntimeException to detect this failure case.
 */
public class ChatChannelCreationException extends RuntimeException {
    public ChatChannelCreationException(Throwable cause) {
        super("Failed to create Stream Chat channel", cause);
    }
}
