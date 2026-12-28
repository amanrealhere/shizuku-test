package p534wx;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: wx.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C11553a implements InterfaceC11562j {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f44655a;

    public C11553a(InterfaceC11562j interfaceC11562j) {
        this.f44655a = new AtomicReference(interfaceC11562j);
    }

    @Override // p534wx.InterfaceC11562j
    public final Iterator iterator() {
        InterfaceC11562j interfaceC11562j = (InterfaceC11562j) this.f44655a.getAndSet(null);
        if (interfaceC11562j != null) {
            return interfaceC11562j.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
