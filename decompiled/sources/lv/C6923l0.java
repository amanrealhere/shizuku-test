package lv;

import at.C0776a;
import kotlin.Unit;
import kotlin.reflect.KProperty;
import p224iv.InterfaceC5844h;

/* JADX INFO: renamed from: lv.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6923l0 extends AbstractC6936p1 implements InterfaceC5844h {

    /* JADX INFO: renamed from: Q */
    public final C6926m0 f29945Q;

    public C6923l0(C6926m0 c6926m0) {
        this.f29945Q = c6926m0;
    }

    @Override // p224iv.InterfaceC5851o
    public final KProperty getProperty() {
        return this.f29945Q;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws C0776a {
        ((C6923l0) this.f29945Q.f29948i2.getValue()).call(obj);
        return Unit.f28134a;
    }

    @Override // lv.AbstractC6924l1
    /* JADX INFO: renamed from: v */
    public final AbstractC6939q1 mo15058v() {
        return this.f29945Q;
    }
}
