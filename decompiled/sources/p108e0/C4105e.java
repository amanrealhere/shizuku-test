package p108e0;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p081d2.AbstractC3787q0;
import p450t0.C9620a2;
import p450t0.C9629d;
import p450t0.InterfaceC9631d1;
import p517w1.C10909n;

/* JADX INFO: renamed from: e0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C4105e extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C4105e f21035c;

    /* JADX INFO: renamed from: d */
    public static final C4105e f21036d;

    /* JADX INFO: renamed from: e */
    public static final C4105e f21037e;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f21038b;

    static {
        int i11 = 1;
        f21035c = new C4105e(i11, 0);
        f21036d = new C4105e(i11, 1);
        f21037e = new C4105e(i11, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4105e(int i11, int i12) {
        super(i11);
        this.f21038b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f21038b) {
            case 0:
                InterfaceC9631d1 interfaceC9631d1 = (InterfaceC9631d1) obj;
                C9620a2 c9620a2 = AbstractC3787q0.f20152b;
                interfaceC9631d1.getClass();
                if (((Context) C9629d.m18749G(interfaceC9631d1, c9620a2)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return AbstractC4111g.f21060b;
                }
                InterfaceC4102d.f21022a.getClass();
                return C4099c.f21016c;
            case 1:
                return Boolean.TRUE;
            default:
                return Boolean.valueOf(!(((C10909n) obj).f43478i == 2));
        }
    }
}
