package us;

import androidx.fragment.app.C0436e0;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.InterfaceC0898k;
import p224iv.InterfaceC5834c;

/* JADX INFO: renamed from: us.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C10410j {

    /* JADX INFO: renamed from: a */
    public static final AtomicReferenceFieldUpdater[] f41665a;
    private volatile InterfaceC0898k acceptHandlerReference;
    private volatile InterfaceC0898k connectHandlerReference;
    private volatile InterfaceC0898k readHandlerReference;
    private volatile InterfaceC0898k writeHandlerReference;

    static {
        InterfaceC5834c interfaceC5834c;
        EnumC10415o.Companion.getClass();
        EnumC10415o[] enumC10415oArr = EnumC10415o.AllInterests;
        ArrayList arrayList = new ArrayList(enumC10415oArr.length);
        for (EnumC10415o enumC10415o : enumC10415oArr) {
            int i11 = AbstractC10409i.f41664a[enumC10415o.ordinal()];
            if (i11 == 1) {
                interfaceC5834c = C10405e.f41660b;
            } else if (i11 == 2) {
                interfaceC5834c = C10406f.f41661b;
            } else if (i11 == 3) {
                interfaceC5834c = C10407g.f41662b;
            } else {
                if (i11 != 4) {
                    throw new C0436e0(7);
                }
                interfaceC5834c = C10408h.f41663b;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater = AtomicReferenceFieldUpdater.newUpdater(C10410j.class, InterfaceC0898k.class, interfaceC5834c.getName());
            AbstractC6405j.m14276d(atomicReferenceFieldUpdaterNewUpdater, "null cannot be cast to non-null type java.util.concurrent.atomic.AtomicReferenceFieldUpdater<io.ktor.network.selector.InterestSuspensionsMap, kotlinx.coroutines.CancellableContinuation<kotlin.Unit>?>");
            arrayList.add(atomicReferenceFieldUpdaterNewUpdater);
        }
        f41665a = (AtomicReferenceFieldUpdater[]) arrayList.toArray(new AtomicReferenceFieldUpdater[0]);
    }

    public final String toString() {
        return "R " + this.readHandlerReference + " W " + this.writeHandlerReference + " C " + this.connectHandlerReference + " A " + this.acceptHandlerReference;
    }
}
