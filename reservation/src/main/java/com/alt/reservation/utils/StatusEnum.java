package com.alt.reservation.utils;

import java.util.Optional;

public enum StatusEnum {
    CREATED,
    CANCELLED;

    public static Optional<StatusEnum> getEnumFromName(String name) {
        for (StatusEnum status : StatusEnum.values()) {
            if (status.toString().equals(name)) {
                return Optional.of(status);
            }
        }
        return Optional.empty();
    }
}
