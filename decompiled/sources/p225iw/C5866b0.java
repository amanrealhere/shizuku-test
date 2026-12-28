package p225iw;

import java.util.Collection;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7331n;
import p432rv.InterfaceC9196f;
import p490ux.InterfaceC10478a;
import p534wx.AbstractC11564l;

/* JADX INFO: renamed from: iw.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5866b0 implements InterfaceC10478a {

    /* JADX INFO: renamed from: a */
    public static final C5866b0 f26385a = new C5866b0();

    @Override // p490ux.InterfaceC10478a
    /* JADX INFO: renamed from: f */
    public final Iterable mo2936f(Object obj) {
        int i11 = C5870d0.f26394p;
        Collection collectionMo15193g = ((InterfaceC9196f) obj).mo13451s().mo15193g();
        AbstractC6405j.m14277e(collectionMo15193g, "getSupertypes(...)");
        return new C7331n(3, AbstractC11564l.m20818k(AbstractC7332o.m15765x(collectionMo15193g), C5880l.f26439f));
    }
}
