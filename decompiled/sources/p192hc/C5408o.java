package p192hc;

import nc.C7531k;

/* JADX INFO: renamed from: hc.o */
/* JADX INFO: loaded from: classes.dex */
public final class C5408o {

    /* JADX INFO: renamed from: a */
    public final C5395b f25052a;

    /* JADX INFO: renamed from: b */
    public final C5410q f25053b;

    /* JADX INFO: renamed from: c */
    public int f25054c = -1;

    /* JADX INFO: renamed from: d */
    public C7531k f25055d;

    public C5408o(C5395b c5395b, C5410q c5410q) {
        this.f25052a = c5395b;
        this.f25053b = c5410q;
    }

    /* JADX INFO: renamed from: a */
    public final C7531k m12929a() {
        if (this.f25055d == null) {
            this.f25052a.m12920f();
            if (this.f25055d == null) {
                throw new AssertionError();
            }
        }
        return this.f25055d;
    }

    public final String toString() {
        return "v" + this.f25054c + "(" + this.f25053b + ")";
    }
}
