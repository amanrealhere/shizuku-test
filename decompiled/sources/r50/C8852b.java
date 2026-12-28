package r50;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import kotlin.Unit;
import p359ow.C8056e;
import p504vm.C10762a;
import p513vy.AbstractC10860e0;
import p513vy.AbstractC10866h0;
import t50.InterfaceC9745w;

/* JADX INFO: renamed from: r50.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8852b extends AbstractC8868j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36936a;

    public /* synthetic */ C8852b(int i11) {
        this.f36936a = i11;
    }

    @Override // r50.AbstractC8868j
    /* JADX INFO: renamed from: a */
    public InterfaceC8870k mo18135a(Type type) {
        switch (this.f36936a) {
            case 0:
                if (AbstractC10860e0.class.isAssignableFrom(AbstractC8887s0.m18161h(type))) {
                    return C8850a.f36927d;
                }
                return null;
            default:
                return super.mo18135a(type);
        }
    }

    @Override // r50.AbstractC8868j
    /* JADX INFO: renamed from: b */
    public final InterfaceC8870k mo18136b(Type type, Annotation[] annotationArr, C10762a c10762a) {
        switch (this.f36936a) {
            case 0:
                if (type == AbstractC10866h0.class) {
                    return AbstractC8887s0.m18165l(annotationArr, InterfaceC9745w.class) ? C8850a.f36928e : C8850a.f36926c;
                }
                if (type == Void.class) {
                    return C8850a.f36930s;
                }
                if (AbstractC8887s0.f37038b && type == Unit.class) {
                    return C8850a.f36929f;
                }
                return null;
            default:
                if (AbstractC8887s0.m18161h(type) != Optional.class) {
                    return null;
                }
                return new C8056e(8, c10762a.m20099N(AbstractC8887s0.m18160g(0, (ParameterizedType) type), annotationArr));
        }
    }
}
