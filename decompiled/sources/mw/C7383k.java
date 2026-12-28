package mw;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: mw.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C7383k implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30989a;

    /* JADX INFO: renamed from: b */
    public final String f30990b;

    /* JADX INFO: renamed from: c */
    public final String f30991c;

    public /* synthetic */ C7383k(String str, String str2, int i11) {
        this.f30989a = i11;
        this.f30990b = str;
        this.f30991c = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C7388p function = (C7388p) obj;
        switch (this.f30989a) {
            case 0:
                AbstractC6405j.m14278f(function, "$this$function");
                C7377e c7377e = AbstractC7385m.f30995b;
                String str = this.f30990b;
                function.m15805a(str, c7377e);
                C7377e c7377e2 = AbstractC7385m.f30994a;
                function.m15805a(this.f30991c, c7377e, c7377e, c7377e2, c7377e2);
                function.m15807c(str, c7377e2);
                break;
            case 1:
                AbstractC6405j.m14278f(function, "$this$function");
                C7377e c7377e3 = AbstractC7385m.f30995b;
                String str2 = this.f30990b;
                function.m15805a(str2, c7377e3);
                function.m15805a(this.f30991c, c7377e3, c7377e3, c7377e3);
                function.m15807c(str2, c7377e3);
                break;
            case 2:
                AbstractC6405j.m14278f(function, "$this$function");
                C7377e c7377e4 = AbstractC7385m.f30995b;
                String str3 = this.f30990b;
                function.m15805a(str3, c7377e4);
                C7377e c7377e5 = AbstractC7385m.f30996c;
                C7377e c7377e6 = AbstractC7385m.f30994a;
                function.m15805a(this.f30991c, c7377e4, c7377e4, c7377e5, c7377e6);
                function.m15807c(str3, c7377e6);
                break;
            case 3:
                AbstractC6405j.m14278f(function, "$this$function");
                C7377e c7377e7 = AbstractC7385m.f30995b;
                String str4 = this.f30990b;
                function.m15805a(str4, c7377e7);
                C7377e c7377e8 = AbstractC7385m.f30996c;
                function.m15805a(str4, c7377e8);
                C7377e c7377e9 = AbstractC7385m.f30994a;
                function.m15805a(this.f30991c, c7377e7, c7377e8, c7377e8, c7377e9);
                function.m15807c(str4, c7377e9);
                break;
            case 4:
                AbstractC6405j.m14278f(function, "$this$function");
                C7377e c7377e10 = AbstractC7385m.f30996c;
                function.m15805a(this.f30990b, c7377e10);
                function.m15807c(this.f30991c, AbstractC7385m.f30995b, c7377e10);
                break;
            default:
                AbstractC6405j.m14278f(function, "$this$function");
                function.m15805a(this.f30990b, AbstractC7385m.f30994a);
                function.m15807c(this.f30991c, AbstractC7385m.f30995b, AbstractC7385m.f30996c);
                break;
        }
        return Unit.f28134a;
    }
}
