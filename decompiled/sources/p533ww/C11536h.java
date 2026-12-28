package p533ww;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7022x;
import p295lx.EnumC6981c1;

/* JADX INFO: renamed from: ww.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C11536h implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44590a;

    /* JADX INFO: renamed from: b */
    public final C11539k f44591b;

    public /* synthetic */ C11536h(C11539k c11539k, int i11) {
        this.f44590a = i11;
        this.f44591b = c11539k;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f44590a) {
            case 0:
                AbstractC7007p0 it = (AbstractC7007p0) obj;
                AbstractC6405j.m14278f(it, "it");
                if (it.mo15191c()) {
                    return "*";
                }
                AbstractC7022x abstractC7022xMo15190b = it.mo15190b();
                AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
                String strM20766X = this.f44591b.m20766X(abstractC7022xMo15190b);
                if (it.mo15189a() == EnumC6981c1.INVARIANT) {
                    return strM20766X;
                }
                return it.mo15189a() + ' ' + strM20766X;
            default:
                AbstractC7022x abstractC7022x = (AbstractC7022x) obj;
                AbstractC6405j.m14275c(abstractC7022x);
                return this.f44591b.m20766X(abstractC7022x);
        }
    }
}
