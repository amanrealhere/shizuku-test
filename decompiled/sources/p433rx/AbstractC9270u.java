package p433rx;

import gw.C5195f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p038bx.AbstractC1226e;
import p545x9.AbstractC11758i8;

/* JADX INFO: renamed from: rx.u */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9270u implements InterfaceC9254e {

    /* JADX INFO: renamed from: a */
    public final Function1 f38231a;

    /* JADX INFO: renamed from: b */
    public final String f38232b;

    public AbstractC9270u(String str, Function1 function1) {
        this.f38231a = function1;
        this.f38232b = "must return ".concat(str);
    }

    @Override // p433rx.InterfaceC9254e
    /* JADX INFO: renamed from: a */
    public final /* bridge */ String mo18495a(C5195f c5195f) {
        return AbstractC11758i8.m21072a(this, c5195f);
    }

    @Override // p433rx.InterfaceC9254e
    /* JADX INFO: renamed from: b */
    public final String mo18496b() {
        return this.f38232b;
    }

    @Override // p433rx.InterfaceC9254e
    /* JADX INFO: renamed from: c */
    public final boolean mo18497c(C5195f c5195f) {
        return AbstractC6405j.m14274b(c5195f.f41827H, this.f38231a.invoke(AbstractC1226e.m2944e(c5195f)));
    }
}
