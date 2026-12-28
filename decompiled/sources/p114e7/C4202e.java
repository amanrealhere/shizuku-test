package p114e7;

import kotlin.jvm.internal.AbstractC6405j;
import p086d7.C3947e;
import p141f7.AbstractC4628f;
import p187h7.C5349r;
import p606z6.C13066y;
import p606z6.EnumC13067z;

/* JADX INFO: renamed from: e7.e */
/* JADX INFO: loaded from: classes.dex */
public final class C4202e extends AbstractC4199b {

    /* JADX INFO: renamed from: b */
    public final int f21315b;

    static {
        AbstractC6405j.m14277e(C13066y.m22548g("NetworkMeteredCtrlr"), "tagWithPrefix(...)");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4202e(AbstractC4628f tracker) {
        super(tracker);
        AbstractC6405j.m14278f(tracker, "tracker");
        this.f21315b = 7;
    }

    @Override // p114e7.InterfaceC4201d
    /* JADX INFO: renamed from: b */
    public final boolean mo11378b(C5349r workSpec) {
        AbstractC6405j.m14278f(workSpec, "workSpec");
        return workSpec.f24779j.f48163a == EnumC13067z.METERED;
    }

    @Override // p114e7.AbstractC4199b
    /* JADX INFO: renamed from: c */
    public final int mo11591c() {
        return this.f21315b;
    }

    @Override // p114e7.AbstractC4199b
    /* JADX INFO: renamed from: d */
    public final boolean mo11592d(Object obj) {
        C3947e value = (C3947e) obj;
        AbstractC6405j.m14278f(value, "value");
        return (value.f20556a && value.f20558c) ? false : true;
    }
}
