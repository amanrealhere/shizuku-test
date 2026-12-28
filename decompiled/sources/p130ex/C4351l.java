package p130ex;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p432rv.InterfaceC9184b;
import p432rv.InterfaceC9212m0;
import p488uv.C10444k0;
import p489uw.C10473f;

/* JADX INFO: renamed from: ex.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C4351l implements Function1 {

    /* JADX INFO: renamed from: b */
    public static final C4351l f21714b = new C4351l(0);

    /* JADX INFO: renamed from: c */
    public static final C4351l f21715c = new C4351l(1);

    /* JADX INFO: renamed from: d */
    public static final C4351l f21716d = new C4351l(2);

    /* JADX INFO: renamed from: e */
    public static final C4351l f21717e = new C4351l(3);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21718a;

    public /* synthetic */ C4351l(int i11) {
        this.f21718a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f21718a) {
            case 0:
                C10473f it = (C10473f) obj;
                AbstractC6405j.m14278f(it, "it");
                return Boolean.TRUE;
            case 1:
                C10444k0 selectMostSpecificInEachOverridableGroup = (C10444k0) obj;
                AbstractC6405j.m14278f(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
                return selectMostSpecificInEachOverridableGroup;
            case 2:
                InterfaceC9212m0 selectMostSpecificInEachOverridableGroup2 = (InterfaceC9212m0) obj;
                AbstractC6405j.m14278f(selectMostSpecificInEachOverridableGroup2, "$this$selectMostSpecificInEachOverridableGroup");
                return selectMostSpecificInEachOverridableGroup2;
            default:
                InterfaceC9184b selectMostSpecificInEachOverridableGroup3 = (InterfaceC9184b) obj;
                AbstractC6405j.m14278f(selectMostSpecificInEachOverridableGroup3, "$this$selectMostSpecificInEachOverridableGroup");
                return selectMostSpecificInEachOverridableGroup3;
        }
    }
}
