package bz;

import java.io.IOException;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5900a0;
import p227iz.C5906g;
import p227iz.C5911l;
import p227iz.InterfaceC5908i;
import p227iz.InterfaceC5924y;
import p624zy.C13226k;

/* JADX INFO: renamed from: bz.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1228b implements InterfaceC5924y {

    /* JADX INFO: renamed from: a */
    public final C5911l f5145a;

    /* JADX INFO: renamed from: b */
    public boolean f5146b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1234h f5147c;

    public AbstractC1228b(C1234h c1234h) {
        this.f5147c = c1234h;
        this.f5145a = new C5911l(((InterfaceC5908i) c1234h.f5165e).mo2964c());
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: O */
    public long mo2962O(C5906g sink, long j11) throws IOException {
        C1234h c1234h = this.f5147c;
        AbstractC6405j.m14278f(sink, "sink");
        try {
            return ((InterfaceC5908i) c1234h.f5165e).mo2962O(sink, j11);
        } catch (IOException e2) {
            ((C13226k) c1234h.f5164d).m22700k();
            m2963a();
            throw e2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m2963a() {
        C1234h c1234h = this.f5147c;
        int i11 = c1234h.f5162b;
        if (i11 == 6) {
            return;
        }
        if (i11 != 5) {
            throw new IllegalStateException("state: " + c1234h.f5162b);
        }
        C5911l c5911l = this.f5145a;
        C5900a0 c5900a0 = c5911l.f26518e;
        c5911l.f26518e = C5900a0.f26491d;
        c5900a0.mo13484a();
        c5900a0.mo13485b();
        c1234h.f5162b = 6;
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2964c() {
        return this.f5145a;
    }
}
