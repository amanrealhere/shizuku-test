package r50;

import java.io.IOException;
import java.lang.reflect.Method;
import p513vy.AbstractC10860e0;

/* JADX INFO: renamed from: r50.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C8894z extends AbstractC8887s0 {

    /* JADX INFO: renamed from: d */
    public final Method f37059d;

    /* JADX INFO: renamed from: e */
    public final int f37060e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC8870k f37061f;

    public C8894z(Method method, int i11, InterfaceC8870k interfaceC8870k) {
        this.f37059d = method;
        this.f37060e = i11;
        this.f37061f = interfaceC8870k;
    }

    @Override // r50.AbstractC8887s0
    /* JADX INFO: renamed from: a */
    public final void mo18134a(C8873l0 c8873l0, Object obj) {
        int i11 = this.f37060e;
        Method method = this.f37059d;
        if (obj == null) {
            throw AbstractC8887s0.m18167n(method, i11, "Body parameter value must not be null.", new Object[0]);
        }
        try {
            c8873l0.f36979k = (AbstractC10860e0) this.f37061f.mo17158n(obj);
        } catch (IOException e2) {
            throw AbstractC8887s0.m18168o(method, e2, i11, "Unable to convert " + obj + " to RequestBody", new Object[0]);
        }
    }
}
