package p534wx;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: wx.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C11559g implements InterfaceC11562j {

    /* JADX INFO: renamed from: a */
    public final InterfaceC11562j f44667a;

    /* JADX INFO: renamed from: b */
    public final Function1 f44668b;

    /* JADX INFO: renamed from: c */
    public final Function1 f44669c;

    public C11559g(InterfaceC11562j interfaceC11562j, Function1 transformer, Function1 function1) {
        AbstractC6405j.m14278f(transformer, "transformer");
        this.f44667a = interfaceC11562j;
        this.f44668b = transformer;
        this.f44669c = function1;
    }

    @Override // p534wx.InterfaceC11562j
    public final Iterator iterator() {
        return new C11557e(this);
    }
}
