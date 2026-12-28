package p042c2;

import p255k1.InterfaceC6264k;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: c2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1429g implements InterfaceC6264k {

    /* JADX INFO: renamed from: a */
    public static final C1429g f5723a = new C1429g();

    /* JADX INFO: renamed from: b */
    public static Boolean f5724b;

    @Override // p255k1.InterfaceC6264k
    /* JADX INFO: renamed from: a */
    public final boolean mo3140a() {
        Boolean bool = f5724b;
        if (bool != null) {
            return bool.booleanValue();
        }
        AbstractC12687ve.m22204c("canFocus is read before it is written");
        throw null;
    }

    @Override // p255k1.InterfaceC6264k
    /* JADX INFO: renamed from: b */
    public final void mo3141b(boolean z9) {
        f5724b = Boolean.valueOf(z9);
    }
}
