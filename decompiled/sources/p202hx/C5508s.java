package p202hx;

import c20.AbstractC1500l;
import java.util.List;
import kotlin.jvm.functions.Function0;
import mu.AbstractC7332o;
import mu.C7339v;
import p432rv.InterfaceC9209l;
import p511vw.AbstractC10811a;

/* JADX INFO: renamed from: hx.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C5508s implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25327a;

    /* JADX INFO: renamed from: b */
    public final C5511v f25328b;

    /* JADX INFO: renamed from: c */
    public final AbstractC10811a f25329c;

    /* JADX INFO: renamed from: d */
    public final EnumC5487b f25330d;

    public /* synthetic */ C5508s(C5511v c5511v, AbstractC10811a abstractC10811a, EnumC5487b enumC5487b, int i11) {
        this.f25327a = i11;
        this.f25328b = c5511v;
        this.f25329c = abstractC10811a;
        this.f25330d = enumC5487b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f25327a) {
            case 0:
                C5511v c5511v = this.f25328b;
                C5502m c5502m = c5511v.f25341a;
                AbstractC1500l abstractC1500lM13035a = c5511v.m13035a((InterfaceC9209l) c5502m.f25310c);
                List listM15762v0 = abstractC1500lM13035a != null ? AbstractC7332o.m15762v0(((C5500k) c5502m.f25308a).f25285e.mo12146e(abstractC1500lM13035a, this.f25329c, this.f25330d)) : null;
                return listM15762v0 == null ? C7339v.f30921a : listM15762v0;
            default:
                C5511v c5511v2 = this.f25328b;
                C5502m c5502m2 = c5511v2.f25341a;
                AbstractC1500l abstractC1500lM13035a2 = c5511v2.m13035a((InterfaceC9209l) c5502m2.f25310c);
                List listMo12149j = abstractC1500lM13035a2 != null ? ((C5500k) c5502m2.f25308a).f25285e.mo12149j(abstractC1500lM13035a2, this.f25329c, this.f25330d) : null;
                return listMo12149j == null ? C7339v.f30921a : listMo12149j;
        }
    }
}
