package p139f5;

import android.os.Bundle;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.Objects;
import p004a3.AbstractC0073a;
import p028b5.C1036n0;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: f5.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4613w0 {

    /* JADX INFO: renamed from: k */
    public static final C1036n0 f22728k;

    /* JADX INFO: renamed from: l */
    public static final C4613w0 f22729l;

    /* JADX INFO: renamed from: m */
    public static final String f22730m;

    /* JADX INFO: renamed from: n */
    public static final String f22731n;

    /* JADX INFO: renamed from: o */
    public static final String f22732o;

    /* JADX INFO: renamed from: p */
    public static final String f22733p;

    /* JADX INFO: renamed from: q */
    public static final String f22734q;

    /* JADX INFO: renamed from: r */
    public static final String f22735r;

    /* JADX INFO: renamed from: s */
    public static final String f22736s;

    /* JADX INFO: renamed from: t */
    public static final String f22737t;

    /* JADX INFO: renamed from: u */
    public static final String f22738u;

    /* JADX INFO: renamed from: v */
    public static final String f22739v;

    /* JADX INFO: renamed from: a */
    public final C1036n0 f22740a;

    /* JADX INFO: renamed from: b */
    public final boolean f22741b;

    /* JADX INFO: renamed from: c */
    public final long f22742c;

    /* JADX INFO: renamed from: d */
    public final long f22743d;

    /* JADX INFO: renamed from: e */
    public final long f22744e;

    /* JADX INFO: renamed from: f */
    public final int f22745f;

    /* JADX INFO: renamed from: g */
    public final long f22746g;

    /* JADX INFO: renamed from: h */
    public final long f22747h;

    /* JADX INFO: renamed from: i */
    public final long f22748i;

    /* JADX INFO: renamed from: j */
    public final long f22749j;

    static {
        C1036n0 c1036n0 = new C1036n0(0, null, 0, 0L, 0L, -1, -1);
        f22728k = c1036n0;
        f22729l = new C4613w0(c1036n0, false, -9223372036854775807L, -9223372036854775807L, 0L, 0, 0L, -9223372036854775807L, -9223372036854775807L, 0L);
        int i11 = AbstractC3933g.f20530a;
        f22730m = Integer.toString(0, 36);
        f22731n = Integer.toString(1, 36);
        f22732o = Integer.toString(2, 36);
        f22733p = Integer.toString(3, 36);
        f22734q = Integer.toString(4, 36);
        f22735r = Integer.toString(5, 36);
        f22736s = Integer.toString(6, 36);
        f22737t = Integer.toString(7, 36);
        f22738u = Integer.toString(8, 36);
        f22739v = Integer.toString(9, 36);
    }

    public C4613w0(C1036n0 c1036n0, boolean z9, long j11, long j12, long j13, int i11, long j14, long j15, long j16, long j17) {
        AbstractC3927a.m11352c(z9 == (c1036n0.f4627f != -1));
        this.f22740a = c1036n0;
        this.f22741b = z9;
        this.f22742c = j11;
        this.f22743d = j12;
        this.f22744e = j13;
        this.f22745f = i11;
        this.f22746g = j14;
        this.f22747h = j15;
        this.f22748i = j16;
        this.f22749j = j17;
    }

    /* JADX INFO: renamed from: a */
    public static C4613w0 m12071a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f22730m);
        return new C4613w0(bundle2 == null ? f22728k : C1036n0.m2586a(bundle2), bundle.getBoolean(f22731n, false), bundle.getLong(f22732o, -9223372036854775807L), bundle.getLong(f22733p, -9223372036854775807L), bundle.getLong(f22734q, 0L), bundle.getInt(f22735r, 0), bundle.getLong(f22736s, 0L), bundle.getLong(f22737t, -9223372036854775807L), bundle.getLong(f22738u, -9223372036854775807L), bundle.getLong(f22739v, 0L));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4613w0.class == obj.getClass()) {
            C4613w0 c4613w0 = (C4613w0) obj;
            if (this.f22742c == c4613w0.f22742c && this.f22740a.equals(c4613w0.f22740a) && this.f22741b == c4613w0.f22741b && this.f22743d == c4613w0.f22743d && this.f22744e == c4613w0.f22744e && this.f22745f == c4613w0.f22745f && this.f22746g == c4613w0.f22746g && this.f22747h == c4613w0.f22747h && this.f22748i == c4613w0.f22748i && this.f22749j == c4613w0.f22749j) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f22740a, Boolean.valueOf(this.f22741b));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SessionPositionInfo {PositionInfo {mediaItemIndex=");
        C1036n0 c1036n0 = this.f22740a;
        sb2.append(c1036n0.f4622a);
        sb2.append(", periodIndex=");
        sb2.append(c1036n0.f4624c);
        sb2.append(", positionMs=");
        sb2.append(c1036n0.f4625d);
        sb2.append(", contentPositionMs=");
        sb2.append(c1036n0.f4626e);
        sb2.append(", adGroupIndex=");
        sb2.append(c1036n0.f4627f);
        sb2.append(", adIndexInAdGroup=");
        sb2.append(c1036n0.f4628g);
        sb2.append("}, isPlayingAd=");
        sb2.append(this.f22741b);
        sb2.append(", eventTimeMs=");
        sb2.append(this.f22742c);
        sb2.append(", durationMs=");
        sb2.append(this.f22743d);
        sb2.append(", bufferedPositionMs=");
        sb2.append(this.f22744e);
        sb2.append(", bufferedPercentage=");
        sb2.append(this.f22745f);
        sb2.append(", totalBufferedDurationMs=");
        sb2.append(this.f22746g);
        sb2.append(", currentLiveOffsetMs=");
        sb2.append(this.f22747h);
        sb2.append(", contentDurationMs=");
        sb2.append(this.f22748i);
        sb2.append(", contentBufferedPositionMs=");
        return AbstractC0073a.m157i(this.f22749j, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, sb2);
    }
}
