package p003a2;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p450t0.C9663o;

/* JADX INFO: renamed from: a2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0028g extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public static final C0028g f80b = new C0028g(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C9663o c9663o = (C9663o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        }
        return Unit.f28134a;
    }
}
