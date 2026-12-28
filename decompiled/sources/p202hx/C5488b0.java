package p202hx;

import bw.C1219i;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p010a9.C0178c;
import p432rv.AbstractC9231w;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9222r0;
import p489uw.C10469b;
import p522w9.AbstractC11400y1;
import p545x9.AbstractC11722f8;
import pw.C8334t0;
import rw.InterfaceC9244f;

/* JADX INFO: renamed from: hx.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5488b0 implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25264a;

    /* JADX INFO: renamed from: b */
    public final C1219i f25265b;

    public /* synthetic */ C5488b0(int i11, C1219i c1219i) {
        this.f25264a = i11;
        this.f25265b = c1219i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f25264a) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                C5502m c5502m = (C5502m) this.f25265b.f5119b;
                InterfaceC9244f interfaceC9244f = (InterfaceC9244f) c5502m.f25309b;
                C5500k c5500k = (C5500k) c5502m.f25308a;
                C10469b c10469bM20675a = AbstractC11400y1.m20675a(interfaceC9244f, iIntValue);
                return c10469bM20675a.f41882c ? c5500k.m13026b(c10469bM20675a) : AbstractC9231w.m18478e(c5500k.f25282b, c10469bM20675a);
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                C5502m c5502m2 = (C5502m) this.f25265b.f5119b;
                C10469b c10469bM20675a2 = AbstractC11400y1.m20675a((InterfaceC9244f) c5502m2.f25309b, iIntValue2);
                if (!c10469bM20675a2.f41882c) {
                    InterfaceC9182a0 interfaceC9182a0 = ((C5500k) c5502m2.f25308a).f25282b;
                    AbstractC6405j.m14278f(interfaceC9182a0, "<this>");
                    InterfaceC9203i interfaceC9203iM18478e = AbstractC9231w.m18478e(interfaceC9182a0, c10469bM20675a2);
                    if (interfaceC9203iM18478e instanceof InterfaceC9222r0) {
                        return (InterfaceC9222r0) interfaceC9203iM18478e;
                    }
                }
                return null;
            default:
                C8334t0 it = (C8334t0) obj;
                AbstractC6405j.m14278f(it, "it");
                return AbstractC11722f8.m21004h(it, (C0178c) ((C5502m) this.f25265b.f5119b).f25311d);
        }
    }
}
