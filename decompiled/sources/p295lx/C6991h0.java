package p295lx;

import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9224s0;

/* JADX INFO: renamed from: lx.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6991h0 extends AbstractC7003n0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f30070c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f30071d;

    public /* synthetic */ C6991h0(int i11, Object obj) {
        this.f30070c = i11;
        this.f30071d = obj;
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: a */
    public boolean mo15197a() {
        switch (this.f30070c) {
            case 1:
                return false;
            default:
                return super.mo15197a();
        }
    }

    @Override // p295lx.AbstractC7013s0
    /* JADX INFO: renamed from: e */
    public boolean mo15198e() {
        switch (this.f30070c) {
            case 1:
                return ((Map) this.f30071d).isEmpty();
            default:
                return super.mo15198e();
        }
    }

    @Override // p295lx.AbstractC7003n0
    /* JADX INFO: renamed from: g */
    public final AbstractC7007p0 mo15199g(InterfaceC7001m0 key) {
        switch (this.f30070c) {
            case 0:
                AbstractC6405j.m14278f(key, "key");
                if (!((ArrayList) this.f30071d).contains(key)) {
                    return null;
                }
                InterfaceC9203i interfaceC9203iMo13435f = key.mo13435f();
                AbstractC6405j.m14276d(interfaceC9203iMo13435f, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
                return AbstractC7027z0.m15235j((InterfaceC9224s0) interfaceC9203iMo13435f);
            default:
                AbstractC6405j.m14278f(key, "key");
                return (AbstractC7007p0) ((Map) this.f30071d).get(key);
        }
    }
}
