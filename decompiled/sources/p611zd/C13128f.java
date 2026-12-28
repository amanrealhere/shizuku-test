package p611zd;

import android.content.Context;
import androidx.fragment.app.C0468m0;
import md.AbstractC7250e;
import md.C7253h;
import p088d9.C3975e;
import p348on.C7884b;
import p525wd.InterfaceC11447g;
import p578y9.AbstractC12527mg;
import p578y9.C12491kg;

/* JADX INFO: renamed from: zd.f */
/* JADX INFO: loaded from: classes.dex */
public final class C13128f extends AbstractC7250e {

    /* JADX INFO: renamed from: b */
    public final C7253h f48330b;

    public C13128f(C7253h c7253h) {
        this.f48330b = c7253h;
    }

    @Override // md.AbstractC7250e
    /* JADX INFO: renamed from: b */
    public final Object mo15599b(Object obj) {
        InterfaceC11447g interfaceC11447g = (InterfaceC11447g) obj;
        C12491kg c12491kgM22047a = AbstractC12527mg.m22047a(interfaceC11447g.mo560b());
        Context contextM15607b = this.f48330b.m15607b();
        C3975e.f20693b.getClass();
        return new C13123a(c12491kgM22047a, (C3975e.m11411a(contextM15607b) >= 204700000 || interfaceC11447g.mo565g()) ? new C7884b(contextM15607b, interfaceC11447g, c12491kgM22047a) : new C0468m0(contextM15607b), interfaceC11447g);
    }
}
