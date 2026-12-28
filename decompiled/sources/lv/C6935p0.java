package lv;

import at.C0776a;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: lv.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6935p0 extends AbstractC6936p1 implements Function3 {

    /* JADX INFO: renamed from: Q */
    public final C6938q0 f29967Q;

    public C6935p0(C6938q0 c6938q0) {
        this.f29967Q = c6938q0;
    }

    @Override // p224iv.InterfaceC5851o
    public final KProperty getProperty() {
        return this.f29967Q;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws C0776a {
        ((C6935p0) this.f29967Q.f29973i2.getValue()).call(obj, obj2, obj3);
        return Unit.f28134a;
    }

    @Override // lv.AbstractC6924l1
    /* JADX INFO: renamed from: v */
    public final AbstractC6939q1 mo15058v() {
        return this.f29967Q;
    }
}
