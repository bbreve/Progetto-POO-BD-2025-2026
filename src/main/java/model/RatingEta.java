package model;

public enum RatingEta {
    TUTTI,
    ETA_9_PLUS,
    ETA_16_PLUS,
    ETA_18_PLUS;

    public boolean isAdattoABambino() {
        return this == TUTTI || this == ETA_9_PLUS;
    }
}
