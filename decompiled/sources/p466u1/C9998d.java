package p466u1;

import android.view.KeyEvent;
import p081d2.C3766l;
import p135f1.AbstractC4518k;

/* JADX INFO: renamed from: u1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C9998d extends AbstractC4518k implements InterfaceC9997c {

    /* JADX INFO: renamed from: Z */
    public C3766l f40906Z;

    @Override // p466u1.InterfaceC9997c
    /* JADX INFO: renamed from: f */
    public final boolean mo10893f(KeyEvent keyEvent) {
        return false;
    }

    @Override // p466u1.InterfaceC9997c
    /* JADX INFO: renamed from: q */
    public final boolean mo10894q(KeyEvent keyEvent) {
        C3766l c3766l = this.f40906Z;
        if (c3766l != null) {
            return ((Boolean) c3766l.invoke(new C9996b(keyEvent))).booleanValue();
        }
        return false;
    }
}
