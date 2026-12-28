package p145fb;

import android.graphics.Typeface;
import p276l3.AbstractC6550b;
import p474u9.AbstractC10258s8;

/* JADX INFO: renamed from: fb.c */
/* JADX INFO: loaded from: classes.dex */
public final class C4722c extends AbstractC6550b {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC10258s8 f23038e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4724e f23039f;

    public C4722c(C4724e c4724e, AbstractC10258s8 abstractC10258s8) {
        this.f23039f = c4724e;
        this.f23038e = abstractC10258s8;
    }

    @Override // p276l3.AbstractC6550b
    /* JADX INFO: renamed from: h */
    public final void mo12206h(int i11) {
        this.f23039f.f23057n = true;
        this.f23038e.mo12204a(i11);
    }

    @Override // p276l3.AbstractC6550b
    /* JADX INFO: renamed from: i */
    public final void mo12207i(Typeface typeface) {
        C4724e c4724e = this.f23039f;
        c4724e.f23059p = Typeface.create(typeface, c4724e.f23047d);
        c4724e.f23057n = true;
        this.f23038e.mo12205b(c4724e.f23059p, false);
    }
}
