package com.samsung.android.app.smartcapture.baseutil.telemetry;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/telemetry/HardwareInfoTelemetryData;", "Lcom/samsung/android/app/smartcapture/baseutil/telemetry/TelemetryData;", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class HardwareInfoTelemetryData implements TelemetryData {

    /* JADX INFO: renamed from: a */
    public final String f13422a;

    /* JADX INFO: renamed from: b */
    public final int f13423b;

    /* JADX INFO: renamed from: c */
    public final int f13424c;

    /* JADX INFO: renamed from: d */
    public final int f13425d;

    /* JADX INFO: renamed from: e */
    public final float f13426e;

    /* JADX INFO: renamed from: f */
    public final long f13427f;

    public HardwareInfoTelemetryData(String tag, int i11, int i12, int i13, float f11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC6405j.m14278f(tag, "tag");
        this.f13422a = tag;
        this.f13423b = i11;
        this.f13424c = i12;
        this.f13425d = i13;
        this.f13426e = f11;
        this.f13427f = jCurrentTimeMillis;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HardwareInfoTelemetryData)) {
            return false;
        }
        HardwareInfoTelemetryData hardwareInfoTelemetryData = (HardwareInfoTelemetryData) obj;
        return AbstractC6405j.m14274b(this.f13422a, hardwareInfoTelemetryData.f13422a) && this.f13423b == hardwareInfoTelemetryData.f13423b && this.f13424c == hardwareInfoTelemetryData.f13424c && this.f13425d == hardwareInfoTelemetryData.f13425d && Float.compare(this.f13426e, hardwareInfoTelemetryData.f13426e) == 0 && this.f13427f == hardwareInfoTelemetryData.f13427f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f13427f) + AbstractC0073a.m149a(this.f13426e, AbstractC2834b.m8485b(this.f13425d, AbstractC2834b.m8485b(this.f13424c, AbstractC2834b.m8485b(this.f13423b, this.f13422a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return this.f13422a + " JAVA Heap : " + (this.f13423b / SpenSettingSelectionInfo.FIND_TYPE_FORMULA) + " MB, Native Heap : " + (this.f13424c / SpenSettingSelectionInfo.FIND_TYPE_FORMULA) + " MB, Total Pss : " + (this.f13425d / SpenSettingSelectionInfo.FIND_TYPE_FORMULA) + " MB, Device Temperature: " + this.f13426e + " ℃";
    }
}
