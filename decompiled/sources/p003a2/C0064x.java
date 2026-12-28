package p003a2;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import p042c2.C1433h0;
import p042c2.C1468t;
import p042c2.C1471u;

/* JADX INFO: renamed from: a2.x */
/* JADX INFO: loaded from: classes.dex */
public final class C0064x implements InterfaceC0037j0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f129a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f130b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f131c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0066y f132d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C0023e0 f133e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Function1 f134f;

    public C0064x(int i11, int i12, Map map, C0066y c0066y, C0023e0 c0023e0, Function1 function1) {
        this.f129a = i11;
        this.f130b = i12;
        this.f131c = map;
        this.f132d = c0066y;
        this.f133e = c0023e0;
        this.f134f = function1;
    }

    @Override // p003a2.InterfaceC0037j0
    /* JADX INFO: renamed from: a */
    public final Map mo101a() {
        return this.f131c;
    }

    @Override // p003a2.InterfaceC0037j0
    /* JADX INFO: renamed from: b */
    public final void mo102b() {
        C1468t c1468t;
        C1433h0 c1433h0 = this.f133e.f64a;
        boolean zMo111M = this.f132d.mo111M();
        Function1 function1 = this.f134f;
        if (!zMo111M || (c1468t = ((C1471u) c1433h0.f5763p2.f386c).f5945B2) == null) {
            function1.invoke(((C1471u) c1433h0.f5763p2.f386c).f5950L);
        } else {
            function1.invoke(c1468t.f5950L);
        }
    }

    @Override // p003a2.InterfaceC0037j0
    /* JADX INFO: renamed from: c */
    public final Function1 mo103c() {
        return null;
    }

    @Override // p003a2.InterfaceC0037j0
    public final int getHeight() {
        return this.f130b;
    }

    @Override // p003a2.InterfaceC0037j0
    public final int getWidth() {
        return this.f129a;
    }
}
