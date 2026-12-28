package p455t6;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11843p9;

/* JADX INFO: renamed from: t6.i */
/* JADX INFO: loaded from: classes.dex */
public final class C9756i extends AbstractC11843p9 {

    /* JADX INFO: renamed from: a */
    public final Object f40122a;

    /* JADX INFO: renamed from: b */
    public final EnumC9757j f40123b;

    /* JADX INFO: renamed from: c */
    public final C9748a f40124c;

    public C9756i(Object value, EnumC9757j enumC9757j, C9748a c9748a) {
        AbstractC6405j.m14278f(value, "value");
        this.f40122a = value;
        this.f40123b = enumC9757j;
        this.f40124c = c9748a;
    }

    @Override // p545x9.AbstractC11843p9
    /* JADX INFO: renamed from: a */
    public final Object mo19003a() {
        return this.f40122a;
    }

    @Override // p545x9.AbstractC11843p9
    /* JADX INFO: renamed from: c */
    public final AbstractC11843p9 mo19004c(String str, Function1 function1) {
        Object obj = this.f40122a;
        return ((Boolean) function1.invoke(obj)).booleanValue() ? this : new C9755h(obj, str, this.f40124c, this.f40123b);
    }
}
