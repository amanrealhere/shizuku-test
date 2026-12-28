package r50;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import p334o2.C7783n;
import p359ow.C8055d;

/* JADX INFO: renamed from: r50.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C8866i extends AbstractC8858e {
    @Override // r50.AbstractC8858e
    /* JADX INFO: renamed from: a */
    public final InterfaceC8860f mo18139a(Type type, Annotation[] annotationArr) {
        if (AbstractC8887s0.m18161h(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeM18160g = AbstractC8887s0.m18160g(0, (ParameterizedType) type);
        if (AbstractC8887s0.m18161h(typeM18160g) != C8879o0.class) {
            return new C8055d(typeM18160g);
        }
        if (typeM18160g instanceof ParameterizedType) {
            return new C7783n(AbstractC8887s0.m18160g(0, (ParameterizedType) typeM18160g));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
