package p534wx;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p077ct.C3552m;

/* JADX INFO: renamed from: wx.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C11569q implements InterfaceC11562j {

    /* JADX INFO: renamed from: a */
    public final InterfaceC11562j f44686a;

    /* JADX INFO: renamed from: b */
    public final Function1 f44687b;

    public C11569q(InterfaceC11562j interfaceC11562j, Function1 transformer) {
        AbstractC6405j.m14278f(transformer, "transformer");
        this.f44686a = interfaceC11562j;
        this.f44687b = transformer;
    }

    @Override // p534wx.InterfaceC11562j
    public final Iterator iterator() {
        return new C3552m(this);
    }
}
