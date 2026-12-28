package lv;

import at.C0776a;
import kotlin.Unit;
import kotlin.reflect.KProperty;
import p224iv.InterfaceC5846j;

/* JADX INFO: renamed from: lv.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6929n0 extends AbstractC6936p1 implements InterfaceC5846j {

    /* JADX INFO: renamed from: Q */
    public final C6932o0 f29952Q;

    public C6929n0(C6932o0 c6932o0) {
        this.f29952Q = c6932o0;
    }

    @Override // p224iv.InterfaceC5851o
    public final KProperty getProperty() {
        return this.f29952Q;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws C0776a {
        ((C6929n0) this.f29952Q.f29958i2.getValue()).call(obj, obj2);
        return Unit.f28134a;
    }

    @Override // lv.AbstractC6924l1
    /* JADX INFO: renamed from: v */
    public final AbstractC6939q1 mo15058v() {
        return this.f29952Q;
    }
}
