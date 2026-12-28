package androidx.compose.foundation;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import p079d0.InterfaceC3656l0;
import p134f0.C4462i;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p450t0.C9654l;
import p450t0.C9663o;

/* JADX INFO: renamed from: androidx.compose.foundation.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0283b extends AbstractC6406k implements Function3 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC3656l0 f1244b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f1245c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Function0 f1246d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0283b(InterfaceC3656l0 interfaceC3656l0, boolean z9, Function0 function0) {
        super(3);
        this.f1244b = interfaceC3656l0;
        this.f1245c = z9;
        this.f1246d = function0;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C9663o c9663o = (C9663o) obj2;
        ((Number) obj3).intValue();
        c9663o.m18843Q(-1525724089);
        Object objM18834G = c9663o.m18834G();
        if (objM18834G == C9654l.f39858a) {
            objM18834G = new C4462i();
            c9663o.m18852Z(objM18834G);
        }
        C4462i c4462i = (C4462i) objM18834G;
        InterfaceC4519l interfaceC4519lMo11932d = AbstractC0285d.m739a(C4516i.f22167a, c4462i, this.f1244b).mo11932d(new ClickableElement(c4462i, null, this.f1245c, this.f1246d));
        c9663o.m18871p(false);
        return interfaceC4519lMo11932d;
    }
}
