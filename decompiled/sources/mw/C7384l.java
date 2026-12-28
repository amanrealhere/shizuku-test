package mw;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: mw.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C7384l implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30992a;

    /* JADX INFO: renamed from: b */
    public final String f30993b;

    public /* synthetic */ C7384l(String str, int i11) {
        this.f30992a = i11;
        this.f30993b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C7388p function = (C7388p) obj;
        switch (this.f30992a) {
            case 0:
                AbstractC6405j.m14278f(function, "$this$function");
                function.m15807c(this.f30993b, AbstractC7385m.f30995b);
                break;
            case 1:
                AbstractC6405j.m14278f(function, "$this$function");
                C7377e c7377e = AbstractC7385m.f30995b;
                function.m15807c(this.f30993b, c7377e, c7377e);
                break;
            case 2:
                AbstractC6405j.m14278f(function, "$this$function");
                C7377e c7377e2 = AbstractC7385m.f30995b;
                function.m15805a(this.f30993b, c7377e2, c7377e2);
                break;
            case 3:
                AbstractC6405j.m14278f(function, "$this$function");
                function.m15805a(this.f30993b, AbstractC7385m.f30995b);
                break;
            case 4:
                AbstractC6405j.m14278f(function, "$this$function");
                function.m15805a(this.f30993b, AbstractC7385m.f30995b);
                break;
            case 5:
                AbstractC6405j.m14278f(function, "$this$function");
                function.m15807c(this.f30993b, AbstractC7385m.f30995b);
                break;
            default:
                AbstractC6405j.m14278f(function, "$this$function");
                function.m15807c(this.f30993b, AbstractC7385m.f30995b);
                break;
        }
        return Unit.f28134a;
    }
}
