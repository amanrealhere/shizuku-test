package lv;

import kotlin.jvm.functions.Function2;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: lv.i1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6912i1 extends AbstractC6930n1 implements Function2 {

    /* JADX INFO: renamed from: Q */
    public final C6916j1 f29923Q;

    public C6912i1(C6916j1 c6916j1) {
        this.f29923Q = c6916j1;
    }

    @Override // p224iv.InterfaceC5851o
    public final KProperty getProperty() {
        return this.f29923Q;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C6912i1) this.f29923Q.f29928V1.getValue()).call(obj, obj2);
    }

    @Override // lv.AbstractC6924l1
    /* JADX INFO: renamed from: v */
    public final AbstractC6939q1 mo15058v() {
        return this.f29923Q;
    }
}
