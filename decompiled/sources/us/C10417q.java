package us;

import java.nio.channels.SelectableChannel;
import java.nio.channels.SocketChannel;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.InterfaceC0898k;
import p040c0.C1276f0;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: us.q */
/* JADX INFO: loaded from: classes2.dex */
public class C10417q implements InterfaceC10416p {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f41674d = AtomicIntegerFieldUpdater.newUpdater(C10417q.class, "_interestedOps");

    /* JADX INFO: renamed from: a */
    public final SocketChannel f41675a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f41676b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public final C10410j f41677c = new C10410j();
    private volatile /* synthetic */ int _interestedOps = 0;

    public C10417q(SocketChannel socketChannel) {
        this.f41675a = socketChannel;
    }

    @Override // us.InterfaceC10416p
    /* JADX INFO: renamed from: B */
    public SelectableChannel mo19676B() {
        return this.f41675a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f41676b.compareAndSet(false, true)) {
            this._interestedOps = 0;
            C10410j c10410j = this.f41677c;
            EnumC10415o.Companion.getClass();
            for (EnumC10415o interest : EnumC10415o.AllInterests) {
                c10410j.getClass();
                AbstractC6405j.m14278f(interest, "interest");
                InterfaceC0898k interfaceC0898k = (InterfaceC0898k) C10410j.f41665a[interest.ordinal()].getAndSet(c10410j, null);
                if (interfaceC0898k != null) {
                    interfaceC0898k.resumeWith(AbstractC11267qe.m20541a(new C1276f0("Closed channel.", 5)));
                }
            }
        }
    }

    @Override // p021ay.InterfaceC0905m0
    public void dispose() {
        close();
    }

    /* JADX INFO: renamed from: j */
    public final int m19677j() {
        return this._interestedOps;
    }

    /* JADX INFO: renamed from: l */
    public final void m19678l(EnumC10415o interest, boolean z9) {
        int i11;
        AbstractC6405j.m14278f(interest, "interest");
        int iM19675c = interest.m19675c();
        do {
            i11 = this._interestedOps;
        } while (!f41674d.compareAndSet(this, i11, z9 ? i11 | iM19675c : (~iM19675c) & i11));
    }
}
