package bd;

import gd.C5130a;
import java.io.IOException;
import p193hd.C5412a;
import p193hd.C5414c;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;

/* JADX INFO: renamed from: bd.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1107c extends AbstractC13102g0 {

    /* JADX INFO: renamed from: a */
    public volatile AbstractC13102g0 f4935a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f4936b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f4937c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C13107k f4938d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5130a f4939e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1108d f4940f;

    public C1107c(C1108d c1108d, boolean z9, boolean z11, C13107k c13107k, C5130a c5130a) {
        this.f4940f = c1108d;
        this.f4936b = z9;
        this.f4937c = z11;
        this.f4938d = c13107k;
        this.f4939e = c5130a;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        if (this.f4936b) {
            c5412a.mo3512n0();
            return null;
        }
        AbstractC13102g0 abstractC13102g0M22575h = this.f4935a;
        if (abstractC13102g0M22575h == null) {
            abstractC13102g0M22575h = this.f4938d.m22575h(this.f4940f, this.f4939e);
            this.f4935a = abstractC13102g0M22575h;
        }
        return abstractC13102g0M22575h.mo2771b(c5412a);
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        if (this.f4937c) {
            c5414c.mo3536t();
            return;
        }
        AbstractC13102g0 abstractC13102g0M22575h = this.f4935a;
        if (abstractC13102g0M22575h == null) {
            abstractC13102g0M22575h = this.f4938d.m22575h(this.f4940f, this.f4939e);
            this.f4935a = abstractC13102g0M22575h;
        }
        abstractC13102g0M22575h.mo2772c(c5414c, obj);
    }
}
