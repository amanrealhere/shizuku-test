package us;

import androidx.lifecycle.C0550m0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.Closeable;
import java.io.IOException;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.AbstractSelector;
import java.nio.channels.spi.SelectorProvider;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.C0868a0;
import p021ay.C0904m;
import p021ay.C0907n;
import p021ay.InterfaceC0898k;
import p040c0.C1276f0;
import p20.C8114d;
import p508vs.C10800o;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: us.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C10404d implements Closeable, CoroutineScope {

    /* JADX INFO: renamed from: a */
    public final SelectorProvider f41653a;

    /* JADX INFO: renamed from: b */
    public int f41654b;

    /* JADX INFO: renamed from: c */
    public int f41655c;
    private volatile boolean closed;

    /* JADX INFO: renamed from: d */
    public final AtomicLong f41656d;

    /* JADX INFO: renamed from: e */
    public final C8114d f41657e;

    /* JADX INFO: renamed from: f */
    public final C10411k f41658f;
    private volatile boolean inSelect;

    /* JADX INFO: renamed from: s */
    public final CoroutineContext f41659s;
    private volatile Selector selectorRef;

    public C10404d(CoroutineContext context) {
        AbstractC6405j.m14278f(context, "context");
        SelectorProvider selectorProviderProvider = SelectorProvider.provider();
        AbstractC6405j.m14277e(selectorProviderProvider, "provider()");
        this.f41653a = selectorProviderProvider;
        this.f41656d = new AtomicLong();
        this.f41657e = new C8114d(14);
        this.f41658f = new C10411k();
        this.f41659s = context.mo2091j(new C0868a0("selector"));
        AbstractC0878d0.m2345C(this, null, null, new C0550m0(this, (Continuation) null, 17), 3);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00f7 A[LOOP:1: B:21:0x0064->B:52:0x00f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x006c A[EDGE_INSN: B:65:0x006c->B:23:0x006c BREAK  A[LOOP:1: B:21:0x0064->B:52:0x00f7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0088 -> B:19:0x0060). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a2 -> B:19:0x0060). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b2 -> B:19:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:65:0x006c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m19648a(us.C10404d r9, us.C10411k r10, java.nio.channels.spi.AbstractSelector r11, su.AbstractC9529c r12) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: us.C10404d.m19648a(us.d, us.k, java.nio.channels.spi.AbstractSelector, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: l */
    public static void m19651l(AbstractSelector selector, Throwable th2) {
        AbstractC6405j.m14278f(selector, "selector");
        if (th2 == null) {
            th2 = new C1276f0("Closed selector", 6);
        }
        Set<SelectionKey> setKeys = selector.keys();
        AbstractC6405j.m14277e(setKeys, "selector.keys()");
        for (SelectionKey selectionKey : setKeys) {
            try {
                if (selectionKey.isValid()) {
                    selectionKey.interestOps(0);
                }
            } catch (CancelledKeyException unused) {
            }
            Object objAttachment = selectionKey.attachment();
            InterfaceC10416p interfaceC10416p = objAttachment instanceof InterfaceC10416p ? (InterfaceC10416p) objAttachment : null;
            if (interfaceC10416p != null) {
                m19652r(interfaceC10416p, th2);
            }
            selectionKey.cancel();
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m19652r(InterfaceC10416p attachment, Throwable th2) {
        AbstractC6405j.m14278f(attachment, "attachment");
        C10410j c10410j = ((C10417q) attachment).f41677c;
        EnumC10415o.Companion.getClass();
        for (EnumC10415o interest : EnumC10415o.AllInterests) {
            c10410j.getClass();
            AbstractC6405j.m14278f(interest, "interest");
            InterfaceC0898k interfaceC0898k = (InterfaceC0898k) C10410j.f41665a[interest.ordinal()].getAndSet(c10410j, null);
            if (interfaceC0898k != null) {
                interfaceC0898k.resumeWith(AbstractC11267qe.m20541a(th2));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: F */
    public final Object m19653F(Selector selector, AbstractC9529c abstractC9529c) throws IOException {
        C10403c c10403c;
        int iSelectNow;
        if (abstractC9529c instanceof C10403c) {
            c10403c = (C10403c) abstractC9529c;
            int i11 = c10403c.f41649L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c10403c.f41649L = i11 - Integer.MIN_VALUE;
            } else {
                c10403c = new C10403c(this, abstractC9529c);
            }
        } else {
            c10403c = new C10403c(this, abstractC9529c);
        }
        Object obj = c10403c.f41652s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c10403c.f41649L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            this.inSelect = true;
            c10403c.f41650e = this;
            c10403c.f41651f = selector;
            c10403c.f41649L = 1;
            if (AbstractC0878d0.m2358P(c10403c) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            selector = c10403c.f41651f;
            this = c10403c.f41650e;
            AbstractC11267qe.m20542b(obj);
        }
        if (this.f41656d.get() == 0) {
            iSelectNow = selector.select(500L);
            this.inSelect = false;
        } else {
            this.inSelect = false;
            this.f41656d.set(0L);
            iSelectNow = selector.selectNow();
        }
        return new Integer(iSelectNow);
    }

    /* JADX INFO: renamed from: J */
    public final Object m19654J(InterfaceC10416p interfaceC10416p, EnumC10415o enumC10415o, AbstractC9529c abstractC9529c) throws IOException {
        C10417q c10417q = (C10417q) interfaceC10416p;
        int iM19677j = c10417q.m19677j();
        int iM19675c = enumC10415o.m19675c();
        if (c10417q.f41676b.get()) {
            throw new IOException("Selectable is already closed");
        }
        if ((iM19677j & iM19675c) == 0) {
            throw new IllegalStateException(("Selectable is invalid state: " + iM19677j + ArcCommonLog.TAG_COMMA + iM19675c).toString());
        }
        C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(abstractC9529c));
        c0904m.m2459p();
        c0904m.m2461s(C10418r.f41678b);
        C10410j c10410j = c10417q.f41677c;
        c10410j.getClass();
        if (!C10410j.f41665a[enumC10415o.ordinal()].compareAndSet(c10410j, null, c0904m)) {
            throw new IllegalStateException("Handler for " + enumC10415o.name() + " is already registered");
        }
        boolean z9 = C0904m.f3956s.get(c0904m) instanceof C0907n;
        Unit unit = Unit.f28134a;
        if (!z9) {
            try {
                if (!this.f41658f.m19664a(c10417q)) {
                    if (c10417q.mo19676B().isOpen()) {
                        throw new ClosedSelectorException();
                    }
                    throw new ClosedChannelException();
                }
                Continuation continuation = (Continuation) ((AtomicReference) this.f41657e.f34309b).getAndSet(null);
                if (continuation != null) {
                    continuation.resumeWith(unit);
                }
                m19655L();
            } catch (Throwable th2) {
                m19652r(c10417q, th2);
            }
        }
        Object objM2458o = c0904m.m2458o();
        return objM2458o == EnumC9174a.COROUTINE_SUSPENDED ? objM2458o : unit;
    }

    /* JADX INFO: renamed from: L */
    public final void m19655L() {
        Selector selector;
        if (this.f41656d.incrementAndGet() == 1 && this.inSelect && (selector = this.selectorRef) != null) {
            selector.wakeup();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.closed = true;
        this.f41658f.m19665b();
        C8114d c8114d = this.f41657e;
        Unit unit = Unit.f28134a;
        Continuation continuation = (Continuation) ((AtomicReference) c8114d.f34309b).getAndSet(null);
        if (continuation == null) {
            m19655L();
        } else {
            continuation.resumeWith(unit);
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f41659s;
    }

    /* JADX INFO: renamed from: j */
    public final void m19656j(Selector selector, InterfaceC10416p interfaceC10416p) {
        AbstractC6405j.m14278f(selector, "selector");
        try {
            SelectableChannel selectableChannelMo19676B = interfaceC10416p.mo19676B();
            SelectionKey selectionKeyKeyFor = selectableChannelMo19676B.keyFor(selector);
            int iM19677j = ((C10417q) interfaceC10416p).m19677j();
            if (selectionKeyKeyFor == null) {
                if (iM19677j != 0) {
                    selectableChannelMo19676B.register(selector, iM19677j, interfaceC10416p);
                }
            } else if (selectionKeyKeyFor.interestOps() != iM19677j) {
                selectionKeyKeyFor.interestOps(iM19677j);
            }
            if (iM19677j != 0) {
                this.f41654b++;
            }
        } catch (Throwable th2) {
            SelectionKey selectionKeyKeyFor2 = interfaceC10416p.mo19676B().keyFor(selector);
            if (selectionKeyKeyFor2 != null) {
                selectionKeyKeyFor2.cancel();
            }
            m19652r(interfaceC10416p, th2);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m19657t(Set set, Set set2) {
        int size = set.size();
        this.f41654b = set2.size() - size;
        this.f41655c = 0;
        if (size > 0) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                SelectionKey key = (SelectionKey) it.next();
                AbstractC6405j.m14278f(key, "key");
                try {
                    int i11 = key.readyOps();
                    int iInterestOps = key.interestOps();
                    Object objAttachment = key.attachment();
                    InterfaceC10416p interfaceC10416p = objAttachment instanceof InterfaceC10416p ? (InterfaceC10416p) objAttachment : null;
                    if (interfaceC10416p == null) {
                        key.cancel();
                        this.f41655c++;
                    } else {
                        C10410j c10410j = ((C10417q) interfaceC10416p).f41677c;
                        EnumC10415o.Companion.getClass();
                        int[] iArr = EnumC10415o.flags;
                        int length = iArr.length;
                        for (int i12 = 0; i12 < length; i12++) {
                            if ((iArr[i12] & i11) != 0) {
                                c10410j.getClass();
                                InterfaceC0898k interfaceC0898k = (InterfaceC0898k) C10410j.f41665a[i12].getAndSet(c10410j, null);
                                if (interfaceC0898k != null) {
                                    interfaceC0898k.resumeWith(Unit.f28134a);
                                }
                            }
                        }
                        int i13 = (~i11) & iInterestOps;
                        if (i13 != iInterestOps) {
                            key.interestOps(i13);
                        }
                        if (i13 != 0) {
                            this.f41654b++;
                        }
                    }
                } catch (Throwable th2) {
                    key.cancel();
                    this.f41655c++;
                    Object objAttachment2 = key.attachment();
                    InterfaceC10416p interfaceC10416p2 = objAttachment2 instanceof InterfaceC10416p ? (InterfaceC10416p) objAttachment2 : null;
                    if (interfaceC10416p2 != null) {
                        m19652r(interfaceC10416p2, th2);
                        key.attach(null);
                    }
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m19658x(C10800o c10800o) {
        SelectionKey selectionKeyKeyFor;
        m19652r(c10800o, new ClosedChannelException());
        Selector selector = this.selectorRef;
        if (selector == null || (selectionKeyKeyFor = c10800o.f43100Q.keyFor(selector)) == null) {
            return;
        }
        selectionKeyKeyFor.cancel();
        m19655L();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: y */
    public final Object m19659y(C10411k c10411k, AbstractC9529c abstractC9529c) {
        C10402b c10402b;
        Object obj;
        if (abstractC9529c instanceof C10402b) {
            c10402b = (C10402b) abstractC9529c;
            int i11 = c10402b.f41644L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c10402b.f41644L = i11 - Integer.MIN_VALUE;
            } else {
                c10402b = new C10402b(this, abstractC9529c);
            }
        } else {
            c10402b = new C10402b(this, abstractC9529c);
        }
        Object obj2 = c10402b.f41647s;
        Object obj3 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c10402b.f41644L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj2);
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C10411k c10411k2 = c10402b.f41646f;
            C10404d c10404d = c10402b.f41645e;
            AbstractC11267qe.m20542b(obj2);
            c10411k = c10411k2;
            this = c10404d;
        }
        do {
            InterfaceC10416p interfaceC10416p = (InterfaceC10416p) c10411k.m19667d();
            if (interfaceC10416p != null) {
                return interfaceC10416p;
            }
            obj = null;
            if (this.closed) {
                return null;
            }
            c10402b.f41645e = this;
            c10402b.f41646f = c10411k;
            c10402b.f41644L = 1;
            C8114d c8114d = this.f41657e;
            if (c10411k.m19666c() && !this.closed) {
                if (!((AtomicReference) c8114d.f34309b).compareAndSet(null, c10402b)) {
                    throw new IllegalStateException("Continuation is already set");
                }
                if ((c10411k.m19666c() && !this.closed) || !((AtomicReference) c8114d.f34309b).compareAndSet(c10402b, null)) {
                    obj = EnumC9174a.COROUTINE_SUSPENDED;
                }
            }
            if (obj == null) {
                obj = Unit.f28134a;
            }
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        } while (obj != obj3);
        return obj3;
    }
}
