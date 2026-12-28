package p163g0;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0039k0;
import p040c0.C1271d;
import p382q0.AbstractC8429p1;
import p382q0.C8405j1;
import p382q0.C8409k1;

/* JADX INFO: renamed from: g0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C4971n extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Object f23516H;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f23517b = 0;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC0039k0 f23518c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f23519d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f23520e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f23521f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f23522s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4971n(AbstractC0055s0 abstractC0055s0, InterfaceC0032h0 interfaceC0032h0, InterfaceC0039k0 interfaceC0039k0, int i11, int i12, C4975p c4975p) {
        super(1);
        this.f23521f = abstractC0055s0;
        this.f23522s = interfaceC0032h0;
        this.f23518c = interfaceC0039k0;
        this.f23519d = i11;
        this.f23520e = i12;
        this.f23516H = c4975p;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f23517b) {
            case 0:
                AbstractC4969m.m12395a((AbstractC0053r0) obj, (AbstractC0055s0) this.f23521f, (InterfaceC0032h0) this.f23522s, this.f23518c.getLayoutDirection(), this.f23519d, this.f23520e, ((C4975p) this.f23516H).f23530a);
                break;
            default:
                AbstractC0053r0 abstractC0053r0 = (AbstractC0053r0) obj;
                ArrayList arrayList = (ArrayList) this.f23521f;
                int size = arrayList.size();
                int i11 = 0;
                while (true) {
                    int i12 = this.f23520e;
                    if (i11 >= size) {
                        float f11 = C8409k1.f35655b;
                        InterfaceC0039k0 interfaceC0039k0 = this.f23518c;
                        int iMo119T = interfaceC0039k0.mo119T(AbstractC8429p1.f35759a) + interfaceC0039k0.mo119T(f11);
                        C1271d c1271d = ((C8405j1) this.f23522s).f35640b;
                        int iIntValue = iMo119T + (c1271d != null ? ((Number) c1271d.m3001d()).intValue() : this.f23519d);
                        ArrayList arrayList2 = (ArrayList) this.f23516H;
                        int size2 = arrayList2.size();
                        for (int i13 = 0; i13 < size2; i13++) {
                            AbstractC0055s0 abstractC0055s0 = (AbstractC0055s0) arrayList2.get(i13);
                            AbstractC0053r0.m127d(abstractC0053r0, abstractC0055s0, iIntValue, (i12 - abstractC0055s0.f105b) / 2);
                        }
                    } else {
                        AbstractC0055s0 abstractC0055s1 = (AbstractC0055s0) arrayList.get(i11);
                        AbstractC0053r0.m127d(abstractC0053r0, abstractC0055s1, 0, (i12 - abstractC0055s1.f105b) / 2);
                        i11++;
                    }
                    break;
                }
                break;
        }
        return Unit.f28134a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4971n(ArrayList arrayList, InterfaceC0039k0 interfaceC0039k0, C8405j1 c8405j1, int i11, ArrayList arrayList2, int i12) {
        super(1);
        this.f23521f = arrayList;
        this.f23518c = interfaceC0039k0;
        this.f23522s = c8405j1;
        this.f23519d = i11;
        this.f23516H = arrayList2;
        this.f23520e = i12;
    }
}
