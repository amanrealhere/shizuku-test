package androidx.compose.foundation;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import p079d0.C3642f1;
import p108e0.EnumC4118i0;
import p135f1.InterfaceC4519l;
import p450t0.C9663o;
import p474u9.AbstractC10139h6;

/* JADX INFO: renamed from: androidx.compose.foundation.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0286e extends AbstractC6406k implements Function3 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3642f1 f1248b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0286e(C3642f1 c3642f1) {
        super(3);
        this.f1248b = c3642f1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C9663o c9663o = (C9663o) obj2;
        ((Number) obj3).intValue();
        c9663o.m18843Q(1478351300);
        C3642f1 c3642f1 = this.f1248b;
        InterfaceC4519l interfaceC4519lMo11932d = AbstractC10139h6.m19385a(new ScrollSemanticsElement(c3642f1), c3642f1, EnumC4118i0.Vertical, true, null, c3642f1.f19631c, c9663o).mo11932d(new ScrollingLayoutElement(c3642f1));
        c9663o.m18871p(false);
        return interfaceC4519lMo11932d;
    }
}
