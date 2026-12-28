package com.samsung.android.app.smartcapture.aiassist.rewind;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import kotlin.Metadata;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindPolicy;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class RewindPolicy {

    /* JADX INFO: renamed from: a */
    public final String f12198a;

    /* JADX INFO: renamed from: b */
    public final int f12199b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f12200c;

    public RewindPolicy(ArrayList arrayList, int i11, String str) {
        this.f12198a = str;
        this.f12199b = i11;
        this.f12200c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RewindPolicy)) {
            return false;
        }
        RewindPolicy rewindPolicy = (RewindPolicy) obj;
        return this.f12198a.equals(rewindPolicy.f12198a) && this.f12199b == rewindPolicy.f12199b && this.f12200c.equals(rewindPolicy.f12200c);
    }

    public final int hashCode() {
        return this.f12200c.hashCode() + AbstractC2834b.m8485b(this.f12199b, this.f12198a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbM171w = AbstractC0073a.m171w("RewindPolicy(version=", this.f12199b, this.f12198a, ", versionCode=", ", allowList=");
        sbM171w.append(this.f12200c);
        sbM171w.append(")");
        return sbM171w.toString();
    }
}
