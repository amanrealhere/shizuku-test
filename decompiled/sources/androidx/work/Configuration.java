package androidx.work;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.C2114a;
import java.util.concurrent.ExecutorService;
import p010a9.C0179d;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p578y9.AbstractC12347cf;
import p606z6.C13042j;
import tm.C9809a;

/* JADX INFO: loaded from: classes.dex */
public final class Configuration {

    /* JADX INFO: renamed from: h */
    public final C2114a f3428h;

    /* JADX INFO: renamed from: i */
    public final C2114a f3429i;

    /* JADX INFO: renamed from: j */
    public final C2114a f3430j;

    /* JADX INFO: renamed from: k */
    public final C2114a f3431k;

    /* JADX INFO: renamed from: l */
    public final String f3432l;

    /* JADX INFO: renamed from: a */
    public final ExecutorService f3421a = AbstractC12347cf.m21881a(false);

    /* JADX INFO: renamed from: b */
    public final C6237f f3422b = AbstractC0899k0.f3948a;

    /* JADX INFO: renamed from: c */
    public final ExecutorService f3423c = AbstractC12347cf.m21881a(true);

    /* JADX INFO: renamed from: d */
    public final C13042j f3424d = new C13042j();

    /* JADX INFO: renamed from: e */
    public final C13042j f3425e = C13042j.f48188a;

    /* JADX INFO: renamed from: f */
    public final C13042j f3426f = C13042j.f48189b;

    /* JADX INFO: renamed from: g */
    public final C9809a f3427g = new C9809a(1);

    /* JADX INFO: renamed from: n */
    public final int f3434n = 4;

    /* JADX INFO: renamed from: o */
    public final int f3435o = EnumC1814f0.EDITION_MAX_VALUE;

    /* JADX INFO: renamed from: q */
    public final int f3437q = 20;

    /* JADX INFO: renamed from: m */
    public final long f3433m = 600000;

    /* JADX INFO: renamed from: p */
    public final int f3436p = 8;

    /* JADX INFO: renamed from: r */
    public final boolean f3438r = true;

    /* JADX INFO: renamed from: s */
    public final C13042j f3439s = new C13042j();

    public Configuration(C0179d c0179d) {
        this.f3428h = (C2114a) c0179d.f523b;
        this.f3429i = (C2114a) c0179d.f524c;
        this.f3430j = (C2114a) c0179d.f525d;
        this.f3431k = (C2114a) c0179d.f526e;
        this.f3432l = (String) c0179d.f527f;
    }
}
