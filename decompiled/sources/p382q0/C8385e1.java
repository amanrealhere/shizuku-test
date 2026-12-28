package p382q0;

import a30.C0088e;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0027f1;
import p163g0.InterfaceC4996z0;

/* JADX INFO: renamed from: q0.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8385e1 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ int f35538H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ InterfaceC4996z0 f35539L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ InterfaceC0027f1 f35540M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ int f35541Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ Integer f35542V1;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ int f35543X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ Integer f35544Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ ArrayList f35545Z;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f35546b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f35547c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ArrayList f35548d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ArrayList f35549e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0088e f35550f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ int f35551s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8385e1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, C0088e c0088e, int i11, int i12, InterfaceC4996z0 interfaceC4996z0, InterfaceC0027f1 interfaceC0027f1, int i13, int i14, Integer num, ArrayList arrayList5, Integer num2) {
        super(1);
        this.f35546b = arrayList;
        this.f35547c = arrayList2;
        this.f35548d = arrayList3;
        this.f35549e = arrayList4;
        this.f35550f = c0088e;
        this.f35551s = i11;
        this.f35538H = i12;
        this.f35539L = interfaceC4996z0;
        this.f35540M = interfaceC0027f1;
        this.f35541Q = i13;
        this.f35543X = i14;
        this.f35544Y = num;
        this.f35545Z = arrayList5;
        this.f35542V1 = num2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11;
        AbstractC0053r0 abstractC0053r0 = (AbstractC0053r0) obj;
        ArrayList arrayList = this.f35546b;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            AbstractC0053r0.m127d(abstractC0053r0, (AbstractC0055s0) arrayList.get(i12), 0, 0);
        }
        ArrayList arrayList2 = this.f35547c;
        int size2 = arrayList2.size();
        for (int i13 = 0; i13 < size2; i13++) {
            AbstractC0053r0.m127d(abstractC0053r0, (AbstractC0055s0) arrayList2.get(i13), 0, 0);
        }
        ArrayList arrayList3 = this.f35548d;
        int size3 = arrayList3.size();
        int i14 = 0;
        while (true) {
            i11 = this.f35541Q;
            if (i14 >= size3) {
                break;
            }
            AbstractC0055s0 abstractC0055s0 = (AbstractC0055s0) arrayList3.get(i14);
            int i15 = (this.f35551s - this.f35538H) / 2;
            InterfaceC0027f1 interfaceC0027f1 = this.f35540M;
            AbstractC0053r0.m127d(abstractC0053r0, abstractC0055s0, this.f35539L.mo12374a(interfaceC0027f1, interfaceC0027f1.getLayoutDirection()) + i15, i11 - this.f35543X);
            i14++;
        }
        ArrayList arrayList4 = this.f35549e;
        int size4 = arrayList4.size();
        for (int i16 = 0; i16 < size4; i16++) {
            AbstractC0055s0 abstractC0055s1 = (AbstractC0055s0) arrayList4.get(i16);
            Integer num = this.f35544Y;
            AbstractC0053r0.m127d(abstractC0053r0, abstractC0055s1, 0, i11 - (num != null ? num.intValue() : 0));
        }
        C0088e c0088e = this.f35550f;
        if (c0088e != null) {
            ArrayList arrayList5 = this.f35545Z;
            int size5 = arrayList5.size();
            for (int i17 = 0; i17 < size5; i17++) {
                AbstractC0055s0 abstractC0055s2 = (AbstractC0055s0) arrayList5.get(i17);
                int i18 = c0088e.f232a;
                Integer num2 = this.f35542V1;
                AbstractC6405j.m14275c(num2);
                AbstractC0053r0.m127d(abstractC0053r0, abstractC0055s2, i18, i11 - num2.intValue());
            }
        }
        return Unit.f28134a;
    }
}
