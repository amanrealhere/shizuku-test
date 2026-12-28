package p274l1;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import p522w9.AbstractC11228od;

/* JADX INFO: renamed from: l1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6517b {

    /* JADX INFO: renamed from: a */
    public float f28592a;

    /* JADX INFO: renamed from: b */
    public float f28593b;

    /* JADX INFO: renamed from: c */
    public float f28594c;

    /* JADX INFO: renamed from: d */
    public float f28595d;

    /* JADX INFO: renamed from: a */
    public final void m14517a(float f11, float f12, float f13, float f14) {
        this.f28592a = Math.max(f11, this.f28592a);
        this.f28593b = Math.max(f12, this.f28593b);
        this.f28594c = Math.min(f13, this.f28594c);
        this.f28595d = Math.min(f14, this.f28595d);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14518b() {
        return this.f28592a >= this.f28594c || this.f28593b >= this.f28595d;
    }

    public final String toString() {
        return "MutableRect(" + AbstractC11228od.m20517a(this.f28592a) + ArcCommonLog.TAG_COMMA + AbstractC11228od.m20517a(this.f28593b) + ArcCommonLog.TAG_COMMA + AbstractC11228od.m20517a(this.f28594c) + ArcCommonLog.TAG_COMMA + AbstractC11228od.m20517a(this.f28595d) + ')';
    }
}
