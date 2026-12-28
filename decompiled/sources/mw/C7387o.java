package mw;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p038bx.AbstractC1226e;
import p250jw.C6207i;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC7022x;
import p406qv.C8708d;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9203i;
import p488uv.C10462u;
import p489uw.C10470c;
import p489uw.C10473f;

/* JADX INFO: renamed from: mw.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C7387o implements Function1 {

    /* JADX INFO: renamed from: b */
    public static final C7387o f31002b = new C7387o(0);

    /* JADX INFO: renamed from: c */
    public static final C7387o f31003c = new C7387o(1);

    /* JADX INFO: renamed from: d */
    public static final C7387o f31004d = new C7387o(2);

    /* JADX INFO: renamed from: e */
    public static final C7387o f31005e = new C7387o(3);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31006a;

    public /* synthetic */ C7387o(int i11) {
        this.f31006a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f31006a) {
            case 0:
                InterfaceC9190d it = (InterfaceC9190d) obj;
                AbstractC6405j.m14278f(it, "it");
                C10462u c10462uMo16236c0 = it.mo16236c0();
                AbstractC6405j.m14275c(c10462uMo16236c0);
                return c10462uMo16236c0.getType();
            case 1:
                InterfaceC9190d it2 = (InterfaceC9190d) obj;
                AbstractC6405j.m14278f(it2, "it");
                AbstractC7022x returnType = it2.getReturnType();
                AbstractC6405j.m14275c(returnType);
                return returnType;
            case 2:
                AbstractC6978b1 it3 = (AbstractC6978b1) obj;
                AbstractC6405j.m14278f(it3, "it");
                return Boolean.valueOf(it3 instanceof C6207i);
            case 3:
                InterfaceC9203i interfaceC9203iMo13435f = ((AbstractC6978b1) obj).mo15168i0().mo13435f();
                if (interfaceC9203iMo13435f == null) {
                    return Boolean.FALSE;
                }
                C10473f name = interfaceC9203iMo13435f.getName();
                C10470c c10470c = C8708d.f36543f;
                return Boolean.valueOf(AbstractC6405j.m14274b(name, c10470c.f41884a.m19768g()) && AbstractC6405j.m14274b(AbstractC1226e.m2942c(interfaceC9203iMo13435f), c10470c));
            default:
                C7388p function = (C7388p) obj;
                AbstractC6405j.m14278f(function, "$this$function");
                String strConcat = "java/util/".concat("Spliterator");
                C7377e c7377e = AbstractC7385m.f30995b;
                function.m15807c(strConcat, c7377e, c7377e);
                return Unit.f28134a;
        }
    }
}
