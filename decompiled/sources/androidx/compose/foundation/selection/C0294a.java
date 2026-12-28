package androidx.compose.foundation.selection;

import androidx.compose.foundation.AbstractC0285d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import p079d0.InterfaceC3656l0;
import p134f0.C4462i;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p208i2.C5609f;
import p450t0.C9654l;
import p450t0.C9663o;

/* JADX INFO: renamed from: androidx.compose.foundation.selection.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0294a extends AbstractC6406k implements Function3 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC3656l0 f1325b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f1326c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f1327d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5609f f1328e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Function0 f1329f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0294a(InterfaceC3656l0 interfaceC3656l0, boolean z9, boolean z11, C5609f c5609f, Function0 function0) {
        super(3);
        this.f1325b = interfaceC3656l0;
        this.f1326c = z9;
        this.f1327d = z11;
        this.f1328e = c5609f;
        this.f1329f = function0;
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
        InterfaceC4519l interfaceC4519lMo11932d = AbstractC0285d.m739a(C4516i.f22167a, c4462i, this.f1325b).mo11932d(new SelectableElement(this.f1326c, c4462i, null, this.f1327d, this.f1328e, this.f1329f));
        c9663o.m18871p(false);
        return interfaceC4519lMo11932d;
    }
}
