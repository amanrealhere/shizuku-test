package p163g0;

import com.google.protobuf.EnumC1814f0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import mu.AbstractC7333p;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0019d;
import p003a2.InterfaceC0039k0;
import p024b1.C0973c;
import p040c0.C1265a;
import p080d1.InterfaceC3720z;
import p255k1.AbstractC6258e;
import p255k1.C6274u;
import p274l1.C6519d;
import p382q0.AbstractC8399i;
import p450t0.C9618a0;
import p494v2.EnumC10649j;
import p600z.C12954u;

/* JADX INFO: renamed from: g0.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4980r0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f23542b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f23543c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f23544d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f23545e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f23546f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4980r0(Object obj, Object obj2, int i11, Serializable serializable, int i12) {
        super(1);
        this.f23542b = i12;
        this.f23544d = obj;
        this.f23545e = obj2;
        this.f23543c = i11;
        this.f23546f = serializable;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f23542b) {
            case 0:
                AbstractC0053r0 abstractC0053r0 = (AbstractC0053r0) obj;
                AbstractC0055s0[] abstractC0055s0Arr = (AbstractC0055s0[]) this.f23544d;
                C4982s0 c4982s0 = (C4982s0) this.f23545e;
                int[] iArr = (int[]) this.f23546f;
                int length = abstractC0055s0Arr.length;
                int i11 = 0;
                int i12 = 0;
                while (i11 < length) {
                    AbstractC0055s0 abstractC0055s0 = abstractC0055s0Arr[i11];
                    int i13 = i12 + 1;
                    AbstractC6405j.m14275c(abstractC0055s0);
                    Object objMo89B = abstractC0055s0.mo89B();
                    C4976p0 c4976p0 = objMo89B instanceof C4976p0 ? (C4976p0) objMo89B : null;
                    C4987v c4987v = c4976p0 != null ? c4976p0.f23534c : null;
                    int i14 = this.f23543c;
                    AbstractC0053r0.m127d(abstractC0053r0, abstractC0055s0, iArr[i12], c4987v != null ? c4987v.m12410a(i14 - abstractC0055s0.f105b, EnumC10649j.Ltr) : Math.round((1 + c4982s0.f23549b.f22159a) * (((i14 - abstractC0055s0.f105b) - 0) / 2.0f)));
                    i11++;
                    i12 = i13;
                }
                return Unit.f28134a;
            case 1:
                InterfaceC0019d interfaceC0019d = (InterfaceC0019d) obj;
                boolean zM14086H = AbstractC6258e.m14086H((C6274u) this.f23544d, (C6274u) this.f23545e, this.f23543c, (C1265a) this.f23546f);
                Boolean boolValueOf = Boolean.valueOf(zM14086H);
                if (zM14086H || !interfaceC0019d.mo68a()) {
                    return boolValueOf;
                }
                return null;
            case 2:
                InterfaceC0019d interfaceC0019d2 = (InterfaceC0019d) obj;
                boolean zM14085G = AbstractC6258e.m14085G(this.f23543c, (C1265a) this.f23546f, (C6274u) this.f23544d, (C6519d) this.f23545e);
                Boolean boolValueOf2 = Boolean.valueOf(zM14085G);
                if (zM14085G || !interfaceC0019d2.mo68a()) {
                    return boolValueOf2;
                }
                return null;
            case 3:
                AbstractC0053r0 abstractC0053r1 = (AbstractC0053r0) obj;
                ArrayList arrayList = (ArrayList) this.f23544d;
                InterfaceC0039k0 interfaceC0039k0 = (InterfaceC0039k0) this.f23545e;
                float f11 = AbstractC8399i.f35612c;
                ArrayList arrayList2 = (ArrayList) this.f23546f;
                int size = arrayList.size();
                for (int i15 = 0; i15 < size; i15++) {
                    List list = (List) arrayList.get(i15);
                    int size2 = list.size();
                    int[] iArr2 = new int[size2];
                    int i16 = 0;
                    while (i16 < size2) {
                        iArr2[i16] = ((AbstractC0055s0) list.get(i16)).f104a + (i16 < AbstractC7333p.m15778h(list) ? interfaceC0039k0.mo119T(f11) : 0);
                        i16++;
                    }
                    C4949d c4949d = AbstractC4961i.f23487b;
                    int[] iArr3 = new int[size2];
                    for (int i17 = 0; i17 < size2; i17++) {
                        iArr3[i17] = 0;
                    }
                    c4949d.mo12385b(interfaceC0039k0, this.f23543c, iArr2, interfaceC0039k0.getLayoutDirection(), iArr3);
                    int size3 = list.size();
                    for (int i18 = 0; i18 < size3; i18++) {
                        AbstractC0053r0.m127d(abstractC0053r1, (AbstractC0055s0) list.get(i18), iArr3[i18], ((Number) arrayList2.get(i15)).intValue());
                    }
                }
                return Unit.f28134a;
            default:
                if (obj == ((C9618a0) this.f23544d)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself");
                }
                if (obj instanceof InterfaceC3720z) {
                    int i19 = ((C0973c) this.f23545e).f4101a;
                    C12954u c12954u = (C12954u) this.f23546f;
                    int i21 = i19 - this.f23543c;
                    int iM22476c = c12954u.m22476c(obj);
                    c12954u.m22479f(Math.min(i21, iM22476c >= 0 ? c12954u.f47909c[iM22476c] : EnumC1814f0.EDITION_MAX_VALUE), obj);
                }
                return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4980r0(ArrayList arrayList, InterfaceC0039k0 interfaceC0039k0, int i11, ArrayList arrayList2) {
        super(1);
        this.f23542b = 3;
        float f11 = AbstractC8399i.f35610a;
        this.f23544d = arrayList;
        this.f23545e = interfaceC0039k0;
        this.f23543c = i11;
        this.f23546f = arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4980r0(C9618a0 c9618a0, C0973c c0973c, C12954u c12954u, int i11) {
        super(1);
        this.f23542b = 4;
        this.f23544d = c9618a0;
        this.f23545e = c0973c;
        this.f23546f = c12954u;
        this.f23543c = i11;
    }
}
