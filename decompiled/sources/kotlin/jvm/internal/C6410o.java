package kotlin.jvm.internal;

import lv.AbstractC6949u;
import p224iv.InterfaceC5834c;
import p224iv.InterfaceC5855s;
import p224iv.InterfaceC5856t;

/* JADX INFO: renamed from: kotlin.jvm.internal.o */
/* JADX INFO: loaded from: classes2.dex */
public class C6410o extends AbstractC6411p implements InterfaceC5856t {
    public C6410o(Class cls, String str, String str2, int i11) {
        super(AbstractC6398c.NO_RECEIVER, cls, str, str2, i11);
    }

    @Override // kotlin.jvm.internal.AbstractC6398c
    public final InterfaceC5834c computeReflected() {
        return AbstractC6416u.f28156a.mo14292g(this);
    }

    public Object get(Object obj) {
        return ((AbstractC6949u) mo11109b()).call(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }

    @Override // kotlin.reflect.KProperty
    /* JADX INFO: renamed from: b */
    public final InterfaceC5855s mo11109b() {
        return ((InterfaceC5856t) getReflected()).mo11109b();
    }
}
