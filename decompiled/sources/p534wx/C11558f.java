package p534wx;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: wx.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C11558f implements InterfaceC11562j {

    /* JADX INFO: renamed from: a */
    public final InterfaceC11562j f44664a;

    /* JADX INFO: renamed from: b */
    public final boolean f44665b;

    /* JADX INFO: renamed from: c */
    public final Function1 f44666c;

    public C11558f(InterfaceC11562j interfaceC11562j, boolean z9, Function1 predicate) {
        AbstractC6405j.m14278f(predicate, "predicate");
        this.f44664a = interfaceC11562j;
        this.f44665b = z9;
        this.f44666c = predicate;
    }

    @Override // p534wx.InterfaceC11562j
    public final Iterator iterator() {
        return new C11557e(this);
    }
}
