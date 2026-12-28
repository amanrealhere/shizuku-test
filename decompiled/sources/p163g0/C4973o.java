package p163g0;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.C6413r;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0039k0;

/* JADX INFO: renamed from: g0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C4973o extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC0055s0[] f23524b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f23525c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC0039k0 f23526d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6413r f23527e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6413r f23528f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4975p f23529s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4973o(AbstractC0055s0[] abstractC0055s0Arr, List list, InterfaceC0039k0 interfaceC0039k0, C6413r c6413r, C6413r c6413r2, C4975p c4975p) {
        super(1);
        this.f23524b = abstractC0055s0Arr;
        this.f23525c = list;
        this.f23526d = interfaceC0039k0;
        this.f23527e = c6413r;
        this.f23528f = c6413r2;
        this.f23529s = c4975p;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC0053r0 abstractC0053r0 = (AbstractC0053r0) obj;
        AbstractC0055s0[] abstractC0055s0Arr = this.f23524b;
        int length = abstractC0055s0Arr.length;
        int i11 = 0;
        int i12 = 0;
        while (i12 < length) {
            int i13 = i11;
            AbstractC0055s0 abstractC0055s0 = abstractC0055s0Arr[i12];
            AbstractC6405j.m14276d(abstractC0055s0, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
            AbstractC4969m.m12395a(abstractC0053r0, abstractC0055s0, (InterfaceC0032h0) this.f23525c.get(i13), this.f23526d.getLayoutDirection(), this.f23527e.f28153a, this.f23528f.f28153a, this.f23529s.f23530a);
            i12++;
            i11 = i13 + 1;
        }
        return Unit.f28134a;
    }
}
