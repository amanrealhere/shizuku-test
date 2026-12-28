package sn;

import bd.C1106b;
import com.samsung.android.app.C2115b;
import p141f7.AbstractC4628f;
import p306m8.C7238b;
import p324nn.AbstractC7563a;
import p348on.AbstractC7883a;
import p348on.C7884b;
import p545x9.AbstractC11962z8;
import p610zc.C13113q;
import tn.InterfaceC9813d;

/* JADX INFO: renamed from: sn.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C9479t extends AbstractC11962z8 {

    /* JADX INFO: renamed from: a */
    public final C1106b f38935a = new C1106b("UserUpdater");

    /* JADX INFO: renamed from: b */
    public final C9467h f38936b;

    public C9479t(C9467h c9467h) {
        this.f38936b = c9467h;
    }

    @Override // p545x9.AbstractC11962z8
    /* JADX INFO: renamed from: b */
    public final void mo18617b() {
        C7238b c7238b = AbstractC7883a.f32789a;
        this.f38935a.m2770e("no push info or account info. skip to update push info.");
        C9462c c9462cM21373a = AbstractC11962z8.m21373a();
        if (c9462cM21373a.f38890a == null && c9462cM21373a.f38891b == null && c9462cM21373a.f38892c == null) {
            return;
        }
        try {
            C9467h c9467h = this.f38936b;
            c9467h.getClass();
            C13113q c13113q = new C13113q();
            AbstractC4628f.m12083a(c13113q, c9462cM21373a);
            ((InterfaceC9813d) ((C7884b) c9467h.f22785c).f32795f).mo19050g(c9467h.m12085b(c13113q), new C2115b(14, c9467h, c9462cM21373a));
        } catch (Throwable th2) {
            th2.printStackTrace();
            AbstractC7563a.m16099a(th2);
        }
    }
}
