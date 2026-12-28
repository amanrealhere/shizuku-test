package p295lx;

import kotlin.jvm.internal.AbstractC6405j;
import p360ox.InterfaceC8062d;
import p360ox.InterfaceC8063e;

/* JADX INFO: renamed from: lx.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6997k0 extends AbstractC6979c {

    /* JADX INFO: renamed from: b */
    public static final C6997k0 f30079b = new C6997k0(0);

    /* JADX INFO: renamed from: c */
    public static final C6997k0 f30080c = new C6997k0(1);

    /* JADX INFO: renamed from: d */
    public static final C6997k0 f30081d = new C6997k0(2);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30082a;

    public /* synthetic */ C6997k0(int i11) {
        this.f30082a = i11;
    }

    @Override // p295lx.AbstractC6979c
    /* JADX INFO: renamed from: E */
    public final InterfaceC8063e mo15165E(C6999l0 state, InterfaceC8062d type) {
        switch (this.f30082a) {
            case 0:
                AbstractC6405j.m14278f(state, "state");
                AbstractC6405j.m14278f(type, "type");
                return state.f30086c.mo15823P(type);
            case 1:
                AbstractC6405j.m14278f(state, "state");
                AbstractC6405j.m14278f(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            default:
                AbstractC6405j.m14278f(state, "state");
                AbstractC6405j.m14278f(type, "type");
                return state.f30086c.mo15863p0(type);
        }
    }
}
