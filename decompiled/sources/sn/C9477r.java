package sn;

import bd.C1106b;
import p234j5.C6099a;
import p306m8.C7238b;
import p348on.AbstractC7883a;
import p348on.C7886d;

/* JADX INFO: renamed from: sn.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C9477r extends AbstractC9460a {

    /* JADX INFO: renamed from: d */
    public static final C1106b f38933d = new C1106b("ScspUserIdentity");

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m18619e(C9477r c9477r) throws C7886d {
        try {
            super.mo18606b();
        } catch (C7886d e2) {
            if (e2.f32799a != 40100001) {
                throw e2;
            }
            super.mo18606b();
        }
    }

    @Override // sn.AbstractC9460a
    /* JADX INFO: renamed from: a */
    public final void mo18605a() throws C7886d {
        super.mo18605a();
        C7238b c7238b = AbstractC7883a.f32789a;
        throw new C7886d(80000000, "AccountInfoSupplier is null or doesn't have information.");
    }

    @Override // sn.AbstractC9460a
    /* JADX INFO: renamed from: b */
    public final void mo18606b() {
        AbstractC9460a.m18604d(new C6099a(18, this));
    }

    @Override // sn.AbstractC9460a
    /* JADX INFO: renamed from: c */
    public final void mo18607c() throws C7886d {
        f38933d.m2770e("onRegistrationRequired");
        mo18605a();
        throw null;
    }
}
