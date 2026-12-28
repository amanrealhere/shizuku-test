package p202hx;

import c20.AbstractC1500l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p251jx.C6226s;
import p271kx.C6448h;
import p271kx.C6452l;
import p295lx.AbstractC7022x;
import p432rv.InterfaceC9209l;
import pw.C8314j0;
import zw.AbstractC13195g;

/* JADX INFO: renamed from: hx.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C5507r implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25323a;

    /* JADX INFO: renamed from: b */
    public final C5511v f25324b;

    /* JADX INFO: renamed from: c */
    public final C8314j0 f25325c;

    /* JADX INFO: renamed from: d */
    public final C6226s f25326d;

    public /* synthetic */ C5507r(C5511v c5511v, C8314j0 c8314j0, C6226s c6226s, int i11) {
        this.f25323a = i11;
        this.f25324b = c5511v;
        this.f25325c = c8314j0;
        this.f25326d = c6226s;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f25323a) {
            case 0:
                C5511v c5511v = this.f25324b;
                C6452l c6452l = ((C5500k) c5511v.f25341a.f25308a).f25281a;
                C5507r c5507r = new C5507r(c5511v, this.f25325c, this.f25326d, 2);
                c6452l.getClass();
                return new C6448h(c6452l, c5507r);
            case 1:
                C5511v c5511v2 = this.f25324b;
                C6452l c6452l2 = ((C5500k) c5511v2.f25341a.f25308a).f25281a;
                C5507r c5507r2 = new C5507r(c5511v2, this.f25325c, this.f25326d, 3);
                c6452l2.getClass();
                return new C6448h(c6452l2, c5507r2);
            case 2:
                C5511v c5511v3 = this.f25324b;
                C5502m c5502m = c5511v3.f25341a;
                AbstractC1500l abstractC1500lM13035a = c5511v3.m13035a((InterfaceC9209l) c5502m.f25310c);
                AbstractC6405j.m14275c(abstractC1500lM13035a);
                InterfaceC5489c interfaceC5489c = ((C5500k) c5502m.f25308a).f25285e;
                AbstractC7022x returnType = this.f25326d.getReturnType();
                AbstractC6405j.m14277e(returnType, "getReturnType(...)");
                return (AbstractC13195g) interfaceC5489c.mo12155t(abstractC1500lM13035a, this.f25325c, returnType);
            default:
                C5511v c5511v4 = this.f25324b;
                C5502m c5502m2 = c5511v4.f25341a;
                AbstractC1500l abstractC1500lM13035a2 = c5511v4.m13035a((InterfaceC9209l) c5502m2.f25310c);
                AbstractC6405j.m14275c(abstractC1500lM13035a2);
                InterfaceC5489c interfaceC5489c2 = ((C5500k) c5502m2.f25308a).f25285e;
                AbstractC7022x returnType2 = this.f25326d.getReturnType();
                AbstractC6405j.m14277e(returnType2, "getReturnType(...)");
                return (AbstractC13195g) interfaceC5489c2.mo12150n(abstractC1500lM13035a2, this.f25325c, returnType2);
        }
    }
}
