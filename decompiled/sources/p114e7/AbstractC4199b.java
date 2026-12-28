package p114e7;

import androidx.lifecycle.C0548l0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import p106dy.EnumC4052c;
import p131ey.C4366c;
import p141f7.AbstractC4628f;
import p405qu.C8703g;
import p606z6.C13032e;

/* JADX INFO: renamed from: e7.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4199b implements InterfaceC4201d {

    /* JADX INFO: renamed from: a */
    public final AbstractC4628f f21312a;

    public AbstractC4199b(AbstractC4628f tracker) {
        AbstractC6405j.m14278f(tracker, "tracker");
        this.f21312a = tracker;
    }

    @Override // p114e7.InterfaceC4201d
    /* JADX INFO: renamed from: a */
    public final C4366c mo11377a(C13032e constraints) {
        AbstractC6405j.m14278f(constraints, "constraints");
        return new C4366c(new C0548l0(this, (Continuation) null, 14), C8703g.f36530a, -2, EnumC4052c.SUSPEND);
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo11591c();

    /* JADX INFO: renamed from: d */
    public abstract boolean mo11592d(Object obj);
}
