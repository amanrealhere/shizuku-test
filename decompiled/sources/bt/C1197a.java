package bt;

import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import lv.C6891d0;
import p021ay.InterfaceC0931v;

/* JADX INFO: renamed from: bt.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C1197a extends Exception implements InterfaceC0931v {

    /* JADX INFO: renamed from: a */
    public final KClass f5088a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1197a(KClass type) {
        super("Type " + ((C6891d0) type).f29900b.getName() + " is excluded so couldn't be used in receive");
        AbstractC6405j.m14278f(type, "type");
        this.f5088a = type;
    }

    @Override // p021ay.InterfaceC0931v
    /* JADX INFO: renamed from: a */
    public final Throwable mo2332a() {
        C1197a c1197a = new C1197a(this.f5088a);
        c1197a.initCause(this);
        return c1197a;
    }
}
