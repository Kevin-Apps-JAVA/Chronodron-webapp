package com.app.chronodron.shared.Sectors.enums;

public enum SectorAccessLevel {
    MEMBER,
    SUPERVISOR,
    MANAGER;

    public boolean allows(SectorAccessLevel required) {
        return rank() >= required.rank();
    }

    private int rank() {
        return switch (this) {
            case MEMBER -> 1;
            case SUPERVISOR -> 2;
            case MANAGER -> 3;
        };
    }
}