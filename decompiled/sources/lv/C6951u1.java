package lv;

import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p564xv.AbstractC12109d;

/* JADX INFO: renamed from: lv.u1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6951u1 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30004a;

    /* JADX INFO: renamed from: b */
    public final C6960x1 f30005b;

    public /* synthetic */ C6951u1(C6960x1 c6960x1, int i11) {
        this.f30004a = i11;
        this.f30005b = c6960x1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f30004a) {
            case 0:
                C6960x1 c6960x1 = this.f30005b;
                return c6960x1.m15112f(c6960x1.f30029a);
            default:
                C6889c2 c6889c2 = this.f30005b.f30031c;
                Type type = c6889c2 != null ? (Type) c6889c2.invoke() : null;
                AbstractC6405j.m14275c(type);
                return AbstractC12109d.m21544c(type);
        }
    }
}
