package p295lx;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p358ov.AbstractC8046p;
import p489uw.C10470c;

/* JADX INFO: renamed from: lx.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C7018v implements Function1 {

    /* JADX INFO: renamed from: b */
    public static final C7018v f30112b = new C7018v(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30113a;

    public /* synthetic */ C7018v(int i11) {
        this.f30113a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f30113a) {
            case 0:
                AbstractC7022x it = (AbstractC7022x) obj;
                AbstractC6405j.m14278f(it, "it");
                return it.toString();
            default:
                C10470c c10470c = (C10470c) obj;
                if (c10470c != null) {
                    return Boolean.valueOf(!c10470c.equals(AbstractC8046p.f34086y));
                }
                throw new IllegalArgumentException("Argument for @NotNull parameter 'name' of kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1.invoke must not be null");
        }
    }
}
