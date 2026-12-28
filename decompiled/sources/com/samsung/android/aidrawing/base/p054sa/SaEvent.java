package com.samsung.android.aidrawing.base.p054sa;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/base/sa/SaEvent;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class SaEvent {

    /* JADX INFO: renamed from: a */
    public final String f8449a;

    /* JADX INFO: renamed from: b */
    public final String f8450b;

    public SaEvent(String str, String str2) {
        this.f8449a = str;
        this.f8450b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SaEvent)) {
            return false;
        }
        SaEvent saEvent = (SaEvent) obj;
        return AbstractC6405j.m14274b(this.f8449a, saEvent.f8449a) && AbstractC6405j.m14274b(this.f8450b, saEvent.f8450b);
    }

    public final int hashCode() {
        return this.f8450b.hashCode() + (this.f8449a.hashCode() * 31);
    }

    public final String toString() {
        return AbstractC2834b.m8494k("SaEvent(eventId=", this.f8449a, ", screenId=", this.f8450b, ")");
    }
}
