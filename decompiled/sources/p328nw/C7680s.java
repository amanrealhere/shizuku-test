package p328nw;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: nw.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C7680s implements Function1 {

    /* JADX INFO: renamed from: a */
    public static final C7680s f32142a = new C7680s();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        AbstractC6405j.m14278f(it, "it");
        return it.length() > 1 ? AbstractC0073a.m155g(';', "L", it) : it;
    }
}
