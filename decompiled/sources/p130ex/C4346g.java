package p130ex;

import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import p432rv.InterfaceC9190d;
import p565xw.AbstractC12149p;
import p565xw.C12148o;

/* JADX INFO: renamed from: ex.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4346g extends AbstractC12149p {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f21704c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC4347h f21705d;

    public C4346g(ArrayList arrayList, AbstractC4347h abstractC4347h) {
        this.f21704c = arrayList;
        this.f21705d = abstractC4347h;
    }

    @Override // p565xw.AbstractC12149p
    /* JADX INFO: renamed from: b */
    public final void mo11803b(InterfaceC9190d fakeOverride) {
        AbstractC6405j.m14278f(fakeOverride, "fakeOverride");
        C12148o.m21609r(fakeOverride, null);
        this.f21704c.add(fakeOverride);
    }

    @Override // p565xw.AbstractC12149p
    /* JADX INFO: renamed from: d */
    public final void mo11804d(InterfaceC9190d interfaceC9190d, InterfaceC9190d fromCurrent) {
        AbstractC6405j.m14278f(fromCurrent, "fromCurrent");
        throw new IllegalStateException(("Conflict in scope of " + this.f21705d.f21707b + ": " + interfaceC9190d + " vs " + fromCurrent).toString());
    }
}
