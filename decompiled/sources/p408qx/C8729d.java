package p408qx;

import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC7003n0;
import p295lx.AbstractC7007p0;
import p295lx.C6989g0;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p596yw.InterfaceC12894b;

/* JADX INFO: renamed from: qx.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C8729d extends AbstractC7003n0 {
    @Override // p295lx.AbstractC7003n0
    /* JADX INFO: renamed from: g */
    public final AbstractC7007p0 mo15199g(InterfaceC7001m0 key) {
        AbstractC6405j.m14278f(key, "key");
        InterfaceC12894b interfaceC12894b = key instanceof InterfaceC12894b ? (InterfaceC12894b) key : null;
        if (interfaceC12894b == null) {
            return null;
        }
        if (interfaceC12894b.mo15936a().mo15191c()) {
            return new C6989g0(interfaceC12894b.mo15936a().mo15190b(), EnumC6981c1.OUT_VARIANCE);
        }
        return interfaceC12894b.mo15936a();
    }
}
