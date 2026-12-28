package lv;

import kotlin.reflect.KProperty;
import p224iv.InterfaceC5853q;

/* JADX INFO: renamed from: lv.c1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6888c1 extends AbstractC6930n1 implements InterfaceC5853q {

    /* JADX INFO: renamed from: Q */
    public final C6892d1 f29891Q;

    public C6888c1(C6892d1 c6892d1) {
        this.f29891Q = c6892d1;
    }

    @Override // p224iv.InterfaceC5851o
    public final KProperty getProperty() {
        return this.f29891Q;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f29891Q.get();
    }

    @Override // lv.AbstractC6924l1
    /* JADX INFO: renamed from: v */
    public final AbstractC6939q1 mo15058v() {
        return this.f29891Q;
    }
}
