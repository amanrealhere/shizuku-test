package td;

import android.content.Context;
import g10.C5020e;
import md.AbstractC7250e;
import md.C7253h;
import p088d9.C3975e;
import p390q9.C8553d;
import p393qd.C8570b;
import p522w9.AbstractC11433zg;
import p522w9.C11045f0;
import p522w9.C11379wg;

/* JADX INFO: renamed from: td.d */
/* JADX INFO: loaded from: classes.dex */
public final class C9789d extends AbstractC7250e {

    /* JADX INFO: renamed from: b */
    public final C7253h f40184b;

    public C9789d(C7253h c7253h) {
        this.f40184b = c7253h;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    @Override // md.AbstractC7250e
    /* JADX INFO: renamed from: b */
    public final Object mo15599b(Object obj) {
        InterfaceC9791f c9792g;
        C8570b c8570b = (C8570b) obj;
        C7253h c7253h = this.f40184b;
        Context contextM15607b = c7253h.m15607b();
        C11379wg c11379wgM20692b = AbstractC11433zg.m20692b(true != AbstractC9786a.m19030c() ? "play-services-mlkit-barcode-scanning" : "barcode-scanning");
        C11045f0 c11045f0 = C9792g.f40192H;
        if (C8553d.m17641a(contextM15607b, "com.google.mlkit.dynamite.barcode") > 0) {
            c9792g = new C9792g(contextM15607b, c8570b, c11379wgM20692b);
        } else {
            C3975e.f20693b.getClass();
            if (C3975e.m11411a(contextM15607b) >= 204500000) {
                c9792g = new C9792g(contextM15607b, c8570b, c11379wgM20692b);
            } else {
                c9792g = new C5020e(contextM15607b, c8570b, c11379wgM20692b);
            }
        }
        return new C9790e(c7253h, c8570b, c9792g, c11379wgM20692b);
    }
}
