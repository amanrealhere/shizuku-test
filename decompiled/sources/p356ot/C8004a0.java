package p356ot;

import g10.C5020e;
import io.ktor.utils.p222io.InterfaceC5793k0;
import java.nio.ByteBuffer;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import p021ay.AbstractC0878d0;
import p021ay.C0868a0;
import p106dy.C4056e;
import p106dy.C4061j;
import p106dy.C4068q;
import p305m7.C7224m;
import p326nt.InterfaceC7650g;
import p474u9.AbstractC10326z6;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11355va;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ot.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8004a0 implements CoroutineScope {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5793k0 f33928a;

    /* JADX INFO: renamed from: b */
    public final CoroutineContext f33929b;

    /* JADX INFO: renamed from: c */
    public final boolean f33930c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC7650g f33931d;

    /* JADX INFO: renamed from: e */
    public final C4061j f33932e;

    /* JADX INFO: renamed from: f */
    public final C5020e f33933f;

    public C8004a0(InterfaceC5793k0 writeChannel, CoroutineContext coroutineContext, InterfaceC7650g interfaceC7650g) {
        AbstractC6405j.m14278f(writeChannel, "writeChannel");
        AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
        this.f33928a = writeChannel;
        this.f33929b = coroutineContext;
        this.f33930c = true;
        this.f33931d = interfaceC7650g;
        this.f33932e = AbstractC10326z6.m19579a(8, 6, null);
        this.f33933f = new C5020e(4);
        AbstractC0878d0.m2344B(this, new C0868a0("ws-writer"), CoroutineStart.ATOMIC, new C7224m(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078 A[Catch: all -> 0x0039, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0032, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:40:0x009f, B:41:0x00b3, B:20:0x004a), top: B:72:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0080 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0032, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:40:0x009f, B:41:0x00b3, B:20:0x004a), top: B:72:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009f A[Catch: all -> 0x0039, TRY_ENTER, TryCatch #1 {all -> 0x0039, blocks: (B:13:0x0032, B:28:0x0070, B:30:0x0078, B:32:0x0080, B:40:0x009f, B:41:0x00b3, B:20:0x004a), top: B:72:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9 A[Catch: CancellationException -> 0x0107, TryCatch #0 {CancellationException -> 0x0107, blocks: (B:46:0x00ce, B:49:0x00d9, B:51:0x00dd, B:56:0x00e7, B:62:0x00f2, B:63:0x0106, B:59:0x00ed, B:54:0x00e3), top: B:70:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e3 A[Catch: CancellationException -> 0x0107, TryCatch #0 {CancellationException -> 0x0107, blocks: (B:46:0x00ce, B:49:0x00d9, B:51:0x00dd, B:56:0x00e7, B:62:0x00f2, B:63:0x0106, B:59:0x00ed, B:54:0x00e3), top: B:70:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ed A[Catch: CancellationException -> 0x0107, TryCatch #0 {CancellationException -> 0x0107, blocks: (B:46:0x00ce, B:49:0x00d9, B:51:0x00dd, B:56:0x00e7, B:62:0x00f2, B:63:0x0106, B:59:0x00ed, B:54:0x00e3), top: B:70:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008e, code lost:
    
        if (r13 == r1) goto L34;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x009f, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r11v0, types: [ot.a0] */
    /* JADX WARN: Type inference failed for: r11v13, types: [ot.a0] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [ot.a0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [ot.a0] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [ot.a0] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x008e -> B:14:0x0035). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m17054a(C8004a0 c8004a0, ByteBuffer byteBuffer, AbstractC9529c abstractC9529c) {
        C8029z c8029z;
        ?? r5;
        C4061j c4061j;
        Object objM11510b;
        boolean z9;
        boolean z11;
        C4056e c4056e;
        C4056e c4056e2;
        Object objM11476c;
        ?? r11;
        ?? r12;
        if (abstractC9529c instanceof C8029z) {
            c8029z = (C8029z) abstractC9529c;
            int i11 = c8029z.f33994M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c8029z.f33994M = i11 - Integer.MIN_VALUE;
            } else {
                c8029z = new C8029z(c8004a0, abstractC9529c);
            }
        } else {
            c8029z = new C8029z(c8004a0, abstractC9529c);
        }
        Object objM17055b = c8029z.f33992H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        ?? r13 = c8029z.f33994M;
        try {
            if (r13 != 0) {
                if (r13 == 1) {
                    c4056e2 = c8029z.f33997s;
                    byteBuffer = c8029z.f33996f;
                    C8004a0 c8004a1 = c8029z.f33995e;
                    AbstractC11267qe.m20542b(objM17055b);
                    r13 = c8004a1;
                    r5 = r13;
                    if (((Boolean) objM17055b).booleanValue()) {
                        objM11476c = c4056e2.m11476c();
                        if (!(objM11476c instanceof AbstractC8013j)) {
                            throw new IllegalArgumentException("unknown message " + objM11476c);
                        }
                        c8029z.f33995e = r13;
                        c8029z.f33996f = byteBuffer;
                        c8029z.f33997s = c4056e2;
                        c8029z.f33994M = 2;
                        objM17055b = r13.m17055b((AbstractC8013j) objM11476c, byteBuffer, c8029z);
                        r12 = r13;
                        try {
                            r13.f33932e.m11493l(th, false);
                            r5 = r13;
                        } catch (Throwable th2) {
                            r13.f33932e.m11493l(AbstractC0878d0.m2359a("WebSocket closed.", null), false);
                            AbstractC11355va.m20601a(r13.f33928a);
                            throw th2;
                        }
                    }
                    r5.f33932e.m11493l(AbstractC0878d0.m2359a("WebSocket closed.", null), false);
                    AbstractC11355va.m20601a(r5.f33928a);
                    c4061j = r5.f33932e;
                    c4061j.mo11472b(null);
                    while (true) {
                        try {
                            objM11510b = C4068q.m11510b(c4061j.mo11471i());
                            if (objM11510b == null) {
                                break;
                            }
                            if (!(objM11510b instanceof C8008e)) {
                                if (objM11510b instanceof C8010g) {
                                    z9 = true;
                                } else {
                                    z9 = objM11510b instanceof C8011h;
                                }
                                if (z9) {
                                    if (objM11510b instanceof C8012i) {
                                        z11 = true;
                                    } else {
                                        z11 = objM11510b instanceof C8007d;
                                    }
                                    if (!z11) {
                                        throw new IllegalArgumentException("unknown message " + objM11510b);
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } catch (CancellationException unused) {
                        }
                    }
                    return Unit.f28134a;
                }
                if (r13 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4056e2 = c8029z.f33997s;
                byteBuffer = c8029z.f33996f;
                C8004a0 c8004a2 = c8029z.f33995e;
                AbstractC11267qe.m20542b(objM17055b);
                r12 = c8004a2;
                ?? r14 = r12;
                c4056e = c4056e2;
                c8004a0 = r14;
                r11 = c8004a0;
                if (!((Boolean) objM17055b).booleanValue()) {
                    c8029z.f33995e = r11;
                    c8029z.f33996f = byteBuffer;
                    c8029z.f33997s = c4056e;
                    c8029z.f33994M = 1;
                    objM17055b = c4056e.m11475a(c8029z);
                    if (objM17055b != enumC9174a) {
                        C4056e c4056e3 = c4056e;
                        r13 = r11;
                        c4056e2 = c4056e3;
                        r5 = r13;
                        if (((Boolean) objM17055b).booleanValue()) {
                            objM11476c = c4056e2.m11476c();
                            if (!(objM11476c instanceof AbstractC8013j)) {
                                throw new IllegalArgumentException("unknown message " + objM11476c);
                            }
                            c8029z.f33995e = r13;
                            c8029z.f33996f = byteBuffer;
                            c8029z.f33997s = c4056e2;
                            c8029z.f33994M = 2;
                            objM17055b = r13.m17055b((AbstractC8013j) objM11476c, byteBuffer, c8029z);
                            r12 = r13;
                            r13.f33932e.m11493l(th, false);
                            r5 = r13;
                        }
                    }
                    return enumC9174a;
                }
                r5 = c8004a0;
                r5.f33932e.m11493l(AbstractC0878d0.m2359a("WebSocket closed.", null), false);
                AbstractC11355va.m20601a(r5.f33928a);
                c4061j = r5.f33932e;
                c4061j.mo11472b(null);
                while (true) {
                    objM11510b = C4068q.m11510b(c4061j.mo11471i());
                    if (objM11510b == null) {
                        break;
                        break;
                    }
                    if (!(objM11510b instanceof C8008e)) {
                        if (objM11510b instanceof C8010g) {
                            z9 = true;
                        } else {
                            z9 = objM11510b instanceof C8011h;
                        }
                        if (z9) {
                            if (objM11510b instanceof C8012i) {
                                z11 = true;
                            } else {
                                z11 = objM11510b instanceof C8007d;
                            }
                            if (!z11) {
                                throw new IllegalArgumentException("unknown message " + objM11510b);
                            }
                        } else {
                            continue;
                        }
                    }
                }
                return Unit.f28134a;
            }
            AbstractC11267qe.m20542b(objM17055b);
            byteBuffer.clear();
            try {
                C4061j c4061j2 = c8004a0.f33932e;
                c4061j2.getClass();
                c4056e = new C4056e(c4061j2);
                r11 = c8004a0;
                c8029z.f33995e = r11;
                c8029z.f33996f = byteBuffer;
                c8029z.f33997s = c4056e;
                c8029z.f33994M = 1;
                objM17055b = c4056e.m11475a(c8029z);
                if (objM17055b != enumC9174a) {
                    C4056e c4056e4 = c4056e;
                    r13 = r11;
                    c4056e2 = c4056e4;
                    r5 = r13;
                    if (((Boolean) objM17055b).booleanValue()) {
                        objM11476c = c4056e2.m11476c();
                        if (!(objM11476c instanceof AbstractC8013j)) {
                            throw new IllegalArgumentException("unknown message " + objM11476c);
                        }
                        c8029z.f33995e = r13;
                        c8029z.f33996f = byteBuffer;
                        c8029z.f33997s = c4056e2;
                        c8029z.f33994M = 2;
                        objM17055b = r13.m17055b((AbstractC8013j) objM11476c, byteBuffer, c8029z);
                        r12 = r13;
                        r13.f33932e.m11493l(th, false);
                        r5 = r13;
                    }
                    r5.f33932e.m11493l(AbstractC0878d0.m2359a("WebSocket closed.", null), false);
                    AbstractC11355va.m20601a(r5.f33928a);
                    c4061j = r5.f33932e;
                    c4061j.mo11472b(null);
                    while (true) {
                        objM11510b = C4068q.m11510b(c4061j.mo11471i());
                        if (objM11510b == null) {
                            break;
                            break;
                        }
                        if (!(objM11510b instanceof C8008e)) {
                            if (objM11510b instanceof C8010g) {
                                z9 = true;
                            } else {
                                z9 = objM11510b instanceof C8011h;
                            }
                            if (z9) {
                                if (objM11510b instanceof C8012i) {
                                    z11 = true;
                                } else {
                                    z11 = objM11510b instanceof C8007d;
                                }
                                if (!z11) {
                                    throw new IllegalArgumentException("unknown message " + objM11510b);
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    return Unit.f28134a;
                }
                return enumC9174a;
            } catch (Throwable th3) {
                r13 = c8004a0;
                th = th3;
                r13.f33932e.m11493l(th, false);
                r5 = r13;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:139:0x022f -> B:141:0x0232). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:17:0x006b
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: b */
    public final java.lang.Object m17055b(p356ot.AbstractC8013j r19, java.nio.ByteBuffer r20, su.AbstractC9529c r21) {
        /*
            Method dump skipped, instruction units count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p356ot.C8004a0.m17055b(ot.j, java.nio.ByteBuffer, su.c):java.lang.Object");
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f33929b;
    }
}
