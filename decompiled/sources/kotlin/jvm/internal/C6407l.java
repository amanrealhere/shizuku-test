package kotlin.jvm.internal;

import lv.AbstractC6949u;
import p224iv.InterfaceC5834c;
import p224iv.InterfaceC5846j;
import p224iv.InterfaceC5847k;
import p224iv.InterfaceC5855s;

/* JADX INFO: renamed from: kotlin.jvm.internal.l */
/* JADX INFO: loaded from: classes2.dex */
public class C6407l extends AbstractC6408m implements InterfaceC5847k {
    public C6407l(Class cls, String str, String str2, int i11) {
        super(AbstractC6398c.NO_RECEIVER, cls, str, str2, i11);
    }

    @Override // kotlin.jvm.internal.AbstractC6398c
    public final InterfaceC5834c computeReflected() {
        return AbstractC6416u.f28156a.mo14290e(this);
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
        return ((InterfaceC5847k) getReflected()).mo11109b();
    }

    @Override // p224iv.InterfaceC5848l
    /* JADX INFO: renamed from: c */
    public final InterfaceC5846j mo11110c() {
        return ((InterfaceC5847k) getReflected()).mo11110c();
    }
}
