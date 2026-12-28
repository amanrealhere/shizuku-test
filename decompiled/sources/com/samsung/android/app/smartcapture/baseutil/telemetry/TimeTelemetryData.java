package com.samsung.android.app.smartcapture.baseutil.telemetry;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/telemetry/TimeTelemetryData;", "Lcom/samsung/android/app/smartcapture/baseutil/telemetry/TelemetryData;", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class TimeTelemetryData implements TelemetryData {

    /* JADX INFO: renamed from: a */
    public final String f13433a;

    /* JADX INFO: renamed from: b */
    public final long f13434b;

    /* JADX INFO: renamed from: c */
    public final long f13435c;

    public TimeTelemetryData(long j11, long j12, String tag) {
        AbstractC6405j.m14278f(tag, "tag");
        this.f13433a = tag;
        this.f13434b = j11;
        this.f13435c = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeTelemetryData)) {
            return false;
        }
        TimeTelemetryData timeTelemetryData = (TimeTelemetryData) obj;
        return AbstractC6405j.m14274b(this.f13433a, timeTelemetryData.f13433a) && this.f13434b == timeTelemetryData.f13434b && this.f13435c == timeTelemetryData.f13435c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f13435c) + AbstractC0073a.m153e(this.f13433a.hashCode() * 31, this.f13434b, 31);
    }

    public final String toString() {
        StringBuilder sbM19445k = AbstractC10177l0.m19445k("[", this.f13433a, "] ", this.f13435c - this.f13434b);
        sbM19445k.append(" ms");
        return sbM19445k.toString();
    }
}
