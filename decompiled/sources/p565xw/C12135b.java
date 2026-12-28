package p565xw;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9209l;

/* JADX INFO: renamed from: xw.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12135b implements Function2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9184b f46070a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9184b f46071b;

    public C12135b(InterfaceC9184b interfaceC9184b, InterfaceC9184b interfaceC9184b2) {
        this.f46070a = interfaceC9184b;
        this.f46071b = interfaceC9184b2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(AbstractC6405j.m14274b((InterfaceC9209l) obj, this.f46070a) && AbstractC6405j.m14274b((InterfaceC9209l) obj2, this.f46071b));
    }
}
