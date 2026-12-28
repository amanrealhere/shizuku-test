package com.samsung.android.app.smartcapture.aiassist.logging;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/logging/PathData;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class PathData {

    /* JADX INFO: renamed from: a */
    public final float f11976a;

    /* JADX INFO: renamed from: b */
    public final float f11977b;

    /* JADX INFO: renamed from: c */
    public final int f11978c;

    /* JADX INFO: renamed from: d */
    public final long f11979d;

    public PathData(float f11, float f12, int i11, long j11) {
        this.f11976a = f11;
        this.f11977b = f12;
        this.f11978c = i11;
        this.f11979d = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PathData)) {
            return false;
        }
        PathData pathData = (PathData) obj;
        return Float.compare(this.f11976a, pathData.f11976a) == 0 && Float.compare(this.f11977b, pathData.f11977b) == 0 && this.f11978c == pathData.f11978c && this.f11979d == pathData.f11979d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f11979d) + AbstractC2834b.m8485b(this.f11978c, AbstractC0073a.m149a(this.f11977b, Float.hashCode(this.f11976a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM172x = AbstractC0073a.m172x("PathData(x=", ", y=", ", action=", this.f11976a, this.f11977b);
        sbM172x.append(this.f11978c);
        sbM172x.append(", eventTime=");
        sbM172x.append(this.f11979d);
        sbM172x.append(")");
        return sbM172x.toString();
    }
}
