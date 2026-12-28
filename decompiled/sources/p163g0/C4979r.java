package p163g0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0039k0;
import p494v2.EnumC10649j;

/* JADX INFO: renamed from: g0.r */
/* JADX INFO: loaded from: classes.dex */
public final class C4979r extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC0055s0[] f23537b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4981s f23538c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f23539d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC0039k0 f23540e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int[] f23541f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4979r(AbstractC0055s0[] abstractC0055s0Arr, C4981s c4981s, int i11, InterfaceC0039k0 interfaceC0039k0, int[] iArr) {
        super(1);
        this.f23537b = abstractC0055s0Arr;
        this.f23538c = c4981s;
        this.f23539d = i11;
        this.f23540e = interfaceC0039k0;
        this.f23541f = iArr;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC0053r0 abstractC0053r0 = (AbstractC0053r0) obj;
        AbstractC0055s0[] abstractC0055s0Arr = this.f23537b;
        int length = abstractC0055s0Arr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            AbstractC0055s0 abstractC0055s0 = abstractC0055s0Arr[i11];
            int i13 = i12 + 1;
            AbstractC6405j.m14275c(abstractC0055s0);
            Object objMo89B = abstractC0055s0.mo89B();
            C4976p0 c4976p0 = objMo89B instanceof C4976p0 ? (C4976p0) objMo89B : null;
            EnumC10649j layoutDirection = this.f23540e.getLayoutDirection();
            C4987v c4987v = c4976p0 != null ? c4976p0.f23534c : null;
            int i14 = this.f23539d;
            AbstractC0053r0.m127d(abstractC0053r0, abstractC0055s0, c4987v != null ? c4987v.m12410a(i14 - abstractC0055s0.f104a, layoutDirection) : this.f23538c.f23547a.m11928a(0, i14 - abstractC0055s0.f104a, layoutDirection), this.f23541f[i12]);
            i11++;
            i12 = i13;
        }
        return Unit.f28134a;
    }
}
