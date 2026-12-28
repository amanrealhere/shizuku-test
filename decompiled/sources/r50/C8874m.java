package r50;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import q00.C8473c;

/* JADX INFO: renamed from: r50.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C8874m extends AbstractC8858e {

    /* JADX INFO: renamed from: a */
    public final Executor f36980a;

    public C8874m(Executor executor) {
        this.f36980a = executor;
    }

    @Override // r50.AbstractC8858e
    /* JADX INFO: renamed from: a */
    public final InterfaceC8860f mo18139a(Type type, Annotation[] annotationArr) {
        if (AbstractC8887s0.m18161h(type) != InterfaceC8856d.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new C8473c(12, AbstractC8887s0.m18160g(0, (ParameterizedType) type), AbstractC8887s0.m18165l(annotationArr, InterfaceC8883q0.class) ? null : this.f36980a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
