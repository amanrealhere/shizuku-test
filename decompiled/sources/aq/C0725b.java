package aq;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p041c1.C1317b;
import p041c1.InterfaceC1328m;

/* JADX INFO: renamed from: aq.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C0725b implements InterfaceC1328m {

    /* JADX INFO: renamed from: a */
    public final Function2 f3516a;

    /* JADX INFO: renamed from: b */
    public final Function1 f3517b;

    public C0725b(Function1 parser, Function2 emit) {
        AbstractC6405j.m14278f(parser, "parser");
        AbstractC6405j.m14278f(emit, "emit");
        this.f3517b = parser;
        this.f3516a = emit;
    }

    @Override // p041c1.InterfaceC1328m
    /* JADX INFO: renamed from: a */
    public Object mo2212a(Object obj) {
        return this.f3517b.invoke(obj);
    }

    @Override // p041c1.InterfaceC1328m
    /* JADX INFO: renamed from: b */
    public Object mo2213b(C1317b c1317b, Object obj) {
        return this.f3516a.invoke(c1317b, obj);
    }

    public C0725b(Function2 function2, Function1 function1) {
        this.f3516a = function2;
        this.f3517b = function1;
    }
}
