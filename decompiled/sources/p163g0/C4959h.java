package p163g0;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p494v2.EnumC10649j;

/* JADX INFO: renamed from: g0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C4959h extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public static final C4959h f23485b = new C4959h(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(Math.round((1 + (((EnumC10649j) obj2) != EnumC10649j.Ltr ? (-1.0f) * (-1) : -1.0f)) * (((Number) obj).intValue() / 2.0f)));
    }
}
