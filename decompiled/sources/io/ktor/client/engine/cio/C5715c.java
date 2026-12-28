package io.ktor.client.engine.cio;

import et.C4297a;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import mu.AbstractC7329l;
import p004a3.C0076d;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p021ay.C0873b1;
import p021ay.C0932v0;
import p021ay.C0940y;
import p021ay.InterfaceC0922s;
import p076cs.AbstractC3531e;
import p076cs.InterfaceC3532f;
import p154fs.C4864l0;
import p246js.C6189a;
import p252jy.ExecutorC6236e;
import p405qu.InterfaceC8701e;
import p474u9.AbstractC10265t5;
import us.C10404d;

/* JADX INFO: renamed from: io.ktor.client.engine.cio.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5715c extends AbstractC3531e {

    /* JADX INFO: renamed from: H */
    public final C0076d f25903H;

    /* JADX INFO: renamed from: L */
    public final CoroutineContext f25904L;

    /* JADX INFO: renamed from: M */
    public final CoroutineContext f25905M;

    /* JADX INFO: renamed from: e */
    public final C5716d f25906e;

    /* JADX INFO: renamed from: f */
    public final Set f25907f;

    /* JADX INFO: renamed from: s */
    public final C4297a f25908s;

    public C5715c(C5716d c5716d) {
        super("ktor-cio");
        this.f25906e = c5716d;
        this.f25907f = AbstractC7329l.m15683Q(new InterfaceC3532f[]{C4864l0.f23253d, C6189a.f27529b, C6189a.f27530c});
        this.f25908s = new C4297a();
        ExecutorC6236e dispatcher = this.f19321b;
        AbstractC6405j.m14278f(dispatcher, "dispatcher");
        C10404d c10404d = new C10404d(dispatcher);
        this.f25903H = new C0076d(c10404d, c5716d.f25911c);
        CoroutineContext coroutineContextMo1514d = super.mo1514d();
        C0940y c0940y = C0940y.f3999b;
        InterfaceC8701e interfaceC8701eMo2090U = coroutineContextMo1514d.mo2090U(c0940y);
        AbstractC6405j.m14275c(interfaceC8701eMo2090U);
        CoroutineContext coroutineContextM19535a = AbstractC10265t5.m19535a((Job) interfaceC8701eMo2090U);
        this.f25904L = coroutineContextM19535a;
        this.f25905M = coroutineContextMo1514d.mo2091j(coroutineContextM19535a);
        InterfaceC8701e interfaceC8701eMo2090U2 = coroutineContextM19535a.mo2090U(c0940y);
        AbstractC6405j.m14275c(interfaceC8701eMo2090U2);
        AbstractC0878d0.m2344B(C0932v0.f3988a, coroutineContextMo1514d, CoroutineStart.ATOMIC, new C0154r0((Job) interfaceC8701eMo2090U2, c10404d, (Continuation) null, 23));
    }

    @Override // p076cs.AbstractC3531e, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        Iterator it = this.f25908s.entrySet().iterator();
        while (it.hasNext()) {
            ((C5726n) ((Map.Entry) it.next()).getValue()).close();
        }
        InterfaceC8701e interfaceC8701eMo2090U = this.f25904L.mo2090U(C0940y.f3999b);
        AbstractC6405j.m14276d(interfaceC8701eMo2090U, "null cannot be cast to non-null type kotlinx.coroutines.CompletableJob");
        ((C0873b1) ((InterfaceC0922s) interfaceC8701eMo2090U)).m2335q0();
    }

    @Override // p076cs.AbstractC3531e, kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f25905M;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:47:0x00e1
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // p076cs.InterfaceC3530d
    /* JADX INFO: renamed from: o */
    public final java.lang.Object mo10769o(p267ks.C6432e r11, su.AbstractC9529c r12) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.cio.C5715c.mo10769o(ks.e, su.c):java.lang.Object");
    }

    @Override // p076cs.AbstractC3531e, p076cs.InterfaceC3530d
    /* JADX INFO: renamed from: p */
    public final Set mo10770p() {
        return this.f25907f;
    }
}
