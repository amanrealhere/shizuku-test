package p564xv;

import java.lang.reflect.Member;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xv.j */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12117j extends AbstractC6403h implements Function1 {

    /* JADX INFO: renamed from: a */
    public static final C12117j f46053a = new C12117j(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Member p3 = (Member) obj;
        AbstractC6405j.m14278f(p3, "p0");
        return Boolean.valueOf(p3.isSynthetic());
    }
}
