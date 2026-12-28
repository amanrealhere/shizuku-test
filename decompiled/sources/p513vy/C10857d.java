package p513vy;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.protobuf.EnumC1814f0;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: vy.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C10857d {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f43223n = 0;

    /* JADX INFO: renamed from: a */
    public final boolean f43224a;

    /* JADX INFO: renamed from: b */
    public final boolean f43225b;

    /* JADX INFO: renamed from: c */
    public final int f43226c;

    /* JADX INFO: renamed from: d */
    public final int f43227d;

    /* JADX INFO: renamed from: e */
    public final boolean f43228e;

    /* JADX INFO: renamed from: f */
    public final boolean f43229f;

    /* JADX INFO: renamed from: g */
    public final boolean f43230g;

    /* JADX INFO: renamed from: h */
    public final int f43231h;

    /* JADX INFO: renamed from: i */
    public final int f43232i;

    /* JADX INFO: renamed from: j */
    public final boolean f43233j;

    /* JADX INFO: renamed from: k */
    public final boolean f43234k;

    /* JADX INFO: renamed from: l */
    public final boolean f43235l;

    /* JADX INFO: renamed from: m */
    public String f43236m;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        AbstractC6405j.m14278f(timeUnit, "timeUnit");
        timeUnit.toSeconds(EnumC1814f0.EDITION_MAX_VALUE);
    }

    public C10857d(boolean z9, boolean z11, int i11, int i12, boolean z12, boolean z13, boolean z14, int i13, int i14, boolean z15, boolean z16, boolean z17, String str) {
        this.f43224a = z9;
        this.f43225b = z11;
        this.f43226c = i11;
        this.f43227d = i12;
        this.f43228e = z12;
        this.f43229f = z13;
        this.f43230g = z14;
        this.f43231h = i13;
        this.f43232i = i14;
        this.f43233j = z15;
        this.f43234k = z16;
        this.f43235l = z17;
        this.f43236m = str;
    }

    public final String toString() {
        String str = this.f43236m;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f43224a) {
            sb2.append("no-cache, ");
        }
        if (this.f43225b) {
            sb2.append("no-store, ");
        }
        int i11 = this.f43226c;
        if (i11 != -1) {
            sb2.append("max-age=");
            sb2.append(i11);
            sb2.append(ArcCommonLog.TAG_COMMA);
        }
        int i12 = this.f43227d;
        if (i12 != -1) {
            sb2.append("s-maxage=");
            sb2.append(i12);
            sb2.append(ArcCommonLog.TAG_COMMA);
        }
        if (this.f43228e) {
            sb2.append("private, ");
        }
        if (this.f43229f) {
            sb2.append("public, ");
        }
        if (this.f43230g) {
            sb2.append("must-revalidate, ");
        }
        int i13 = this.f43231h;
        if (i13 != -1) {
            sb2.append("max-stale=");
            sb2.append(i13);
            sb2.append(ArcCommonLog.TAG_COMMA);
        }
        int i14 = this.f43232i;
        if (i14 != -1) {
            sb2.append("min-fresh=");
            sb2.append(i14);
            sb2.append(ArcCommonLog.TAG_COMMA);
        }
        if (this.f43233j) {
            sb2.append("only-if-cached, ");
        }
        if (this.f43234k) {
            sb2.append("no-transform, ");
        }
        if (this.f43235l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
        this.f43236m = string;
        return string;
    }
}
