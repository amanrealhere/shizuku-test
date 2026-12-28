package p225iw;

import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KProperty;
import p130ex.InterfaceC4354o;
import p295lx.AbstractC7022x;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p488uv.C10444k0;
import p564xv.AbstractC12130w;

/* JADX INFO: renamed from: iw.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5880l implements Function1 {

    /* JADX INFO: renamed from: b */
    public static final C5880l f26435b = new C5880l(0);

    /* JADX INFO: renamed from: c */
    public static final C5880l f26436c = new C5880l(1);

    /* JADX INFO: renamed from: d */
    public static final C5880l f26437d = new C5880l(2);

    /* JADX INFO: renamed from: e */
    public static final C5880l f26438e = new C5880l(3);

    /* JADX INFO: renamed from: f */
    public static final C5880l f26439f = new C5880l(4);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26440a;

    public /* synthetic */ C5880l(int i11) {
        this.f26440a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f26440a) {
            case 0:
                AbstractC12130w it = (AbstractC12130w) obj;
                int i11 = C5882n.f26443v;
                AbstractC6405j.m14278f(it, "it");
                return Boolean.valueOf(!Modifier.isStatic(it.mo21539b().getModifiers()));
            case 1:
                C10444k0 selectMostSpecificInEachOverridableGroup = (C10444k0) obj;
                KProperty[] kPropertyArr = AbstractC5864a0.f26372m;
                AbstractC6405j.m14278f(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
                return selectMostSpecificInEachOverridableGroup;
            case 2:
                AbstractC12130w it2 = (AbstractC12130w) obj;
                int i12 = C5870d0.f26394p;
                AbstractC6405j.m14278f(it2, "it");
                return Boolean.valueOf(Modifier.isStatic(it2.mo21539b().getModifiers()));
            case 3:
                InterfaceC4354o it3 = (InterfaceC4354o) obj;
                int i13 = C5870d0.f26394p;
                AbstractC6405j.m14278f(it3, "it");
                return it3.mo11800g();
            default:
                int i14 = C5870d0.f26394p;
                InterfaceC9203i interfaceC9203iMo13435f = ((AbstractC7022x) obj).mo15168i0().mo13435f();
                if (interfaceC9203iMo13435f instanceof InterfaceC9196f) {
                    return (InterfaceC9196f) interfaceC9203iMo13435f;
                }
                return null;
        }
    }
}
