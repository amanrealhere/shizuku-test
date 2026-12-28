package td;

import ac.C0222h;
import java.util.concurrent.Executor;
import md.AbstractC7255j;
import md.EnumC7258m;
import p010a9.C0179d;
import p088d9.C3973c;
import p393qd.C8570b;
import p393qd.InterfaceC8569a;
import p430rr.RunnableC8972a;
import p502vd.AbstractC10751b;
import p504vm.C10762a;
import p522w9.C11303sc;
import p522w9.C11379wg;
import p522w9.EnumC11057fc;
import p522w9.EnumC11095hc;

/* JADX INFO: renamed from: td.c */
/* JADX INFO: loaded from: classes.dex */
public final class C9788c extends AbstractC10751b implements InterfaceC8569a {

    /* JADX INFO: renamed from: f */
    public final boolean f40183f;

    public C9788c(C8570b c8570b, C9790e c9790e, Executor executor, C11379wg c11379wg) {
        super(c9790e, executor);
        boolean zM19030c = AbstractC9786a.m19030c();
        this.f40183f = zM19030c;
        C0179d c0179d = new C0179d(17, false);
        c0179d.f524c = AbstractC9786a.m19028a(c8570b);
        C11303sc c11303sc = new C11303sc(c0179d);
        C10762a c10762a = new C10762a(10);
        c10762a.f42936d = zM19030c ? EnumC11057fc.TYPE_THICK : EnumC11057fc.TYPE_THIN;
        c10762a.f42937e = c11303sc;
        EnumC7258m.zza.execute(new RunnableC8972a((Object) c11379wg, (Object) new C0222h(c10762a, 1), (Enum) EnumC11095hc.ON_DEVICE_BARCODE_CREATE, c11379wg.m20638c(), 5));
    }

    @Override // p116e9.InterfaceC4218j
    /* JADX INFO: renamed from: a */
    public final C3973c[] mo11686a() {
        return this.f40183f ? AbstractC7255j.f30721a : new C3973c[]{AbstractC7255j.f30722b};
    }

    @Override // p502vd.AbstractC10751b, java.io.Closeable, java.lang.AutoCloseable, p393qd.InterfaceC8569a
    public final synchronized void close() {
        super.close();
    }
}
