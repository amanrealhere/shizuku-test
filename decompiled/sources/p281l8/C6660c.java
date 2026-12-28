package p281l8;

import g10.C5020e;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p245jr.C6187b;

/* JADX INFO: renamed from: l8.c */
/* JADX INFO: loaded from: classes.dex */
public final class C6660c {

    /* JADX INFO: renamed from: k */
    public static int f29045k;

    /* JADX INFO: renamed from: a */
    public C6661d f29046a;

    /* JADX INFO: renamed from: b */
    public final String f29047b;

    /* JADX INFO: renamed from: f */
    public double f29051f;

    /* JADX INFO: renamed from: j */
    public final C5020e f29055j;

    /* JADX INFO: renamed from: c */
    public final C6659b f29048c = new C6659b();

    /* JADX INFO: renamed from: d */
    public final C6659b f29049d = new C6659b();

    /* JADX INFO: renamed from: e */
    public final C6659b f29050e = new C6659b();

    /* JADX INFO: renamed from: g */
    public boolean f29052g = true;

    /* JADX INFO: renamed from: h */
    public final CopyOnWriteArraySet f29053h = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: i */
    public double f29054i = 0.0d;

    public C6660c(C5020e c5020e) {
        this.f29055j = c5020e;
        StringBuilder sb2 = new StringBuilder("spring:");
        int i11 = f29045k;
        f29045k = i11 + 1;
        sb2.append(i11);
        this.f29047b = sb2.toString();
        C6661d c6661d = C6661d.f29056c;
        if (c6661d == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        this.f29046a = c6661d;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m14744a() {
        C6659b c6659b = this.f29048c;
        if (Math.abs(c6659b.f29044b) <= 0.005d) {
            return Math.abs(this.f29051f - c6659b.f29043a) <= 0.005d || this.f29046a.f29058b == 0.0d;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m14745b(double d11) {
        C6659b c6659b = this.f29048c;
        c6659b.f29043a = d11;
        this.f29055j.m12455l(this.f29047b);
        for (C6187b c6187b : this.f29053h) {
            c6187b.f27526a.invalidate();
            c6187b.f27527b.invoke();
        }
        double d12 = c6659b.f29043a;
        this.f29051f = d12;
        this.f29050e.f29043a = d12;
        c6659b.f29044b = 0.0d;
    }

    /* JADX INFO: renamed from: c */
    public final void m14746c(double d11) {
        if (this.f29051f == d11 && m14744a()) {
            return;
        }
        this.f29051f = d11;
        this.f29055j.m12455l(this.f29047b);
        Iterator it = this.f29053h.iterator();
        while (it.hasNext()) {
            ((C6187b) it.next()).getClass();
        }
    }
}
