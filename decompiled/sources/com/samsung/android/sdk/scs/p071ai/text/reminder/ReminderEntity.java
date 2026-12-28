package com.samsung.android.sdk.scs.p071ai.text.reminder;

/* JADX INFO: loaded from: classes2.dex */
public class ReminderEntity {
    int endIndex;
    Place place;
    int startIndex;
    State state;

    public enum Place {
        HOME,
        WORK,
        SCHOOL,
        CAR
    }

    public enum State {
        GET_IN,
        GET_OUT
    }

    public ReminderEntity(Place place, State state, int i11, int i12) {
        this.place = place;
        this.state = state;
        this.startIndex = i11;
        this.endIndex = i12;
    }

    public int getEndIndex() {
        return this.endIndex;
    }

    public Place getPlace() {
        return this.place;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public State getState() {
        return this.state;
    }

    public void setEndIndex(int i11) {
        this.endIndex = i11;
    }

    public void setPlace(Place place) {
        this.place = place;
    }

    public void setStartIndex(int i11) {
        this.startIndex = i11;
    }

    public void setState(State state) {
        this.state = state;
    }
}
