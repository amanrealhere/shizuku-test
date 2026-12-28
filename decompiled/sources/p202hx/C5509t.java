package p202hx;

import c20.AbstractC1500l;
import java.util.List;
import kotlin.jvm.functions.Function0;
import mu.AbstractC7332o;
import mu.C7339v;
import p432rv.InterfaceC9209l;
import pw.C8314j0;

/* JADX INFO: renamed from: hx.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C5509t implements Function0 {

    /* JADX INFO: renamed from: a */
    public final C5511v f25331a;

    /* JADX INFO: renamed from: b */
    public final boolean f25332b;

    /* JADX INFO: renamed from: c */
    public final C8314j0 f25333c;

    public C5509t(C5511v c5511v, boolean z9, C8314j0 c8314j0) {
        this.f25331a = c5511v;
        this.f25332b = z9;
        this.f25333c = c8314j0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List listM15762v0;
        C5511v c5511v = this.f25331a;
        C5502m c5502m = c5511v.f25341a;
        InterfaceC9209l interfaceC9209l = (InterfaceC9209l) c5502m.f25310c;
        C5500k c5500k = (C5500k) c5502m.f25308a;
        AbstractC1500l abstractC1500lM13035a = c5511v.m13035a(interfaceC9209l);
        if (abstractC1500lM13035a != null) {
            boolean z9 = this.f25332b;
            C8314j0 c8314j0 = this.f25333c;
            listM15762v0 = z9 ? AbstractC7332o.m15762v0(c5500k.f25285e.mo12151o(abstractC1500lM13035a, c8314j0)) : AbstractC7332o.m15762v0(c5500k.f25285e.mo12154s(abstractC1500lM13035a, c8314j0));
        } else {
            listM15762v0 = null;
        }
        return listM15762v0 == null ? C7339v.f30921a : listM15762v0;
    }
}
