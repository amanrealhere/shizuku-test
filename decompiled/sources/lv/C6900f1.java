package lv;

import kotlin.reflect.KProperty;
import p224iv.InterfaceC5855s;

/* JADX INFO: renamed from: lv.f1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6900f1 extends AbstractC6930n1 implements InterfaceC5855s {

    /* JADX INFO: renamed from: Q */
    public final C6904g1 f29911Q;

    public C6900f1(C6904g1 c6904g1) {
        this.f29911Q = c6904g1;
    }

    @Override // p224iv.InterfaceC5851o
    public final KProperty getProperty() {
        return this.f29911Q;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return this.f29911Q.get(obj);
    }

    @Override // lv.AbstractC6924l1
    /* JADX INFO: renamed from: v */
    public final AbstractC6939q1 mo15058v() {
        return this.f29911Q;
    }
}
