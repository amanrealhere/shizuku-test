package com.samsung.android.sdk.scs.p071ai.text.event;

import java.time.LocalDateTime;

/* JADX INFO: loaded from: classes2.dex */
public class Event {
    boolean allDay;
    String cyclicTime;
    LocalDateTime endDateTime;
    int endIndex;
    boolean hasDay;
    boolean hasMonth;
    boolean hasYear;
    boolean isRelative;
    String location;
    LocalDateTime startDateTime;
    int startIndex;
    String title;
    boolean untilFlag;

    public static Event create() {
        return new Event();
    }

    public String getCyclicTime() {
        return this.cyclicTime;
    }

    public LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    public int getEndIndex() {
        return this.endIndex;
    }

    public String getLocation() {
        return this.location;
    }

    public LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean hasDay() {
        return this.hasDay;
    }

    public boolean hasMonth() {
        return this.hasMonth;
    }

    public boolean hasYear() {
        return this.hasYear;
    }

    public boolean isAllDay() {
        return this.allDay;
    }

    public boolean isRelative() {
        return this.isRelative;
    }

    public boolean isUntilFlag() {
        return this.untilFlag;
    }

    public void setAllDay(boolean z9) {
        this.allDay = z9;
    }

    public void setCyclicTime(String str) {
        this.cyclicTime = str;
    }

    public void setEndDateTime(LocalDateTime localDateTime) {
        this.endDateTime = localDateTime;
    }

    public void setEndIndex(int i11) {
        this.endIndex = i11;
    }

    public void setHasDay(boolean z9) {
        this.hasDay = z9;
    }

    public void setHasMonth(boolean z9) {
        this.hasMonth = z9;
    }

    public void setHasYear(boolean z9) {
        this.hasYear = z9;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setRelative(boolean z9) {
        this.isRelative = z9;
    }

    public void setStartDateTime(LocalDateTime localDateTime) {
        this.startDateTime = localDateTime;
    }

    public void setStartIndex(int i11) {
        this.startIndex = i11;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUntilFlag(boolean z9) {
        this.untilFlag = z9;
    }
}
