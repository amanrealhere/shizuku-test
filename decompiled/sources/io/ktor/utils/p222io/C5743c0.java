package io.ktor.utils.p222io;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import io.ktor.utils.p222io.internal.AbstractC5760e;
import io.ktor.utils.p222io.internal.AbstractC5763h;
import io.ktor.utils.p222io.internal.AbstractC5772q;
import io.ktor.utils.p222io.internal.C5756a;
import io.ktor.utils.p222io.internal.C5757b;
import io.ktor.utils.p222io.internal.C5758c;
import io.ktor.utils.p222io.internal.C5759d;
import io.ktor.utils.p222io.internal.C5764i;
import io.ktor.utils.p222io.internal.C5765j;
import io.ktor.utils.p222io.internal.C5766k;
import io.ktor.utils.p222io.internal.C5767l;
import io.ktor.utils.p222io.internal.C5768m;
import io.ktor.utils.p222io.internal.C5769n;
import io.ktor.utils.p222io.internal.C5770o;
import io.ktor.utils.p222io.internal.C5771p;
import io.ktor.utils.p222io.internal.C5774s;
import io.ktor.utils.p222io.internal.C5775t;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6413r;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.Job;
import lt.AbstractC6843a;
import lt.C6845c;
import lt.C6846d;
import mt.AbstractC7309c;
import mt.C7308b;
import p021ay.C0904m;
import p040c0.C1276f0;
import p079d0.C3655l;
import p326nt.InterfaceC7650g;
import p508vs.C10792g;
import p522w9.AbstractC11002ce;
import p522w9.AbstractC11040ee;
import p522w9.AbstractC11078ge;
import p522w9.AbstractC11134je;
import p522w9.AbstractC11244pa;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11355va;
import p545x9.AbstractC11698d8;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;
import ws.C11483k;

/* JADX INFO: renamed from: io.ktor.utils.io.c0 */
/* JADX INFO: loaded from: classes2.dex */
public class C5743c0 implements InterfaceC5745d0, InterfaceC5753h0, InterfaceC5793k0, InterfaceC5809s0, InterfaceC5807r0 {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f26049k = AtomicReferenceFieldUpdater.newUpdater(C5743c0.class, Object.class, "_state");

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f26050l = AtomicReferenceFieldUpdater.newUpdater(C5743c0.class, Object.class, "_closed");

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f26051m = AtomicReferenceFieldUpdater.newUpdater(C5743c0.class, Object.class, "_readOp");

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f26052n = AtomicReferenceFieldUpdater.newUpdater(C5743c0.class, Object.class, "_writeOp");
    private volatile /* synthetic */ Object _closed;
    private volatile /* synthetic */ Object _readOp;
    private volatile /* synthetic */ Object _state;
    volatile /* synthetic */ Object _writeOp;
    private volatile Job attachedJob;

    /* JADX INFO: renamed from: b */
    public final boolean f26053b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7650g f26054c;

    /* JADX INFO: renamed from: d */
    public final int f26055d;

    /* JADX INFO: renamed from: e */
    public int f26056e;

    /* JADX INFO: renamed from: f */
    public int f26057f;

    /* JADX INFO: renamed from: g */
    public final C5764i f26058g;

    /* JADX INFO: renamed from: h */
    public final C5757b f26059h;

    /* JADX INFO: renamed from: i */
    public final C5757b f26060i;

    /* JADX INFO: renamed from: j */
    public final C5741b0 f26061j;
    private volatile AbstractC5760e joining;
    private volatile long totalBytesRead;
    private volatile long totalBytesWritten;
    private volatile int writeSuspensionSize;

    public C5743c0(boolean z9) {
        this(z9, AbstractC5763h.f26122c, 8);
    }

    /* JADX INFO: renamed from: D */
    public static int m13269D(C5743c0 c5743c0, C7308b c7308b) {
        int iM13369h;
        boolean z9;
        int i11 = c7308b.f29798e - c7308b.f29796c;
        int i12 = 0;
        do {
            ByteBuffer byteBufferM13306b0 = c5743c0.m13306b0();
            if (byteBufferM13306b0 == null) {
                z9 = false;
                iM13369h = 0;
            } else {
                C5774s c5774s = ((AbstractC5772q) c5743c0._state).f26140b;
                try {
                    if (c5774s._availableForRead$internal == 0) {
                        c5743c0.m13300X();
                        c5743c0.m13311e0();
                        z9 = false;
                        iM13369h = 0;
                    } else {
                        int i13 = c7308b.f29798e - c7308b.f29796c;
                        iM13369h = c5774s.m13369h(Math.min(byteBufferM13306b0.remaining(), Math.min(i13, i11)));
                        if (iM13369h <= 0) {
                            z9 = false;
                        } else {
                            if (i13 < byteBufferM13306b0.remaining()) {
                                byteBufferM13306b0.limit(byteBufferM13306b0.position() + i13);
                            }
                            AbstractC11002ce.m20353a(c7308b, byteBufferM13306b0);
                            c5743c0.m13319k(byteBufferM13306b0, c5774s, iM13369h);
                            z9 = true;
                        }
                        c5743c0.m13300X();
                        c5743c0.m13311e0();
                    }
                } catch (Throwable th2) {
                    c5743c0.m13300X();
                    c5743c0.m13311e0();
                    throw th2;
                }
            }
            i12 += iM13369h;
            i11 -= iM13369h;
            if (!z9 || c7308b.f29798e <= c7308b.f29796c) {
                break;
            }
        } while (((AbstractC5772q) c5743c0._state).f26140b._availableForRead$internal > 0);
        return i12;
    }

    /* JADX INFO: renamed from: e */
    public static final C5758c m13270e(C5743c0 c5743c0) {
        return (C5758c) c5743c0._closed;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h0 */
    public static Object m13273h0(C5743c0 c5743c0, int i11, Function1 block, AbstractC9529c abstractC9529c) {
        C5808s c5808s;
        int i12;
        int iPosition;
        boolean z9;
        if (abstractC9529c instanceof C5808s) {
            c5808s = (C5808s) abstractC9529c;
            int i13 = c5808s.f26271M;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c5808s.f26271M = i13 - Integer.MIN_VALUE;
            } else {
                c5808s = new C5808s(c5743c0, abstractC9529c);
            }
        } else {
            c5808s = new C5808s(c5743c0, abstractC9529c);
        }
        Object obj = c5808s.f26269H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i14 = c5808s.f26271M;
        if (i14 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (i11 <= 0) {
                throw new IllegalArgumentException("min should be positive");
            }
            if (i11 > 4088) {
                throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Min(", ") should'nt be greater than (4088)").toString());
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i15 = c5808s.f26274s;
            Function1 function1 = c5808s.f26273f;
            C5743c0 c5743c1 = c5808s.f26272e;
            AbstractC11267qe.m20542b(obj);
            i11 = i15;
            c5743c0 = c5743c1;
            block = function1;
        }
        do {
            c5743c0.getClass();
            AbstractC6405j.m14278f(block, "block");
            if (i11 <= 0) {
                throw new IllegalArgumentException("min should be positive");
            }
            if (i11 > 4088) {
                throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Min(", ") shouldn't be greater than 4088").toString());
            }
            ByteBuffer byteBufferM13308c0 = c5743c0.m13308c0();
            C5774s c5774s = ((AbstractC5772q) c5743c0._state).f26140b;
            try {
                C5758c c5758c = (C5758c) c5743c0._closed;
                if (c5758c != null) {
                    AbstractC11244pa.m20523a(c5758c.m13348a());
                    throw null;
                }
                do {
                    i12 = c5774s._availableForWrite$internal;
                    iPosition = 0;
                    if (i12 < i11) {
                        i12 = 0;
                        break;
                    }
                } while (!C5774s.f26144c.compareAndSet(c5774s, i12, 0));
                if (i12 <= 0) {
                    z9 = false;
                } else {
                    c5743c0.m13343z(byteBufferM13308c0, c5743c0.f26057f, i12);
                    int iPosition2 = byteBufferM13308c0.position();
                    int iLimit = byteBufferM13308c0.limit();
                    block.invoke(byteBufferM13308c0);
                    if (iLimit != byteBufferM13308c0.limit()) {
                        throw new IllegalStateException("Buffer limit modified");
                    }
                    iPosition = byteBufferM13308c0.position() - iPosition2;
                    if (iPosition < 0) {
                        throw new IllegalStateException("Position has been moved backward: pushback is not supported");
                    }
                    if (iPosition < 0) {
                        throw new IllegalStateException();
                    }
                    c5743c0.m13321l(byteBufferM13308c0, c5774s, iPosition);
                    if (iPosition < i12) {
                        c5774s.m13362a(i12 - iPosition);
                    }
                    z9 = true;
                }
                if (c5774s.m13365d() || c5743c0.f26053b) {
                    c5743c0.m13334s(1);
                }
                c5743c0.m13301Y();
                c5743c0.m13311e0();
                if (!z9) {
                    iPosition = -1;
                }
                if (iPosition >= 0) {
                    return Unit.f28134a;
                }
                c5808s.f26272e = c5743c0;
                c5808s.f26273f = block;
                c5808s.f26274s = i11;
                c5808s.f26271M = 1;
            } catch (Throwable th2) {
                if (c5774s.m13365d() || c5743c0.f26053b) {
                    c5743c0.m13334s(1);
                }
                c5743c0.m13301Y();
                c5743c0.m13311e0();
                throw th2;
            }
        } while (c5743c0.m13317j(i11, block, c5808s) != enumC9174a);
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c7, code lost:
    
        if (r6.m13338u0(r7, r0) == r1) goto L45;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c7 -> B:46:0x00ca). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m13274l0(C5743c0 c5743c0, byte b9, AbstractC9529c abstractC9529c) throws Throwable {
        C5810t c5810t;
        C5774s c5774s;
        ByteBuffer buffer;
        byte b11;
        int i11;
        Throwable th2;
        C5743c0 c5743c1;
        if (abstractC9529c instanceof C5810t) {
            c5810t = (C5810t) abstractC9529c;
            int i12 = c5810t.f26279X;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c5810t.f26279X = i12 - Integer.MIN_VALUE;
            } else {
                c5810t = new C5810t(c5743c0, abstractC9529c);
            }
        } else {
            c5810t = new C5810t(c5743c0, abstractC9529c);
        }
        Object obj = c5810t.f26277M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        switch (c5810t.f26279X) {
            case 0:
                AbstractC11267qe.m20542b(obj);
                c5743c0.getClass();
                ByteBuffer byteBufferM13308c0 = c5743c0.m13308c0();
                C5774s c5774s2 = ((AbstractC5772q) c5743c0._state).f26140b;
                if (!c5774s2.m13372k(1)) {
                    c5774s = c5774s2;
                    buffer = byteBufferM13308c0;
                    b11 = b9;
                    i11 = 1;
                    try {
                        c5810t.f26281f = c5774s;
                        c5810t.f26282s = c5743c0;
                        c5810t.f26275H = buffer;
                        c5810t.f26280e = b11;
                        c5810t.f26276L = i11;
                        c5810t.f26279X = 5;
                    } catch (Throwable th3) {
                        c5743c1 = c5743c0;
                        th2 = th3;
                        c5743c1.m13301Y();
                        c5743c1.m13311e0();
                        throw th2;
                    }
                    break;
                } else {
                    c5743c0.m13343z(byteBufferM13308c0, c5743c0.f26057f, 1);
                    if (byteBufferM13308c0.remaining() < 1) {
                        byteBufferM13308c0.limit(byteBufferM13308c0.capacity());
                        byteBufferM13308c0.put(b9);
                        c5743c0.m13322m(byteBufferM13308c0);
                    } else {
                        byteBufferM13308c0.put(b9);
                    }
                    c5743c0.m13321l(byteBufferM13308c0, c5774s2, 1);
                    if (c5774s2.m13365d() || c5743c0.f26053b) {
                        c5743c0.m13334s(1);
                    }
                    c5743c0.m13301Y();
                    c5743c0.m13311e0();
                }
                return Unit.f28134a;
            case 1:
            case 2:
            case 3:
            case 6:
            case 7:
                AbstractC11267qe.m20542b(obj);
                return Unit.f28134a;
            case 4:
                byte b12 = c5810t.f26280e;
                C5743c0 c5743c2 = c5810t.f26282s;
                if (c5810t.f26281f != null) {
                    throw new ClassCastException();
                }
                AbstractC11267qe.m20542b(obj);
                while (((AbstractC5772q) c5743c2._state) != C5770o.f26137c) {
                    c5810t.f26281f = null;
                    c5810t.f26282s = c5743c2;
                    c5810t.f26280e = b12;
                    c5810t.f26279X = 4;
                    if (c5743c2.m13338u0(1, c5810t) == enumC9174a) {
                        return enumC9174a;
                    }
                }
                throw null;
            case 5:
                int i13 = c5810t.f26276L;
                byte b13 = c5810t.f26280e;
                buffer = c5810t.f26275H;
                c5743c1 = c5810t.f26282s;
                c5774s = c5810t.f26281f;
                try {
                    AbstractC11267qe.m20542b(obj);
                    b11 = b13;
                    i11 = i13;
                    c5743c0 = c5743c1;
                    c5743c0.getClass();
                    if (c5774s.m13372k(i11)) {
                        AbstractC6405j.m14278f(buffer, "buffer");
                        c5743c0.m13343z(buffer, c5743c0.f26057f, i11);
                        if (buffer.remaining() < i11) {
                            buffer.limit(buffer.capacity());
                            buffer.put(b11);
                            c5743c0.m13322m(buffer);
                        } else {
                            buffer.put(b11);
                        }
                        c5743c0.m13321l(buffer, c5774s, i11);
                        if (c5774s.m13365d() || c5743c0.f26053b) {
                            c5743c0.m13334s(1);
                        }
                        c5743c0.m13301Y();
                        c5743c0.m13311e0();
                        return Unit.f28134a;
                    }
                    c5810t.f26281f = c5774s;
                    c5810t.f26282s = c5743c0;
                    c5810t.f26275H = buffer;
                    c5810t.f26280e = b11;
                    c5810t.f26276L = i11;
                    c5810t.f26279X = 5;
                } catch (Throwable th4) {
                    th2 = th4;
                    c5743c1.m13301Y();
                    c5743c1.m13311e0();
                    throw th2;
                }
                break;
            case 8:
                byte b14 = c5810t.f26280e;
                C5743c0 c5743c3 = c5810t.f26282s;
                if (c5810t.f26281f != null) {
                    throw new ClassCastException();
                }
                AbstractC11267qe.m20542b(obj);
                while (((AbstractC5772q) c5743c3._state) != C5770o.f26137c) {
                    c5810t.f26281f = null;
                    c5810t.f26282s = c5743c3;
                    c5810t.f26275H = null;
                    c5810t.f26280e = b14;
                    c5810t.f26279X = 8;
                    if (c5743c3.m13338u0(1, c5810t) == enumC9174a) {
                        return enumC9174a;
                    }
                }
                throw null;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c3, code lost:
    
        if (r7.m13338u0(r4, r0) == r1) goto L45;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c3 -> B:46:0x00c6). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m13275t0(C5743c0 c5743c0, short s5, AbstractC9529c abstractC9529c) throws Throwable {
        C5817y c5817y;
        int i11;
        C5774s c5774s;
        ByteBuffer buffer;
        Throwable th2;
        C5743c0 c5743c1;
        if (abstractC9529c instanceof C5817y) {
            c5817y = (C5817y) abstractC9529c;
            int i12 = c5817y.f26315X;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c5817y.f26315X = i12 - Integer.MIN_VALUE;
            } else {
                c5817y = new C5817y(c5743c0, abstractC9529c);
            }
        } else {
            c5817y = new C5817y(c5743c0, abstractC9529c);
        }
        Object obj = c5817y.f26313M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        switch (c5817y.f26315X) {
            case 0:
                AbstractC11267qe.m20542b(obj);
                ByteBuffer byteBufferM13308c0 = c5743c0.m13308c0();
                C5774s c5774s2 = ((AbstractC5772q) c5743c0._state).f26140b;
                i11 = 2;
                if (!c5774s2.m13372k(2)) {
                    c5774s = c5774s2;
                    buffer = byteBufferM13308c0;
                    try {
                        c5817y.f26317f = c5774s;
                        c5817y.f26318s = c5743c0;
                        c5817y.f26311H = buffer;
                        c5817y.f26316e = s5;
                        c5817y.f26312L = i11;
                        c5817y.f26315X = 5;
                    } catch (Throwable th3) {
                        c5743c1 = c5743c0;
                        th2 = th3;
                        c5743c1.m13301Y();
                        c5743c1.m13311e0();
                        throw th2;
                    }
                    break;
                } else {
                    c5743c0.m13343z(byteBufferM13308c0, c5743c0.f26057f, 2);
                    if (byteBufferM13308c0.remaining() < 2) {
                        byteBufferM13308c0.limit(byteBufferM13308c0.capacity());
                        byteBufferM13308c0.putShort(s5);
                        c5743c0.m13322m(byteBufferM13308c0);
                    } else {
                        byteBufferM13308c0.putShort(s5);
                    }
                    c5743c0.m13321l(byteBufferM13308c0, c5774s2, 2);
                    if (c5774s2.m13365d() || c5743c0.f26053b) {
                        c5743c0.m13334s(1);
                    }
                    c5743c0.m13301Y();
                    c5743c0.m13311e0();
                }
                return Unit.f28134a;
            case 1:
            case 2:
            case 3:
            case 6:
            case 7:
                AbstractC11267qe.m20542b(obj);
                return Unit.f28134a;
            case 4:
                short s6 = c5817y.f26316e;
                C5743c0 c5743c2 = c5817y.f26318s;
                if (c5817y.f26317f != null) {
                    throw new ClassCastException();
                }
                AbstractC11267qe.m20542b(obj);
                while (((AbstractC5772q) c5743c2._state) != C5770o.f26137c) {
                    c5817y.f26317f = null;
                    c5817y.f26318s = c5743c2;
                    c5817y.f26316e = s6;
                    c5817y.f26315X = 4;
                    if (c5743c2.m13338u0(1, c5817y) == enumC9174a) {
                        return enumC9174a;
                    }
                }
                throw null;
            case 5:
                int i13 = c5817y.f26312L;
                s5 = c5817y.f26316e;
                buffer = c5817y.f26311H;
                c5743c1 = c5817y.f26318s;
                c5774s = c5817y.f26317f;
                try {
                    AbstractC11267qe.m20542b(obj);
                    i11 = i13;
                    c5743c0 = c5743c1;
                    c5743c0.getClass();
                    if (c5774s.m13372k(i11)) {
                        AbstractC6405j.m14278f(buffer, "buffer");
                        c5743c0.m13343z(buffer, c5743c0.f26057f, i11);
                        if (buffer.remaining() < i11) {
                            buffer.limit(buffer.capacity());
                            buffer.putShort(s5);
                            c5743c0.m13322m(buffer);
                        } else {
                            buffer.putShort(s5);
                        }
                        c5743c0.m13321l(buffer, c5774s, i11);
                        if (c5774s.m13365d() || c5743c0.f26053b) {
                            c5743c0.m13334s(1);
                        }
                        c5743c0.m13301Y();
                        c5743c0.m13311e0();
                        return Unit.f28134a;
                    }
                    c5817y.f26317f = c5774s;
                    c5817y.f26318s = c5743c0;
                    c5817y.f26311H = buffer;
                    c5817y.f26316e = s5;
                    c5817y.f26312L = i11;
                    c5817y.f26315X = 5;
                } catch (Throwable th4) {
                    th2 = th4;
                    c5743c1.m13301Y();
                    c5743c1.m13311e0();
                    throw th2;
                }
                break;
            case 8:
                short s11 = c5817y.f26316e;
                C5743c0 c5743c3 = c5817y.f26318s;
                if (c5817y.f26317f != null) {
                    throw new ClassCastException();
                }
                AbstractC11267qe.m20542b(obj);
                while (((AbstractC5772q) c5743c3._state) != C5770o.f26137c) {
                    c5817y.f26317f = null;
                    c5817y.f26318s = c5743c3;
                    c5817y.f26311H = null;
                    c5817y.f26316e = s11;
                    c5817y.f26315X = 8;
                    if (c5743c3.m13338u0(1, c5817y) == enumC9174a) {
                        return enumC9174a;
                    }
                }
                throw null;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00db  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:67:0x0111 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0126  */
    /* JADX WARN: Code duplicated, block: B:75:0x0136  */
    /* JADX WARN: Code duplicated, block: B:79:0x013e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:81:0x0142  */
    /* JADX WARN: Code duplicated, block: B:94:0x0163  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Serializable, vs.g] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v6, types: [kotlin.jvm.functions.Function2] */
    /* JADX INFO: renamed from: x */
    public static Object m13276x(C5743c0 c5743c0, C10792g c10792g, AbstractC9529c abstractC9529c) throws Throwable {
        C5746e c5746e;
        C6415t c6415t;
        C5743c0 c5743c1;
        Throwable th2;
        C5743c0 c5743c2;
        ?? r5;
        C6415t c6415t2;
        C6415t c6415t3;
        ?? r11;
        Throwable thM13337u;
        C5743c0 c5743c3;
        Throwable th3;
        Object objInvoke;
        C6415t c6415t4;
        C6415t c6415t5;
        Object objInvoke2;
        Object objInvoke3;
        AbstractC5772q abstractC5772q;
        AbstractC5772q abstractC5772q2;
        C5775t c5775t = C5775t.f26147b;
        if (abstractC9529c instanceof C5746e) {
            c5746e = (C5746e) abstractC9529c;
            int i11 = c5746e.f26072X;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5746e.f26072X = i11 - Integer.MIN_VALUE;
            } else {
                c5746e = new C5746e(c5743c0, abstractC9529c);
            }
        } else {
            c5746e = new C5746e(c5743c0, abstractC9529c);
        }
        Object obj = c5746e.f26070M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        boolean z9 = true;
        switch (c5746e.f26072X) {
            case 0:
                AbstractC11267qe.m20542b(obj);
                Throwable thM13337u2 = c5743c0.m13337u();
                if (thM13337u2 != null) {
                    C5759d c5759d = new C5759d(thM13337u2);
                    c5746e.f26072X = 1;
                    Object objInvoke4 = c10792g.invoke(c5759d, c5746e);
                    if (objInvoke4 != enumC9174a) {
                        return objInvoke4;
                    }
                } else {
                    if (((AbstractC5772q) c5743c0._state) != C5770o.f26137c) {
                        c6415t = new C6415t();
                        if (c5743c0.m13306b0() != null) {
                            try {
                                if (((AbstractC5772q) c5743c0._state).f26140b._availableForRead$internal == 0) {
                                    c5743c0.m13300X();
                                    c5743c0.m13311e0();
                                } else {
                                    c5746e.f26073e = c5743c0;
                                    c5746e.f26074f = c10792g;
                                    c5746e.f26075s = c6415t;
                                    c5746e.f26068H = c5743c0;
                                    c5746e.f26069L = c6415t;
                                    c5746e.f26072X = 3;
                                    Object objInvoke5 = c10792g.invoke(c5743c0, c5746e);
                                    if (objInvoke5 != enumC9174a) {
                                        c5743c2 = c5743c0;
                                        r5 = c10792g;
                                        c5743c1 = c5743c2;
                                        c6415t2 = c6415t;
                                        obj = objInvoke5;
                                        c6415t3 = c6415t2;
                                        c6415t2.f28155a = obj;
                                        c5743c1.m13300X();
                                        c5743c1.m13311e0();
                                        c6415t = c6415t3;
                                        r11 = r5;
                                        c5743c0 = c5743c2;
                                        if (!z9) {
                                            thM13337u = c5743c0.m13337u();
                                            if (thM13337u != null) {
                                                C5759d c5759d2 = new C5759d(thM13337u);
                                                c5746e.f26073e = null;
                                                c5746e.f26074f = null;
                                                c5746e.f26075s = null;
                                                c5746e.f26068H = null;
                                                c5746e.f26069L = null;
                                                c5746e.f26072X = 4;
                                                objInvoke3 = r11.invoke(c5759d2, c5746e);
                                                if (objInvoke3 != enumC9174a) {
                                                    return objInvoke3;
                                                }
                                            } else if (((AbstractC5772q) c5743c0._state) == C5770o.f26137c) {
                                                c5746e.f26073e = null;
                                                c5746e.f26074f = null;
                                                c5746e.f26075s = null;
                                                c5746e.f26068H = null;
                                                c5746e.f26069L = null;
                                                c5746e.f26072X = 5;
                                                objInvoke2 = r11.invoke(c5775t, c5746e);
                                                if (objInvoke2 != enumC9174a) {
                                                    return objInvoke2;
                                                }
                                            } else {
                                                try {
                                                    c5746e.f26073e = c5743c0;
                                                    c5746e.f26074f = c6415t;
                                                    c5746e.f26075s = c6415t;
                                                    c5746e.f26068H = null;
                                                    c5746e.f26069L = null;
                                                    c5746e.f26072X = 6;
                                                    objInvoke = r11.invoke(c5743c0, c5746e);
                                                    if (objInvoke != enumC9174a) {
                                                        c5743c3 = c5743c0;
                                                        c6415t4 = c6415t;
                                                        obj = objInvoke;
                                                        c6415t5 = c6415t4;
                                                        c6415t4.f28155a = obj;
                                                        abstractC5772q2 = (AbstractC5772q) c5743c3._state;
                                                        if (!abstractC5772q2.mo13355a() && abstractC5772q2 != C5770o.f26137c) {
                                                            if ((abstractC5772q2 instanceof C5768m) || (abstractC5772q2 instanceof C5769n)) {
                                                                c5743c3.m13300X();
                                                            }
                                                            c5743c3.m13311e0();
                                                        }
                                                        c6415t = c6415t5;
                                                    }
                                                } catch (Throwable th4) {
                                                    c5743c3 = c5743c0;
                                                    th3 = th4;
                                                    abstractC5772q = (AbstractC5772q) c5743c3._state;
                                                    if (!abstractC5772q.mo13355a()) {
                                                        if (abstractC5772q instanceof C5768m) {
                                                            c5743c3.m13300X();
                                                        } else {
                                                            c5743c3.m13300X();
                                                        }
                                                        c5743c3.m13311e0();
                                                    }
                                                    throw th3;
                                                }
                                            }
                                        }
                                        return c6415t.f28155a;
                                    }
                                }
                            } catch (Throwable th5) {
                                c5743c1 = c5743c0;
                                th2 = th5;
                                c5743c1.m13300X();
                                c5743c1.m13311e0();
                                throw th2;
                            }
                        }
                        z9 = false;
                        r11 = c10792g;
                        if (!z9) {
                            thM13337u = c5743c0.m13337u();
                            if (thM13337u != null) {
                                C5759d c5759d3 = new C5759d(thM13337u);
                                c5746e.f26073e = null;
                                c5746e.f26074f = null;
                                c5746e.f26075s = null;
                                c5746e.f26068H = null;
                                c5746e.f26069L = null;
                                c5746e.f26072X = 4;
                                objInvoke3 = r11.invoke(c5759d3, c5746e);
                                if (objInvoke3 != enumC9174a) {
                                    return objInvoke3;
                                }
                            } else if (((AbstractC5772q) c5743c0._state) == C5770o.f26137c) {
                                c5746e.f26073e = null;
                                c5746e.f26074f = null;
                                c5746e.f26075s = null;
                                c5746e.f26068H = null;
                                c5746e.f26069L = null;
                                c5746e.f26072X = 5;
                                objInvoke2 = r11.invoke(c5775t, c5746e);
                                if (objInvoke2 != enumC9174a) {
                                    return objInvoke2;
                                }
                            } else {
                                c5746e.f26073e = c5743c0;
                                c5746e.f26074f = c6415t;
                                c5746e.f26075s = c6415t;
                                c5746e.f26068H = null;
                                c5746e.f26069L = null;
                                c5746e.f26072X = 6;
                                objInvoke = r11.invoke(c5743c0, c5746e);
                                if (objInvoke != enumC9174a) {
                                    c5743c3 = c5743c0;
                                    c6415t4 = c6415t;
                                    obj = objInvoke;
                                    c6415t5 = c6415t4;
                                    c6415t4.f28155a = obj;
                                    abstractC5772q2 = (AbstractC5772q) c5743c3._state;
                                    if (!abstractC5772q2.mo13355a()) {
                                        if (abstractC5772q2 instanceof C5768m) {
                                            c5743c3.m13300X();
                                        } else {
                                            c5743c3.m13300X();
                                        }
                                        c5743c3.m13311e0();
                                    }
                                    c6415t = c6415t5;
                                }
                            }
                        }
                        return c6415t.f28155a;
                    }
                    c5746e.f26072X = 2;
                    Object objInvoke6 = c10792g.invoke(c5775t, c5746e);
                    if (objInvoke6 != enumC9174a) {
                        return objInvoke6;
                    }
                }
                return enumC9174a;
            case 1:
                AbstractC11267qe.m20542b(obj);
                return obj;
            case 2:
                AbstractC11267qe.m20542b(obj);
                return obj;
            case 3:
                c6415t2 = c5746e.f26069L;
                c5743c1 = c5746e.f26068H;
                c6415t3 = c5746e.f26075s;
                Function2 function2 = (Function2) c5746e.f26074f;
                c5743c2 = c5746e.f26073e;
                try {
                    AbstractC11267qe.m20542b(obj);
                    r5 = function2;
                    c6415t2.f28155a = obj;
                    c5743c1.m13300X();
                    c5743c1.m13311e0();
                    c6415t = c6415t3;
                    r11 = r5;
                    c5743c0 = c5743c2;
                    if (!z9) {
                        thM13337u = c5743c0.m13337u();
                        if (thM13337u != null) {
                            C5759d c5759d4 = new C5759d(thM13337u);
                            c5746e.f26073e = null;
                            c5746e.f26074f = null;
                            c5746e.f26075s = null;
                            c5746e.f26068H = null;
                            c5746e.f26069L = null;
                            c5746e.f26072X = 4;
                            objInvoke3 = r11.invoke(c5759d4, c5746e);
                            if (objInvoke3 != enumC9174a) {
                                return objInvoke3;
                            }
                        } else if (((AbstractC5772q) c5743c0._state) == C5770o.f26137c) {
                            c5746e.f26073e = null;
                            c5746e.f26074f = null;
                            c5746e.f26075s = null;
                            c5746e.f26068H = null;
                            c5746e.f26069L = null;
                            c5746e.f26072X = 5;
                            objInvoke2 = r11.invoke(c5775t, c5746e);
                            if (objInvoke2 != enumC9174a) {
                                return objInvoke2;
                            }
                        } else {
                            c5746e.f26073e = c5743c0;
                            c5746e.f26074f = c6415t;
                            c5746e.f26075s = c6415t;
                            c5746e.f26068H = null;
                            c5746e.f26069L = null;
                            c5746e.f26072X = 6;
                            objInvoke = r11.invoke(c5743c0, c5746e);
                            if (objInvoke != enumC9174a) {
                                c5743c3 = c5743c0;
                                c6415t4 = c6415t;
                                obj = objInvoke;
                                c6415t5 = c6415t4;
                                c6415t4.f28155a = obj;
                                abstractC5772q2 = (AbstractC5772q) c5743c3._state;
                                if (!abstractC5772q2.mo13355a()) {
                                    if (abstractC5772q2 instanceof C5768m) {
                                        c5743c3.m13300X();
                                    } else {
                                        c5743c3.m13300X();
                                    }
                                    c5743c3.m13311e0();
                                }
                                c6415t = c6415t5;
                            }
                        }
                        return enumC9174a;
                    }
                    return c6415t.f28155a;
                } catch (Throwable th6) {
                    th2 = th6;
                    c5743c1.m13300X();
                    c5743c1.m13311e0();
                    throw th2;
                }
            case 4:
                AbstractC11267qe.m20542b(obj);
                return obj;
            case 5:
                AbstractC11267qe.m20542b(obj);
                return obj;
            case 6:
                c6415t4 = c5746e.f26075s;
                c6415t5 = (C6415t) c5746e.f26074f;
                c5743c3 = c5746e.f26073e;
                try {
                    AbstractC11267qe.m20542b(obj);
                    c6415t4.f28155a = obj;
                    abstractC5772q2 = (AbstractC5772q) c5743c3._state;
                    if (!abstractC5772q2.mo13355a()) {
                        if (abstractC5772q2 instanceof C5768m) {
                            c5743c3.m13300X();
                        } else {
                            c5743c3.m13300X();
                        }
                        c5743c3.m13311e0();
                    }
                    c6415t = c6415t5;
                    return c6415t.f28155a;
                } catch (Throwable th7) {
                    th3 = th7;
                    abstractC5772q = (AbstractC5772q) c5743c3._state;
                    if (!abstractC5772q.mo13355a() && abstractC5772q != C5770o.f26137c) {
                        if ((abstractC5772q instanceof C5768m) || (abstractC5772q instanceof C5769n)) {
                            c5743c3.m13300X();
                        }
                        c5743c3.m13311e0();
                    }
                    throw th3;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: y */
    public static Object m13277y(C5743c0 c5743c0, ByteBuffer byteBuffer, long j11, long j12, long j13, AbstractC9529c abstractC9529c) {
        C5748f c5748f;
        C6413r c6413r;
        if (abstractC9529c instanceof C5748f) {
            c5748f = (C5748f) abstractC9529c;
            int i11 = c5748f.f26077H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5748f.f26077H = i11 - Integer.MIN_VALUE;
            } else {
                c5748f = new C5748f(c5743c0, abstractC9529c);
            }
        } else {
            c5748f = new C5748f(c5743c0, abstractC9529c);
        }
        Object obj = c5748f.f26079f;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5748f.f26077H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C6413r c6413r2 = new C6413r();
            int i13 = (int) (j12 <= 4088 ? j12 : 4088L);
            try {
                Function1 c3655l = new C3655l(j13, byteBuffer, j11, c6413r2);
                c5748f.f26078e = c6413r2;
                c5748f.f26077H = 1;
                if (c5743c0.m13278A(i13, c3655l, c5748f) == obj2) {
                    return obj2;
                }
            } catch (EOFException unused) {
            }
            c6413r = c6413r2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6413r = c5748f.f26078e;
            try {
                AbstractC11267qe.m20542b(obj);
            } catch (EOFException unused2) {
            }
        }
        return new Long(c6413r.f28153a);
    }

    /* JADX INFO: renamed from: A */
    public final Object m13278A(int i11, Function1 function1, AbstractC9529c abstractC9529c) throws EOFException {
        int i12;
        Unit unit = Unit.f28134a;
        if (i11 < 0) {
            throw new IllegalArgumentException("min should be positive or zero");
        }
        ByteBuffer byteBufferM13306b0 = m13306b0();
        boolean z9 = false;
        if (byteBufferM13306b0 != null) {
            C5774s c5774s = ((AbstractC5772q) this._state).f26140b;
            try {
                if (c5774s._availableForRead$internal != 0 && (i12 = c5774s._availableForRead$internal) > 0 && i12 >= i11) {
                    int iPosition = byteBufferM13306b0.position();
                    int iLimit = byteBufferM13306b0.limit();
                    function1.invoke(byteBufferM13306b0);
                    if (iLimit != byteBufferM13306b0.limit()) {
                        throw new IllegalStateException("Buffer limit modified.");
                    }
                    int iPosition2 = byteBufferM13306b0.position() - iPosition;
                    if (iPosition2 < 0) {
                        throw new IllegalStateException("Position has been moved backward: pushback is not supported.");
                    }
                    if (!c5774s.m13370i(iPosition2)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    m13319k(byteBufferM13306b0, c5774s, iPosition2);
                    z9 = true;
                }
                m13300X();
                m13311e0();
            } catch (Throwable th2) {
                m13300X();
                m13311e0();
                throw th2;
            }
        }
        if (!z9) {
            if (m13339v() && i11 > 0) {
                throw new EOFException(AbstractC8471a.m17546g(i11, "Got EOF but at least ", " bytes were expected"));
            }
            Object objM13287K = m13287K(i11, function1, abstractC9529c);
            if (objM13287K == EnumC9174a.COROUTINE_SUSPENDED) {
                return objM13287K;
            }
        }
        return unit;
    }

    /* JADX INFO: renamed from: B */
    public final int m13279B(int i11, int i12, byte[] bArr) {
        ByteBuffer byteBufferM13306b0 = m13306b0();
        int i13 = 0;
        if (byteBufferM13306b0 == null) {
            return 0;
        }
        C5774s c5774s = ((AbstractC5772q) this._state).f26140b;
        try {
            if (c5774s._availableForRead$internal != 0) {
                int iCapacity = byteBufferM13306b0.capacity() - this.f26055d;
                while (true) {
                    int i14 = i12 - i13;
                    if (i14 == 0) {
                        break;
                    }
                    int i15 = this.f26056e;
                    int iM13369h = c5774s.m13369h(Math.min(iCapacity - i15, i14));
                    if (iM13369h == 0) {
                        break;
                    }
                    byteBufferM13306b0.limit(i15 + iM13369h);
                    byteBufferM13306b0.position(i15);
                    byteBufferM13306b0.get(bArr, i11 + i13, iM13369h);
                    m13319k(byteBufferM13306b0, c5774s, iM13369h);
                    i13 += iM13369h;
                }
            }
            return i13;
        } finally {
            m13300X();
            m13311e0();
        }
    }

    /* JADX INFO: renamed from: C */
    public final int m13280C(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM13306b0 = m13306b0();
        int i11 = 0;
        if (byteBufferM13306b0 == null) {
            return 0;
        }
        C5774s c5774s = ((AbstractC5772q) this._state).f26140b;
        try {
            if (c5774s._availableForRead$internal != 0) {
                int iCapacity = byteBufferM13306b0.capacity() - this.f26055d;
                while (true) {
                    int iRemaining = byteBuffer.remaining();
                    if (iRemaining == 0) {
                        break;
                    }
                    int i12 = this.f26056e;
                    int iM13369h = c5774s.m13369h(Math.min(iCapacity - i12, iRemaining));
                    if (iM13369h == 0) {
                        break;
                    }
                    byteBufferM13306b0.limit(i12 + iM13369h);
                    byteBufferM13306b0.position(i12);
                    byteBuffer.put(byteBufferM13306b0);
                    m13319k(byteBufferM13306b0, c5774s, iM13369h);
                    i11 += iM13369h;
                }
            }
            return i11;
        } finally {
            m13300X();
            m13311e0();
        }
    }

    /* JADX INFO: renamed from: E */
    public final Object m13281E(ByteBuffer byteBuffer, AbstractC9529c abstractC9529c) {
        int iM13280C = m13280C(byteBuffer);
        if (iM13280C == 0 && ((C5758c) this._closed) != null) {
            iM13280C = ((AbstractC5772q) this._state).f26140b.m13364c() ? m13280C(byteBuffer) : -1;
        } else if (iM13280C <= 0 && byteBuffer.hasRemaining()) {
            return m13284H(byteBuffer, abstractC9529c);
        }
        return new Integer(iM13280C);
    }

    /* JADX INFO: renamed from: F */
    public final Object m13282F(C7308b c7308b, AbstractC9529c abstractC9529c) {
        int iM13269D = m13269D(this, c7308b);
        if (iM13269D == 0 && ((C5758c) this._closed) != null) {
            iM13269D = ((AbstractC5772q) this._state).f26140b.m13364c() ? m13269D(this, c7308b) : -1;
        } else if (iM13269D <= 0 && c7308b.f29798e > c7308b.f29796c) {
            return m13285I(c7308b, abstractC9529c);
        }
        return new Integer(iM13269D);
    }

    /* JADX INFO: renamed from: G */
    public final Object m13283G(byte[] bArr, int i11, int i12, AbstractC9529c abstractC9529c) {
        int iM13279B = m13279B(i11, i12, bArr);
        if (iM13279B == 0 && ((C5758c) this._closed) != null) {
            iM13279B = ((AbstractC5772q) this._state).f26140b.m13364c() ? m13279B(i11, i12, bArr) : -1;
        } else if (iM13279B <= 0 && i12 != 0) {
            return m13286J(bArr, i11, i12, abstractC9529c);
        }
        return new Integer(iM13279B);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: H */
    public final Object m13284H(ByteBuffer byteBuffer, AbstractC9529c abstractC9529c) {
        C5752h c5752h;
        if (abstractC9529c instanceof C5752h) {
            c5752h = (C5752h) abstractC9529c;
            int i11 = c5752h.f26092L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5752h.f26092L = i11 - Integer.MIN_VALUE;
            } else {
                c5752h = new C5752h(this, abstractC9529c);
            }
        } else {
            c5752h = new C5752h(this, abstractC9529c);
        }
        Object objM13294R = c5752h.f26095s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5752h.f26092L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM13294R);
            c5752h.f26093e = this;
            c5752h.f26094f = byteBuffer;
            c5752h.f26092L = 1;
            objM13294R = m13294R(1, c5752h);
            if (objM13294R != enumC9174a) {
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM13294R);
            return objM13294R;
        }
        byteBuffer = c5752h.f26094f;
        this = c5752h.f26093e;
        AbstractC11267qe.m20542b(objM13294R);
        if (!((Boolean) objM13294R).booleanValue()) {
            return new Integer(-1);
        }
        c5752h.f26093e = null;
        c5752h.f26094f = null;
        c5752h.f26092L = 2;
        Object objM13281E = this.m13281E(byteBuffer, c5752h);
        return objM13281E == enumC9174a ? enumC9174a : objM13281E;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: I */
    public final Object m13285I(C7308b c7308b, AbstractC9529c abstractC9529c) {
        C5754i c5754i;
        if (abstractC9529c instanceof C5754i) {
            c5754i = (C5754i) abstractC9529c;
            int i11 = c5754i.f26098L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5754i.f26098L = i11 - Integer.MIN_VALUE;
            } else {
                c5754i = new C5754i(this, abstractC9529c);
            }
        } else {
            c5754i = new C5754i(this, abstractC9529c);
        }
        Object objM13294R = c5754i.f26101s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5754i.f26098L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM13294R);
            c5754i.f26099e = this;
            c5754i.f26100f = c7308b;
            c5754i.f26098L = 1;
            objM13294R = m13294R(1, c5754i);
            if (objM13294R != enumC9174a) {
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM13294R);
            return objM13294R;
        }
        c7308b = c5754i.f26100f;
        this = c5754i.f26099e;
        AbstractC11267qe.m20542b(objM13294R);
        if (!((Boolean) objM13294R).booleanValue()) {
            return new Integer(-1);
        }
        c5754i.f26099e = null;
        c5754i.f26100f = null;
        c5754i.f26098L = 2;
        Object objM13282F = this.m13282F(c7308b, c5754i);
        return objM13282F == enumC9174a ? enumC9174a : objM13282F;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: J */
    public final Object m13286J(byte[] bArr, int i11, int i12, AbstractC9529c abstractC9529c) {
        C5750g c5750g;
        if (abstractC9529c instanceof C5750g) {
            c5750g = (C5750g) abstractC9529c;
            int i13 = c5750g.f26085Q;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c5750g.f26085Q = i13 - Integer.MIN_VALUE;
            } else {
                c5750g = new C5750g(this, abstractC9529c);
            }
        } else {
            c5750g = new C5750g(this, abstractC9529c);
        }
        Object objM13294R = c5750g.f26083L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i14 = c5750g.f26085Q;
        if (i14 == 0) {
            AbstractC11267qe.m20542b(objM13294R);
            c5750g.f26086e = this;
            c5750g.f26087f = bArr;
            c5750g.f26088s = i11;
            c5750g.f26082H = i12;
            c5750g.f26085Q = 1;
            objM13294R = m13294R(1, c5750g);
            if (objM13294R != enumC9174a) {
            }
        }
        if (i14 != 1) {
            if (i14 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM13294R);
            return objM13294R;
        }
        i12 = c5750g.f26082H;
        i11 = c5750g.f26088s;
        bArr = c5750g.f26087f;
        this = c5750g.f26086e;
        AbstractC11267qe.m20542b(objM13294R);
        if (!((Boolean) objM13294R).booleanValue()) {
            return new Integer(-1);
        }
        c5750g.f26086e = null;
        c5750g.f26087f = null;
        c5750g.f26085Q = 2;
        Object objM13283G = this.m13283G(bArr, i11, i12, c5750g);
        return objM13283G == enumC9174a ? enumC9174a : objM13283G;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: K */
    public final Object m13287K(int i11, Function1 function1, AbstractC9529c abstractC9529c) throws EOFException {
        C5776j c5776j;
        if (abstractC9529c instanceof C5776j) {
            c5776j = (C5776j) abstractC9529c;
            int i12 = c5776j.f26150M;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c5776j.f26150M = i12 - Integer.MIN_VALUE;
            } else {
                c5776j = new C5776j(this, abstractC9529c);
            }
        } else {
            c5776j = new C5776j(this, abstractC9529c);
        }
        Object objM13294R = c5776j.f26148H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c5776j.f26150M;
        Unit unit = Unit.f28134a;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(objM13294R);
            int i14 = i11 < 1 ? 1 : i11;
            c5776j.f26151e = this;
            c5776j.f26152f = function1;
            c5776j.f26153s = i11;
            c5776j.f26150M = 1;
            objM13294R = m13294R(i14, c5776j);
            if (objM13294R != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i13 != 1) {
            if (i13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM13294R);
            return unit;
        }
        i11 = c5776j.f26153s;
        function1 = c5776j.f26152f;
        this = c5776j.f26151e;
        AbstractC11267qe.m20542b(objM13294R);
        if (((Boolean) objM13294R).booleanValue()) {
            c5776j.f26151e = null;
            c5776j.f26152f = null;
            c5776j.f26150M = 2;
            if (this.m13278A(i11, function1, c5776j) == enumC9174a) {
                return enumC9174a;
            }
        } else if (i11 > 0) {
            throw new EOFException(AbstractC8471a.m17546g(i11, "Got EOF but at least ", " bytes were expected"));
        }
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:23:0x0057 A[Catch: all -> 0x00d0, TRY_ENTER, TryCatch #0 {all -> 0x00d0, blocks: (B:20:0x004c, B:23:0x0057, B:26:0x005f, B:28:0x0065, B:30:0x0075, B:31:0x0086), top: B:51:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x005f A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:20:0x004c, B:23:0x0057, B:26:0x005f, B:28:0x0065, B:30:0x0075, B:31:0x0086), top: B:51:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0065 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:20:0x004c, B:23:0x0057, B:26:0x005f, B:28:0x0065, B:30:0x0075, B:31:0x0086), top: B:51:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[Catch: all -> 0x00d0, LOOP:0: B:29:0x0073->B:30:0x0075, LOOP_END, TryCatch #0 {all -> 0x00d0, blocks: (B:20:0x004c, B:23:0x0057, B:26:0x005f, B:28:0x0065, B:30:0x0075, B:31:0x0086), top: B:51:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:35:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x009d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00b1 -> B:12:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: L */
    public final java.io.Serializable m13288L(su.AbstractC9529c r12) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p222io.C5743c0.m13288L(su.c):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:19:0x004c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004d -> B:21:0x0050). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: M */
    public final java.lang.Object m13289M(java.nio.ByteBuffer r6, int r7, su.AbstractC9529c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.ktor.utils.p222io.C5794l
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.l r0 = (io.ktor.utils.p222io.C5794l) r0
            int r1 = r0.f26201M
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26201M = r1
            goto L18
        L13:
            io.ktor.utils.io.l r0 = new io.ktor.utils.io.l
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f26199H
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f26201M
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            int r5 = r0.f26204s
            java.nio.ByteBuffer r6 = r0.f26203f
            io.ktor.utils.io.c0 r7 = r0.f26202e
            p522w9.AbstractC11267qe.m20542b(r8)
            goto L50
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            p522w9.AbstractC11267qe.m20542b(r8)
        L38:
            boolean r8 = r6.hasRemaining()
            if (r8 == 0) goto L7e
            r0.f26202e = r5
            r0.f26203f = r6
            r0.f26204s = r7
            r0.f26201M = r3
            java.lang.Object r8 = r5.m13294R(r3, r0)
            if (r8 != r1) goto L4d
            return r1
        L4d:
            r4 = r7
            r7 = r5
            r5 = r4
        L50:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L61
            int r8 = r7.m13280C(r6)
            int r5 = r5 + r8
            r4 = r7
            r7 = r5
            r5 = r4
            goto L38
        L61:
            dy.s r5 = new dy.s
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Unexpected EOF: expected "
            r7.<init>(r8)
            int r6 = r6.remaining()
            r7.append(r6)
            java.lang.String r6 = " more bytes"
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r5.<init>(r6)
            throw r5
        L7e:
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p222io.C5743c0.m13289M(java.nio.ByteBuffer, int, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: N */
    public final Object m13290N(int i11, C11483k c11483k) {
        Throwable th2;
        C5758c c5758c = (C5758c) this._closed;
        if (c5758c != null && (th2 = c5758c.f26117a) != null) {
            AbstractC11244pa.m20523a(th2);
            throw null;
        }
        if (i11 == 0) {
            return C6846d.f29809H;
        }
        C6845c c6845c = new C6845c();
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC5763h.f26121b.mo13350k();
        while (i11 > 0) {
            try {
                byteBuffer.clear();
                if (byteBuffer.remaining() > i11) {
                    byteBuffer.limit(i11);
                }
                int iM13280C = m13280C(byteBuffer);
                if (iM13280C == 0) {
                    break;
                }
                byteBuffer.flip();
                AbstractC11134je.m20431a(c6845c, byteBuffer);
                i11 -= iM13280C;
            } catch (Throwable th3) {
                AbstractC5763h.f26121b.mo13349R(byteBuffer);
                c6845c.close();
                throw th3;
            }
        }
        if (i11 != 0) {
            return m13291O(i11, c6845c, byteBuffer, c11483k);
        }
        AbstractC5763h.f26121b.mo13349R(byteBuffer);
        return c6845c.m15032r();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0048 A[Catch: all -> 0x004c, TryCatch #1 {all -> 0x004c, blocks: (B:20:0x003f, B:22:0x0048, B:25:0x004f, B:27:0x0063, B:28:0x006a, B:34:0x0087), top: B:44:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0063 A[Catch: all -> 0x004c, TryCatch #1 {all -> 0x004c, blocks: (B:20:0x003f, B:22:0x0048, B:25:0x004f, B:27:0x0063, B:28:0x006a, B:34:0x0087), top: B:44:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:28:0x006a A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #1 {all -> 0x004c, blocks: (B:20:0x003f, B:22:0x0048, B:25:0x004f, B:27:0x0063, B:28:0x006a, B:34:0x0087), top: B:44:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0071 -> B:32:0x0075). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: O */
    public final java.lang.Object m13291O(int r6, lt.C6845c r7, java.nio.ByteBuffer r8, su.AbstractC9529c r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof io.ktor.utils.p222io.C5796m
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.utils.io.m r0 = (io.ktor.utils.p222io.C5796m) r0
            int r1 = r0.f26210Q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26210Q = r1
            goto L18
        L13:
            io.ktor.utils.io.m r0 = new io.ktor.utils.io.m
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.f26208L
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f26210Q
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            int r5 = r0.f26207H
            java.nio.ByteBuffer r6 = r0.f26213s
            lt.c r7 = r0.f26212f
            io.ktor.utils.io.c0 r8 = r0.f26211e
            p522w9.AbstractC11267qe.m20542b(r9)     // Catch: java.lang.Throwable -> L2f
            goto L75
        L2f:
            r5 = move-exception
            goto L91
        L32:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3a:
            p522w9.AbstractC11267qe.m20542b(r9)
        L3d:
            if (r6 <= 0) goto L87
            r8.clear()     // Catch: java.lang.Throwable -> L4c
            int r9 = r8.remaining()     // Catch: java.lang.Throwable -> L4c
            if (r9 <= r6) goto L4f
            r8.limit(r6)     // Catch: java.lang.Throwable -> L4c
            goto L4f
        L4c:
            r5 = move-exception
            r6 = r8
            goto L91
        L4f:
            r0.f26211e = r5     // Catch: java.lang.Throwable -> L4c
            r0.f26212f = r7     // Catch: java.lang.Throwable -> L4c
            r0.f26213s = r8     // Catch: java.lang.Throwable -> L4c
            r0.f26207H = r6     // Catch: java.lang.Throwable -> L4c
            r0.f26210Q = r3     // Catch: java.lang.Throwable -> L4c
            int r9 = r5.m13280C(r8)     // Catch: java.lang.Throwable -> L4c
            boolean r2 = r8.hasRemaining()     // Catch: java.lang.Throwable -> L4c
            if (r2 != 0) goto L6a
            java.lang.Integer r2 = new java.lang.Integer     // Catch: java.lang.Throwable -> L4c
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L4c
            r9 = r2
            goto L6e
        L6a:
            java.lang.Object r9 = r5.m13289M(r8, r9, r0)     // Catch: java.lang.Throwable -> L4c
        L6e:
            if (r9 != r1) goto L71
            return r1
        L71:
            r4 = r8
            r8 = r5
            r5 = r6
            r6 = r4
        L75:
            java.lang.Number r9 = (java.lang.Number) r9     // Catch: java.lang.Throwable -> L2f
            int r9 = r9.intValue()     // Catch: java.lang.Throwable -> L2f
            r6.flip()     // Catch: java.lang.Throwable -> L2f
            p522w9.AbstractC11134je.m20431a(r7, r6)     // Catch: java.lang.Throwable -> L2f
            int r5 = r5 - r9
            r4 = r6
            r6 = r5
            r5 = r8
            r8 = r4
            goto L3d
        L87:
            lt.d r5 = r7.m15032r()     // Catch: java.lang.Throwable -> L4c
            nt.f r6 = io.ktor.utils.p222io.internal.AbstractC5763h.f26121b
            r6.mo13349R(r8)
            return r5
        L91:
            r7.close()     // Catch: java.lang.Throwable -> L95
            throw r5     // Catch: java.lang.Throwable -> L95
        L95:
            r5 = move-exception
            nt.f r7 = io.ktor.utils.p222io.internal.AbstractC5763h.f26121b
            r7.mo13349R(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p222io.C5743c0.m13291O(int, lt.c, java.nio.ByteBuffer, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: P */
    public final Object m13292P(long j11, AbstractC9529c abstractC9529c) {
        if (!m13341w()) {
            return m13293Q(j11, abstractC9529c);
        }
        Throwable thM13337u = m13337u();
        if (thM13337u != null) {
            AbstractC11244pa.m20523a(thM13337u);
            throw null;
        }
        C6845c c6845c = new C6845c();
        try {
            C7308b c7308bM15635f = AbstractC7309c.m15635f(c6845c, 1, null);
            while (true) {
                try {
                    if (c7308bM15635f.f29798e - c7308bM15635f.f29796c > j11) {
                        int i11 = c7308bM15635f.f29797d;
                        c7308bM15635f.f29795b = i11;
                        c7308bM15635f.f29796c = i11;
                        c7308bM15635f.f29798e = (int) j11;
                    }
                    j11 -= (long) m13269D(this, c7308bM15635f);
                    if (j11 <= 0 || m13339v()) {
                        break;
                    }
                    c7308bM15635f = AbstractC7309c.m15635f(c6845c, 1, c7308bM15635f);
                } catch (Throwable th2) {
                    c6845c.m15026a();
                    throw th2;
                }
            }
            c6845c.m15026a();
            return c6845c.m15032r();
        } catch (Throwable th3) {
            c6845c.close();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0062 A[Catch: all -> 0x00aa, TryCatch #3 {all -> 0x00aa, blocks: (B:41:0x00af, B:21:0x0056, B:23:0x0062, B:25:0x006e, B:27:0x007e, B:29:0x0084), top: B:60:0x00af }] */
    /* JADX WARN: Code duplicated, block: B:27:0x007e A[Catch: all -> 0x00aa, TryCatch #3 {all -> 0x00aa, blocks: (B:41:0x00af, B:21:0x0056, B:23:0x0062, B:25:0x006e, B:27:0x007e, B:29:0x0084), top: B:60:0x00af }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0084 A[Catch: all -> 0x00aa, TRY_LEAVE, TryCatch #3 {all -> 0x00aa, blocks: (B:41:0x00af, B:21:0x0056, B:23:0x0062, B:25:0x006e, B:27:0x007e, B:29:0x0084), top: B:60:0x00af }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v15, types: [lt.c] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [lt.c] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [lt.c] */
    /* JADX WARN: Type inference failed for: r13v4, types: [lt.c] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [lt.c] */
    /* JADX WARN: Type inference failed for: r13v8, types: [lt.c] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [lt.c] */
    /* JADX WARN: Type inference failed for: r2v5, types: [lt.c] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0097 -> B:33:0x009b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00ac -> B:40:0x00ad). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: Q */
    public final java.lang.Object m13293Q(long r11, su.AbstractC9529c r13) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p222io.C5743c0.m13293Q(long, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: R */
    public final Object m13294R(int i11, AbstractC9529c abstractC9529c) {
        if (((AbstractC5772q) this._state).f26140b._availableForRead$internal >= i11) {
            return Boolean.TRUE;
        }
        C5758c c5758c = (C5758c) this._closed;
        if (c5758c == null) {
            return i11 == 1 ? m13295S(1, abstractC9529c) : m13296T(i11, abstractC9529c);
        }
        Throwable th2 = c5758c.f26117a;
        if (th2 != null) {
            AbstractC11244pa.m20523a(th2);
            throw null;
        }
        C5774s c5774s = ((AbstractC5772q) this._state).f26140b;
        boolean z9 = c5774s.m13364c() && c5774s._availableForRead$internal >= i11;
        if (((Continuation) this._readOp) == null) {
            return Boolean.valueOf(z9);
        }
        throw new IllegalStateException("Read operation is already in progress");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: S */
    public final Object m13295S(int i11, AbstractC9529c abstractC9529c) {
        C5800o c5800o;
        if (abstractC9529c instanceof C5800o) {
            c5800o = (C5800o) abstractC9529c;
            int i12 = c5800o.f26230H;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c5800o.f26230H = i12 - Integer.MIN_VALUE;
            } else {
                c5800o = new C5800o(this, abstractC9529c);
            }
        } else {
            c5800o = new C5800o(this, abstractC9529c);
        }
        Object obj = c5800o.f26232f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c5800o.f26230H;
        try {
            if (i13 != 0) {
                if (i13 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C5743c0 c5743c0 = c5800o.f26231e;
                AbstractC11267qe.m20542b(obj);
                return obj;
            }
            AbstractC11267qe.m20542b(obj);
            if (((AbstractC5772q) this._state).f26140b._availableForRead$internal >= i11) {
                return Boolean.TRUE;
            }
            c5800o.f26231e = this;
            c5800o.f26230H = 1;
            C5757b c5757b = this.f26059h;
            m13310d0(i11, c5757b);
            Object objM13347d = c5757b.m13347d(AbstractC11698d8.m20977b(c5800o));
            return objM13347d == enumC9174a ? enumC9174a : objM13347d;
        } catch (Throwable th2) {
            this._readOp = null;
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x008f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0084 -> B:40:0x0087). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: T */
    public final java.lang.Object m13296T(int r6, su.AbstractC9529c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.utils.p222io.C5802p
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.utils.io.p r0 = (io.ktor.utils.p222io.C5802p) r0
            int r1 = r0.f26237L
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26237L = r1
            goto L18
        L13:
            io.ktor.utils.io.p r0 = new io.ktor.utils.io.p
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f26240s
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f26237L
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            int r5 = r0.f26239f
            io.ktor.utils.io.c0 r6 = r0.f26238e
            p522w9.AbstractC11267qe.m20542b(r7)
            r4 = r6
            r6 = r5
            r5 = r4
            goto L87
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            p522w9.AbstractC11267qe.m20542b(r7)
        L39:
            java.lang.Object r7 = r5._state
            io.ktor.utils.io.internal.q r7 = (io.ktor.utils.p222io.internal.AbstractC5772q) r7
            io.ktor.utils.io.internal.s r7 = r7.f26140b
            int r7 = r7._availableForRead$internal
            if (r7 < r6) goto L46
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        L46:
            java.lang.Object r7 = r5._closed
            io.ktor.utils.io.internal.c r7 = (io.ktor.utils.p222io.internal.C5758c) r7
            if (r7 == 0) goto L7a
            java.lang.Throwable r7 = r7.f26117a
            if (r7 != 0) goto L75
            java.lang.Object r7 = r5._state
            io.ktor.utils.io.internal.q r7 = (io.ktor.utils.p222io.internal.AbstractC5772q) r7
            io.ktor.utils.io.internal.s r7 = r7.f26140b
            boolean r0 = r7.m13364c()
            if (r0 == 0) goto L61
            int r7 = r7._availableForRead$internal
            if (r7 < r6) goto L61
            goto L62
        L61:
            r3 = 0
        L62:
            java.lang.Object r5 = r5._readOp
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            if (r5 != 0) goto L6d
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        L6d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Read operation is already in progress"
            r5.<init>(r6)
            throw r5
        L75:
            p522w9.AbstractC11244pa.m20523a(r7)
            r5 = 0
            throw r5
        L7a:
            r0.f26238e = r5
            r0.f26239f = r6
            r0.f26237L = r3
            java.lang.Object r7 = r5.m13295S(r6, r0)
            if (r7 != r1) goto L87
            return r1
        L87:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L39
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p222io.C5743c0.m13296T(int, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: U */
    public final Object m13297U(Appendable appendable, int i11, AbstractC9529c abstractC9529c) throws Throwable {
        if (((AbstractC5772q) this._state) != C5770o.f26137c) {
            return m13298V(appendable, i11, abstractC9529c);
        }
        Throwable thM13337u = m13337u();
        if (thM13337u == null) {
            return Boolean.FALSE;
        }
        throw thM13337u;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00eb -> B:20:0x006e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:24:0x00b5
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.processExcHandler(ExcHandlersRegionMaker.java:154)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:77)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: renamed from: V */
    public final java.lang.Object m13298V(java.lang.Appendable r18, int r19, su.AbstractC9529c r20) {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p222io.C5743c0.m13298V(java.lang.Appendable, int, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: W */
    public final void m13299W(C5767l c5767l) {
        this.f26054c.mo13349R(c5767l);
    }

    /* JADX INFO: renamed from: X */
    public final void m13300X() {
        Object obj;
        AbstractC5772q abstractC5772qMo13360f;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AbstractC5772q abstractC5772q = null;
        do {
            obj = this._state;
            AbstractC5772q abstractC5772q2 = (AbstractC5772q) obj;
            C5766k c5766k = (C5766k) abstractC5772q;
            if (c5766k != null) {
                c5766k.f26140b.m13367f();
                m13304a0();
                abstractC5772q = null;
            }
            abstractC5772qMo13360f = abstractC5772q2.mo13360f();
            if ((abstractC5772qMo13360f instanceof C5766k) && ((AbstractC5772q) this._state) == abstractC5772q2 && abstractC5772qMo13360f.f26140b.m13368g()) {
                abstractC5772qMo13360f = C5765j.f26127c;
                abstractC5772q = abstractC5772qMo13360f;
            }
            atomicReferenceFieldUpdater = f26049k;
        } while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, abstractC5772qMo13360f));
        C5765j c5765j = C5765j.f26127c;
        if (abstractC5772qMo13360f == c5765j) {
            C5766k c5766k2 = (C5766k) abstractC5772q;
            if (c5766k2 != null) {
                m13299W(c5766k2.f26128c);
            }
            m13304a0();
            return;
        }
        if (abstractC5772qMo13360f instanceof C5766k) {
            C5774s c5774s = abstractC5772qMo13360f.f26140b;
            if (c5774s._availableForWrite$internal == c5774s.f26146a && abstractC5772qMo13360f.f26140b.m13368g() && atomicReferenceFieldUpdater.compareAndSet(this, abstractC5772qMo13360f, c5765j)) {
                abstractC5772qMo13360f.f26140b.m13367f();
                m13299W(((C5766k) abstractC5772qMo13360f).f26128c);
                m13304a0();
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m13301Y() {
        Object obj;
        AbstractC5772q abstractC5772qMo13361g;
        C5766k c5766k;
        AbstractC5772q abstractC5772q = null;
        do {
            obj = this._state;
            abstractC5772qMo13361g = ((AbstractC5772q) obj).mo13361g();
            if (abstractC5772qMo13361g instanceof C5766k) {
                C5774s c5774s = abstractC5772qMo13361g.f26140b;
                if (c5774s._availableForWrite$internal == c5774s.f26146a) {
                    abstractC5772qMo13361g = C5765j.f26127c;
                    abstractC5772q = abstractC5772qMo13361g;
                }
            }
        } while (!f26049k.compareAndSet(this, obj, abstractC5772qMo13361g));
        if (abstractC5772qMo13361g != C5765j.f26127c || (c5766k = (C5766k) abstractC5772q) == null) {
            return;
        }
        m13299W(c5766k.f26128c);
    }

    /* JADX INFO: renamed from: Z */
    public final void m13302Z() {
        Continuation continuation = (Continuation) f26051m.getAndSet(this, null);
        if (continuation != null) {
            C5758c c5758c = (C5758c) this._closed;
            Throwable th2 = c5758c != null ? c5758c.f26117a : null;
            if (th2 != null) {
                continuation.resumeWith(AbstractC11267qe.m20541a(th2));
            } else {
                continuation.resumeWith(Boolean.TRUE);
            }
        }
    }

    @Override // io.ktor.utils.p222io.InterfaceC5809s0
    /* JADX INFO: renamed from: a */
    public final ByteBuffer mo13303a(int i11) {
        AbstractC5772q abstractC5772q = (AbstractC5772q) this._state;
        int i12 = abstractC5772q.f26140b._availableForRead$internal;
        int i13 = this.f26056e;
        if (i12 < i11) {
            return null;
        }
        if (abstractC5772q.mo13355a() || !((abstractC5772q instanceof C5768m) || (abstractC5772q instanceof C5769n))) {
            if (m13306b0() == null) {
                return null;
            }
            return mo13303a(i11);
        }
        ByteBuffer byteBufferMo13358b = abstractC5772q.mo13358b();
        m13343z(byteBufferMo13358b, m13324n(byteBufferMo13358b, i13), i12);
        if (byteBufferMo13358b.remaining() >= i11) {
            return byteBufferMo13358b;
        }
        return null;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m13304a0() {
        Continuation continuation;
        C5758c c5758c;
        do {
            continuation = (Continuation) this._writeOp;
            if (continuation == null) {
                return;
            } else {
                c5758c = (C5758c) this._closed;
            }
        } while (!f26052n.compareAndSet(this, continuation, null));
        continuation.resumeWith(c5758c == null ? Unit.f28134a : AbstractC11267qe.m20541a(c5758c.m13348a()));
    }

    @Override // io.ktor.utils.p222io.InterfaceC5793k0
    /* JADX INFO: renamed from: b */
    public boolean mo13305b(Throwable th2) {
        if (((C5758c) this._closed) == null) {
            C5758c c5758c = th2 == null ? C5758c.f26116b : new C5758c(th2);
            ((AbstractC5772q) this._state).f26140b.m13364c();
            if (f26050l.compareAndSet(this, null, c5758c)) {
                ((AbstractC5772q) this._state).f26140b.m13364c();
                C5774s c5774s = ((AbstractC5772q) this._state).f26140b;
                if (c5774s._availableForWrite$internal == c5774s.f26146a || th2 != null) {
                    m13311e0();
                }
                Continuation continuation = (Continuation) f26051m.getAndSet(this, null);
                if (continuation != null) {
                    if (th2 != null) {
                        continuation.resumeWith(AbstractC11267qe.m20541a(th2));
                    } else {
                        continuation.resumeWith(Boolean.valueOf(((AbstractC5772q) this._state).f26140b._availableForRead$internal > 0));
                    }
                }
                Continuation continuation2 = (Continuation) f26052n.getAndSet(this, null);
                if (continuation2 != null) {
                    continuation2.resumeWith(AbstractC11267qe.m20541a(th2 == null ? new C1276f0("Byte channel was closed", 3) : th2));
                }
                C5770o c5770o = C5770o.f26137c;
                if (th2 != null) {
                    Job job = this.attachedJob;
                    if (job != null) {
                        job.mo2419e(null);
                    }
                    this.f26059h.m13346c(th2);
                    this.f26060i.m13346c(th2);
                    return true;
                }
                this.f26060i.m13346c(new C1276f0("Byte channel was closed", 3));
                C5757b c5757b = this.f26059h;
                Boolean boolValueOf = Boolean.valueOf(((AbstractC5772q) this._state).f26140b.m13364c());
                c5757b.getClass();
                c5757b.resumeWith(boolValueOf);
                C5756a c5756a = (C5756a) C5757b.f26115b.getAndSet(c5757b, null);
                if (c5756a != null) {
                    c5756a.m13344a();
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b0 */
    public final ByteBuffer m13306b0() {
        Object obj;
        Throwable th2;
        AbstractC5772q abstractC5772qMo13356d;
        Throwable th3;
        do {
            obj = this._state;
            AbstractC5772q abstractC5772q = (AbstractC5772q) obj;
            if (AbstractC6405j.m14274b(abstractC5772q, C5770o.f26137c) ? true : AbstractC6405j.m14274b(abstractC5772q, C5765j.f26127c)) {
                C5758c c5758c = (C5758c) this._closed;
                if (c5758c != null && (th2 = c5758c.f26117a) != null) {
                    AbstractC11244pa.m20523a(th2);
                    throw null;
                }
            } else {
                C5758c c5758c2 = (C5758c) this._closed;
                if (c5758c2 != null && (th3 = c5758c2.f26117a) != null) {
                    AbstractC11244pa.m20523a(th3);
                    throw null;
                }
                if (abstractC5772q.f26140b._availableForRead$internal != 0) {
                    abstractC5772qMo13356d = abstractC5772q.mo13356d();
                }
            }
            return null;
        } while (!f26049k.compareAndSet(this, obj, abstractC5772qMo13356d));
        ByteBuffer byteBufferMo13358b = abstractC5772qMo13356d.mo13358b();
        m13343z(byteBufferMo13358b, this.f26056e, abstractC5772qMo13356d.f26140b._availableForRead$internal);
        return byteBufferMo13358b;
    }

    @Override // io.ktor.utils.p222io.InterfaceC5809s0
    /* JADX INFO: renamed from: c */
    public final Object mo13307c(int i11, Continuation continuation) {
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "atLeast parameter shouldn't be negative: ").toString());
        }
        if (i11 > 4088) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "atLeast parameter shouldn't be larger than max buffer size of 4088: ").toString());
        }
        if (((AbstractC5772q) this._state).f26140b._availableForRead$internal >= i11) {
            if (((AbstractC5772q) this._state).mo13355a() || (((AbstractC5772q) this._state) instanceof C5771p)) {
                m13306b0();
            }
            return Boolean.TRUE;
        }
        if (((AbstractC5772q) this._state).mo13355a() || (((AbstractC5772q) this._state) instanceof C5771p)) {
            return m13315i(i11, (AbstractC9529c) continuation);
        }
        return i11 == 1 ? m13295S(1, (AbstractC9529c) continuation) : m13294R(i11, (AbstractC9529c) continuation);
    }

    /* JADX INFO: renamed from: c0 */
    public final ByteBuffer m13308c0() {
        Object obj;
        AbstractC5772q abstractC5772q;
        C5765j c5765j;
        AbstractC5772q abstractC5772qMo13357e;
        Continuation continuation = (Continuation) this._writeOp;
        if (continuation != null) {
            throw new IllegalStateException("Write operation is already in progress: " + continuation);
        }
        C5767l c5767l = null;
        do {
            obj = this._state;
            abstractC5772q = (AbstractC5772q) obj;
            if (((C5758c) this._closed) != null) {
                if (c5767l != null) {
                    m13299W(c5767l);
                }
                C5758c c5758c = (C5758c) this._closed;
                AbstractC6405j.m14275c(c5758c);
                AbstractC11244pa.m20523a(c5758c.m13348a());
                throw null;
            }
            c5765j = C5765j.f26127c;
            if (abstractC5772q == c5765j) {
                if (c5767l == null) {
                    c5767l = (C5767l) this.f26054c.mo13350k();
                    c5767l.f26140b.m13367f();
                }
                abstractC5772qMo13357e = c5767l.f26133g;
            } else {
                if (abstractC5772q == C5770o.f26137c) {
                    if (c5767l != null) {
                        m13299W(c5767l);
                    }
                    C5758c c5758c2 = (C5758c) this._closed;
                    AbstractC6405j.m14275c(c5758c2);
                    AbstractC11244pa.m20523a(c5758c2.m13348a());
                    throw null;
                }
                abstractC5772qMo13357e = abstractC5772q.mo13357e();
            }
        } while (!f26049k.compareAndSet(this, obj, abstractC5772qMo13357e));
        if (((C5758c) this._closed) != null) {
            m13301Y();
            m13311e0();
            C5758c c5758c3 = (C5758c) this._closed;
            AbstractC6405j.m14275c(c5758c3);
            AbstractC11244pa.m20523a(c5758c3.m13348a());
            throw null;
        }
        ByteBuffer byteBufferMo13359c = abstractC5772qMo13357e.mo13359c();
        if (c5767l != null) {
            if (abstractC5772q == null) {
                AbstractC6405j.m14283k("old");
                throw null;
            }
            if (abstractC5772q != c5765j) {
                m13299W(c5767l);
            }
        }
        m13343z(byteBufferMo13359c, this.f26057f, abstractC5772qMo13357e.f26140b._availableForWrite$internal);
        return byteBufferMo13359c;
    }

    @Override // io.ktor.utils.p222io.InterfaceC5809s0
    /* JADX INFO: renamed from: d */
    public final void mo13309d(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        AbstractC5772q abstractC5772q = (AbstractC5772q) this._state;
        if (!abstractC5772q.f26140b.m13370i(i11)) {
            throw new IllegalStateException(AbstractC8471a.m17546g(i11, "Unable to consume ", " bytes: not enough available bytes"));
        }
        if (i11 > 0) {
            m13319k(abstractC5772q.mo13358b(), abstractC5772q.f26140b, i11);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m13310d0(int i11, Continuation continuation) {
        while (((AbstractC5772q) this._state).f26140b._availableForRead$internal < i11) {
            C5758c c5758c = (C5758c) this._closed;
            if (c5758c != null) {
                Throwable th2 = c5758c.f26117a;
                if (th2 != null) {
                    continuation.resumeWith(AbstractC11267qe.m20541a(th2));
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    return;
                }
                boolean zM13364c = ((AbstractC5772q) this._state).f26140b.m13364c();
                boolean z9 = false;
                boolean z11 = ((AbstractC5772q) this._state).f26140b._availableForRead$internal >= i11;
                if (zM13364c && z11) {
                    z9 = true;
                }
                continuation.resumeWith(Boolean.valueOf(z9));
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                return;
            }
            while (true) {
                if (((Continuation) this._readOp) != null) {
                    throw new IllegalStateException("Operation is already in progress");
                }
                if (((C5758c) this._closed) != null || ((AbstractC5772q) this._state).f26140b._availableForRead$internal >= i11) {
                    break;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f26051m;
                if (atomicReferenceFieldUpdater.compareAndSet(this, null, continuation)) {
                    if ((((C5758c) this._closed) != null || ((AbstractC5772q) this._state).f26140b._availableForRead$internal >= i11) && atomicReferenceFieldUpdater.compareAndSet(this, continuation, null)) {
                        break;
                    }
                    EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                }
            }
        }
        continuation.resumeWith(Boolean.TRUE);
        EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m13311e0() {
        Object obj;
        C5770o c5770o;
        if (((C5758c) this._closed) != null) {
            C5767l c5767l = null;
            do {
                obj = this._state;
                AbstractC5772q abstractC5772q = (AbstractC5772q) obj;
                C5758c c5758c = (C5758c) this._closed;
                if (c5767l != null) {
                    if ((c5758c != null ? c5758c.f26117a : null) == null) {
                        c5767l.f26140b.m13367f();
                    }
                    m13304a0();
                    c5767l = null;
                }
                c5770o = C5770o.f26137c;
                if (abstractC5772q != c5770o) {
                    if (abstractC5772q != C5765j.f26127c) {
                        if (c5758c == null || !(abstractC5772q instanceof C5766k)) {
                            return;
                        }
                        if (!abstractC5772q.f26140b.m13368g() && c5758c.f26117a == null) {
                            return;
                        }
                        if (c5758c.f26117a != null) {
                            C5774s c5774s = abstractC5772q.f26140b;
                            c5774s.getClass();
                            C5774s.f26144c.getAndSet(c5774s, 0);
                        }
                        c5767l = ((C5766k) abstractC5772q).f26128c;
                    }
                }
                m13302Z();
                m13304a0();
            } while (!f26049k.compareAndSet(this, obj, c5770o));
            if (c5767l != null && ((AbstractC5772q) this._state) == c5770o) {
                m13299W(c5767l);
            }
            m13302Z();
            m13304a0();
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final int m13312f0(C6846d c6846d) {
        ByteBuffer byteBufferM13308c0 = m13308c0();
        C5774s c5774s = ((AbstractC5772q) this._state).f26140b;
        try {
            C5758c c5758c = (C5758c) this._closed;
            if (c5758c != null) {
                AbstractC11244pa.m20523a(c5758c.m13348a());
                throw null;
            }
            int iM13371j = c5774s.m13371j((int) Math.min(c6846d.m15046l(), byteBufferM13308c0.remaining()));
            if (iM13371j > 0) {
                byteBufferM13308c0.limit(byteBufferM13308c0.position() + iM13371j);
                AbstractC11078ge.m20391b(c6846d, byteBufferM13308c0);
                m13321l(byteBufferM13308c0, c5774s, iM13371j);
            }
            if (c5774s.m13365d() || this.f26053b) {
                m13334s(1);
            }
            m13301Y();
            m13311e0();
            return iM13371j;
        } catch (Throwable th2) {
            if (c5774s.m13365d() || this.f26053b) {
                m13334s(1);
            }
            m13301Y();
            m13311e0();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final Object m13313g0(AbstractC9529c abstractC9529c) {
        Unit unit = Unit.f28134a;
        if (m13342w0(1)) {
            this.writeSuspensionSize = 1;
            if (this.attachedJob != null) {
                Object objInvoke = this.f26061j.invoke(abstractC9529c);
                if (objInvoke == EnumC9174a.COROUTINE_SUSPENDED) {
                    return objInvoke;
                }
            } else {
                C5757b c5757b = this.f26060i;
                this.f26061j.invoke(c5757b);
                Object objM13347d = c5757b.m13347d(AbstractC11698d8.m20977b(abstractC9529c));
                if (objM13347d == EnumC9174a.COROUTINE_SUSPENDED) {
                    return objM13347d;
                }
            }
        } else {
            C5758c c5758c = (C5758c) this._closed;
            if (c5758c != null) {
                AbstractC11244pa.m20523a(c5758c.m13348a());
                throw null;
            }
        }
        return unit;
    }

    /* JADX INFO: renamed from: h */
    public final void m13314h(Job job) {
        AbstractC6405j.m14278f(job, "job");
        Job job2 = this.attachedJob;
        if (job2 != null) {
            job2.mo2419e(null);
        }
        this.attachedJob = job;
        job.mo2431r(true, true, new C5741b0(1, this));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m13315i(int i11, AbstractC9529c abstractC9529c) {
        C5738a c5738a;
        if (abstractC9529c instanceof C5738a) {
            c5738a = (C5738a) abstractC9529c;
            int i12 = c5738a.f26018H;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c5738a.f26018H = i12 - Integer.MIN_VALUE;
            } else {
                c5738a = new C5738a(this, abstractC9529c);
            }
        } else {
            c5738a = new C5738a(this, abstractC9529c);
        }
        Object objM13294R = c5738a.f26020f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c5738a.f26018H;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(objM13294R);
            c5738a.f26019e = this;
            c5738a.f26018H = 1;
            objM13294R = m13294R(i11, c5738a);
            if (objM13294R == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c5738a.f26019e;
            AbstractC11267qe.m20542b(objM13294R);
        }
        Boolean bool = (Boolean) objM13294R;
        if (bool.booleanValue() && ((AbstractC5772q) this._state).mo13355a()) {
            this.m13306b0();
        }
        return bool;
    }

    /* JADX INFO: renamed from: i0 */
    public final int m13316i0(int i11, int i12, byte[] bArr) {
        ByteBuffer byteBufferM13308c0 = m13308c0();
        C5774s c5774s = ((AbstractC5772q) this._state).f26140b;
        try {
            C5758c c5758c = (C5758c) this._closed;
            if (c5758c != null) {
                AbstractC11244pa.m20523a(c5758c.m13348a());
                throw null;
            }
            int i13 = 0;
            while (true) {
                int iM13371j = c5774s.m13371j(Math.min(i12 - i13, byteBufferM13308c0.remaining()));
                if (iM13371j == 0) {
                    m13321l(byteBufferM13308c0, c5774s, i13);
                    if (c5774s.m13365d() || this.f26053b) {
                        m13334s(1);
                    }
                    m13301Y();
                    m13311e0();
                    return i13;
                }
                if (iM13371j <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                byteBufferM13308c0.put(bArr, i11 + i13, iM13371j);
                i13 += iM13371j;
                m13343z(byteBufferM13308c0, m13324n(byteBufferM13308c0, this.f26057f + i13), c5774s._availableForWrite$internal);
            }
        } catch (Throwable th2) {
            if (c5774s.m13365d() || this.f26053b) {
                m13334s(1);
            }
            m13301Y();
            m13311e0();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m13317j(int i11, Function1 function1, AbstractC9529c abstractC9529c) {
        C5740b c5740b;
        if (abstractC9529c instanceof C5740b) {
            c5740b = (C5740b) abstractC9529c;
            int i12 = c5740b.f26028L;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c5740b.f26028L = i12 - Integer.MIN_VALUE;
            } else {
                c5740b = new C5740b(this, abstractC9529c);
            }
        } else {
            c5740b = new C5740b(this, abstractC9529c);
        }
        Object obj = c5740b.f26031s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c5740b.f26028L;
        Unit unit = Unit.f28134a;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(obj);
            c5740b.f26029e = this;
            c5740b.f26030f = function1;
            c5740b.f26028L = 1;
            if (m13338u0(i11, c5740b) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i13 != 1) {
                if (i13 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return unit;
            }
            this = c5740b.f26029e;
            AbstractC11267qe.m20542b(obj);
        }
        this.getClass();
        return unit;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m13318j0(ByteBuffer byteBuffer) {
        int iM13371j;
        ByteBuffer byteBufferM13308c0 = m13308c0();
        C5774s c5774s = ((AbstractC5772q) this._state).f26140b;
        try {
            C5758c c5758c = (C5758c) this._closed;
            if (c5758c != null) {
                AbstractC11244pa.m20523a(c5758c.m13348a());
                throw null;
            }
            int iLimit = byteBuffer.limit();
            int i11 = 0;
            while (true) {
                int iPosition = iLimit - byteBuffer.position();
                if (iPosition == 0 || (iM13371j = c5774s.m13371j(Math.min(iPosition, byteBufferM13308c0.remaining()))) == 0) {
                    break;
                }
                if (iM13371j <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                byteBuffer.limit(byteBuffer.position() + iM13371j);
                byteBufferM13308c0.put(byteBuffer);
                i11 += iM13371j;
                m13343z(byteBufferM13308c0, m13324n(byteBufferM13308c0, this.f26057f + i11), c5774s._availableForWrite$internal);
            }
            byteBuffer.limit(iLimit);
            m13321l(byteBufferM13308c0, c5774s, i11);
            if (c5774s.m13365d() || this.f26053b) {
                m13334s(1);
            }
            m13301Y();
            m13311e0();
        } catch (Throwable th2) {
            if (c5774s.m13365d() || this.f26053b) {
                m13334s(1);
            }
            m13301Y();
            m13311e0();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m13319k(ByteBuffer byteBuffer, C5774s c5774s, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f26056e = m13324n(byteBuffer, this.f26056e + i11);
        c5774s.m13362a(i11);
        this.totalBytesRead += (long) i11;
        m13304a0();
    }

    /* JADX INFO: renamed from: k0 */
    public final void m13320k0(AbstractC6843a abstractC6843a) {
        ByteBuffer byteBufferM13308c0 = m13308c0();
        C5774s c5774s = ((AbstractC5772q) this._state).f26140b;
        try {
            C5758c c5758c = (C5758c) this._closed;
            if (c5758c != null) {
                AbstractC11244pa.m20523a(c5758c.m13348a());
                throw null;
            }
            int i11 = 0;
            while (true) {
                int iM13371j = c5774s.m13371j(Math.min(abstractC6843a.f29796c - abstractC6843a.f29795b, byteBufferM13308c0.remaining()));
                if (iM13371j == 0) {
                    break;
                }
                AbstractC11040ee.m20370a(abstractC6843a, byteBufferM13308c0, iM13371j);
                i11 += iM13371j;
                m13343z(byteBufferM13308c0, m13324n(byteBufferM13308c0, this.f26057f + i11), c5774s._availableForWrite$internal);
            }
            m13321l(byteBufferM13308c0, c5774s, i11);
            if (c5774s.m13365d() || this.f26053b) {
                m13334s(1);
            }
            m13301Y();
            m13311e0();
        } catch (Throwable th2) {
            if (c5774s.m13365d() || this.f26053b) {
                m13334s(1);
            }
            m13301Y();
            m13311e0();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m13321l(ByteBuffer byteBuffer, C5774s c5774s, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f26057f = m13324n(byteBuffer, this.f26057f + i11);
        c5774s.m13363b(i11);
        this.totalBytesWritten += (long) i11;
    }

    /* JADX INFO: renamed from: m */
    public final void m13322m(ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity() - this.f26055d;
        int iPosition = byteBuffer.position();
        for (int i11 = iCapacity; i11 < iPosition; i11++) {
            byteBuffer.put(i11 - iCapacity, byteBuffer.get(i11));
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final Object m13323m0(ByteBuffer byteBuffer, AbstractC9529c abstractC9529c) {
        Object objM13327o0;
        m13318j0(byteBuffer);
        return (byteBuffer.hasRemaining() && (objM13327o0 = m13327o0(byteBuffer, abstractC9529c)) == EnumC9174a.COROUTINE_SUSPENDED) ? objM13327o0 : Unit.f28134a;
    }

    /* JADX INFO: renamed from: n */
    public final int m13324n(ByteBuffer byteBuffer, int i11) {
        int iCapacity = byteBuffer.capacity();
        int i12 = this.f26055d;
        return i11 >= iCapacity - i12 ? i11 - (byteBuffer.capacity() - i12) : i11;
    }

    /* JADX INFO: renamed from: n0 */
    public final Object m13325n0(byte[] bArr, int i11, int i12, AbstractC9529c abstractC9529c) {
        Object objM13331q0;
        while (i12 > 0) {
            int iM13316i0 = m13316i0(i11, i12, bArr);
            if (iM13316i0 == 0) {
                break;
            }
            i11 += iM13316i0;
            i12 -= iM13316i0;
        }
        return (i12 != 0 && (objM13331q0 = m13331q0(bArr, i11, i12, abstractC9529c)) == EnumC9174a.COROUTINE_SUSPENDED) ? objM13331q0 : Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:101:0x01be A[Catch: all -> 0x01d3, TRY_LEAVE, TryCatch #7 {all -> 0x01d3, blocks: (B:98:0x01b0, B:101:0x01be, B:94:0x0195, B:114:0x01f0, B:115:0x01f6), top: B:182:0x01b0 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x01e1 A[Catch: all -> 0x01df, TRY_ENTER, TryCatch #14 {all -> 0x01df, blocks: (B:87:0x016b, B:90:0x017f, B:92:0x0185, B:108:0x01e1, B:109:0x01e6), top: B:195:0x016b }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0216  */
    /* JADX WARN: Code duplicated, block: B:125:0x0221 A[Catch: all -> 0x0227, TryCatch #2 {all -> 0x0227, blocks: (B:123:0x021b, B:125:0x0221, B:132:0x022f, B:133:0x023a, B:135:0x0246, B:137:0x0250, B:130:0x022a, B:37:0x009c), top: B:172:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0225  */
    /* JADX WARN: Code duplicated, block: B:132:0x022f A[Catch: all -> 0x0227, TryCatch #2 {all -> 0x0227, blocks: (B:123:0x021b, B:125:0x0221, B:132:0x022f, B:133:0x023a, B:135:0x0246, B:137:0x0250, B:130:0x022a, B:37:0x009c), top: B:172:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0246 A[Catch: all -> 0x0227, TryCatch #2 {all -> 0x0227, blocks: (B:123:0x021b, B:125:0x0221, B:132:0x022f, B:133:0x023a, B:135:0x0246, B:137:0x0250, B:130:0x022a, B:37:0x009c), top: B:172:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0250 A[Catch: all -> 0x0227, TRY_LEAVE, TryCatch #2 {all -> 0x0227, blocks: (B:123:0x021b, B:125:0x0221, B:132:0x022f, B:133:0x023a, B:135:0x0246, B:137:0x0250, B:130:0x022a, B:37:0x009c), top: B:172:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0272  */
    /* JADX WARN: Code duplicated, block: B:143:0x0282  */
    /* JADX WARN: Code duplicated, block: B:144:0x0283  */
    /* JADX WARN: Code duplicated, block: B:147:0x028d  */
    /* JADX WARN: Code duplicated, block: B:163:0x02c1 A[Catch: all -> 0x003c, TryCatch #12 {all -> 0x003c, blocks: (B:15:0x0037, B:39:0x00a7, B:41:0x00ad, B:141:0x027a, B:145:0x0288, B:153:0x02a0, B:155:0x02a6, B:159:0x02b0, B:160:0x02b8, B:161:0x02be, B:157:0x02aa, B:163:0x02c1, B:164:0x02c5, B:22:0x0052), top: B:192:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x01b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d4 A[Catch: all -> 0x020d, TRY_LEAVE, TryCatch #4 {all -> 0x020d, blocks: (B:45:0x00ce, B:47:0x00d4), top: B:176:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:69:0x012c  */
    /* JADX WARN: Code duplicated, block: B:72:0x013c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x0158 A[Catch: all -> 0x01ec, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x01ec, blocks: (B:76:0x0146, B:83:0x0158), top: B:174:0x0146 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x017e  */
    /* JADX WARN: Code duplicated, block: B:90:0x017f A[Catch: all -> 0x01df, TryCatch #14 {all -> 0x01df, blocks: (B:87:0x016b, B:90:0x017f, B:92:0x0185, B:108:0x01e1, B:109:0x01e6), top: B:195:0x016b }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0185 A[Catch: all -> 0x01df, TRY_LEAVE, TryCatch #14 {all -> 0x01df, blocks: (B:87:0x016b, B:90:0x017f, B:92:0x0185, B:108:0x01e1, B:109:0x01e6), top: B:195:0x016b }] */
    /* JADX WARN: Code duplicated, block: B:96:0x019e  */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x003d: MOVE (r1 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:18:0x003d */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: o */
    public final java.lang.Object m13326o(io.ktor.utils.p222io.C5743c0 r25, long r26, su.AbstractC9529c r28) {
        /*
            Method dump skipped, instruction units count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p222io.C5743c0.m13326o(io.ktor.utils.io.c0, long, su.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x0054 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0052 -> B:24:0x0055). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: o0 */
    public final java.lang.Object m13327o0(java.nio.ByteBuffer r7, su.AbstractC9529c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof io.ktor.utils.p222io.C5812u
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.u r0 = (io.ktor.utils.p222io.C5812u) r0
            int r1 = r0.f26287L
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26287L = r1
            goto L18
        L13:
            io.ktor.utils.io.u r0 = new io.ktor.utils.io.u
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f26290s
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f26287L
            kotlin.Unit r3 = kotlin.Unit.f28134a
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L34
            r6 = 2
            if (r2 != r6) goto L2c
            p522w9.AbstractC11267qe.m20542b(r8)
            return r3
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.nio.ByteBuffer r6 = r0.f26289f
            io.ktor.utils.io.c0 r7 = r0.f26288e
            p522w9.AbstractC11267qe.m20542b(r8)
            r5 = r7
            r7 = r6
            r6 = r5
            goto L55
        L3f:
            p522w9.AbstractC11267qe.m20542b(r8)
        L42:
            boolean r8 = r7.hasRemaining()
            if (r8 == 0) goto L5c
            r0.f26288e = r6
            r0.f26289f = r7
            r0.f26287L = r4
            java.lang.Object r8 = r6.m13313g0(r0)
            if (r8 != r1) goto L55
            return r1
        L55:
            r6.getClass()
            r6.m13318j0(r7)
            goto L42
        L5c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p222io.C5743c0.m13327o0(java.nio.ByteBuffer, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: p */
    public final Object m13328p(long j11, AbstractC9529c abstractC9529c) {
        long j12 = 0;
        if (j11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "max shouldn't be negative: ").toString());
        }
        ByteBuffer byteBufferM13306b0 = m13306b0();
        if (byteBufferM13306b0 != null) {
            C5774s c5774s = ((AbstractC5772q) this._state).f26140b;
            try {
                if (c5774s._availableForRead$internal != 0) {
                    int iM13369h = c5774s.m13369h((int) Math.min(2147483647L, j11));
                    m13319k(byteBufferM13306b0, c5774s, iM13369h);
                    j12 = iM13369h;
                }
            } finally {
                m13300X();
                m13311e0();
            }
        }
        long j13 = j12;
        return (j13 == j11 || m13339v()) ? new Long(j13) : m13330q(j13, j11, abstractC9529c);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x0054 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0052 -> B:24:0x0055). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: p0 */
    public final java.lang.Object m13329p0(lt.AbstractC6843a r7, su.AbstractC9529c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof io.ktor.utils.p222io.C5814v
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.v r0 = (io.ktor.utils.p222io.C5814v) r0
            int r1 = r0.f26295L
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26295L = r1
            goto L18
        L13:
            io.ktor.utils.io.v r0 = new io.ktor.utils.io.v
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f26298s
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f26295L
            kotlin.Unit r3 = kotlin.Unit.f28134a
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L34
            r6 = 2
            if (r2 != r6) goto L2c
            p522w9.AbstractC11267qe.m20542b(r8)
            return r3
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            lt.a r6 = r0.f26297f
            io.ktor.utils.io.c0 r7 = r0.f26296e
            p522w9.AbstractC11267qe.m20542b(r8)
            r5 = r7
            r7 = r6
            r6 = r5
            goto L55
        L3f:
            p522w9.AbstractC11267qe.m20542b(r8)
        L42:
            int r8 = r7.f29796c
            int r2 = r7.f29795b
            if (r8 <= r2) goto L5c
            r0.f26296e = r6
            r0.f26297f = r7
            r0.f26295L = r4
            java.lang.Object r8 = r6.m13313g0(r0)
            if (r8 != r1) goto L55
            return r1
        L55:
            r6.getClass()
            r6.m13320k0(r7)
            goto L42
        L5c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p222io.C5743c0.m13329p0(lt.a, su.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x007e A[Catch: all -> 0x009e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x009e, blocks: (B:21:0x0056, B:32:0x007e), top: B:39:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0060 A[EDGE_INSN: B:42:0x0060->B:24:0x0060 BREAK  A[LOOP:0: B:15:0x0043->B:33:0x0097], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x005a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0072 -> B:29:0x0075). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: q */
    public final java.lang.Object m13330q(long r11, long r13, su.AbstractC9529c r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof io.ktor.utils.p222io.C5744d
            if (r0 == 0) goto L13
            r0 = r15
            io.ktor.utils.io.d r0 = (io.ktor.utils.p222io.C5744d) r0
            int r1 = r0.f26064M
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26064M = r1
            goto L18
        L13:
            io.ktor.utils.io.d r0 = new io.ktor.utils.io.d
            r0.<init>(r10, r15)
        L18:
            java.lang.Object r15 = r0.f26062H
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f26064M
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            long r10 = r0.f26067s
            kotlin.jvm.internal.s r12 = r0.f26066f
            io.ktor.utils.io.c0 r13 = r0.f26065e
            p522w9.AbstractC11267qe.m20542b(r15)
            r8 = r10
            r10 = r13
            r13 = r8
            goto L75
        L30:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L38:
            p522w9.AbstractC11267qe.m20542b(r15)
            kotlin.jvm.internal.s r15 = new kotlin.jvm.internal.s
            r15.<init>()
            r15.f28154a = r11
            r12 = r15
        L43:
            long r4 = r12.f28154a
            int r11 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r11 >= 0) goto La6
            java.nio.ByteBuffer r11 = r10.m13306b0()
            if (r11 != 0) goto L50
            goto L60
        L50:
            java.lang.Object r15 = r10._state
            io.ktor.utils.io.internal.q r15 = (io.ktor.utils.p222io.internal.AbstractC5772q) r15
            io.ktor.utils.io.internal.s r15 = r15.f26140b
            int r2 = r15._availableForRead$internal     // Catch: java.lang.Throwable -> L9e
            if (r2 != 0) goto L7e
            r10.m13300X()
            r10.m13311e0()
        L60:
            boolean r11 = r10.m13339v()
            if (r11 != 0) goto La6
            r0.f26065e = r10
            r0.f26066f = r12
            r0.f26067s = r13
            r0.f26064M = r3
            java.lang.Object r15 = r10.m13294R(r3, r0)
            if (r15 != r1) goto L75
            return r1
        L75:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r11 = r15.booleanValue()
            if (r11 != 0) goto L43
            goto La6
        L7e:
            long r4 = r12.f28154a     // Catch: java.lang.Throwable -> L9e
            long r4 = r13 - r4
            r6 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r4 = java.lang.Math.min(r6, r4)     // Catch: java.lang.Throwable -> L9e
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L9e
            int r2 = r15.m13369h(r2)     // Catch: java.lang.Throwable -> L9e
            r10.m13319k(r11, r15, r2)     // Catch: java.lang.Throwable -> L9e
            long r4 = r12.f28154a     // Catch: java.lang.Throwable -> L9e
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L9e
            long r4 = r4 + r6
            r12.f28154a = r4     // Catch: java.lang.Throwable -> L9e
            r10.m13300X()
            r10.m13311e0()
            goto L43
        L9e:
            r11 = move-exception
            r10.m13300X()
            r10.m13311e0()
            throw r11
        La6:
            long r10 = r12.f28154a
            java.lang.Long r12 = new java.lang.Long
            r12.<init>(r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p222io.C5743c0.m13330q(long, long, su.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005a -> B:23:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: q0 */
    public final java.lang.Object m13331q0(byte[] r6, int r7, int r8, su.AbstractC9529c r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof io.ktor.utils.p222io.C5815w
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.utils.io.w r0 = (io.ktor.utils.p222io.C5815w) r0
            int r1 = r0.f26302Q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26302Q = r1
            goto L18
        L13:
            io.ktor.utils.io.w r0 = new io.ktor.utils.io.w
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.f26300L
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f26302Q
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            int r5 = r0.f26299H
            int r6 = r0.f26305s
            byte[] r7 = r0.f26304f
            io.ktor.utils.io.c0 r8 = r0.f26303e
            p522w9.AbstractC11267qe.m20542b(r9)
            goto L60
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            p522w9.AbstractC11267qe.m20542b(r9)
        L3a:
            if (r8 <= 0) goto L6f
            r0.f26303e = r5
            r0.f26304f = r6
            r0.f26305s = r7
            r0.f26299H = r8
            r0.f26302Q = r3
            int r9 = r5.m13316i0(r7, r8, r6)
            if (r9 <= 0) goto L53
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r9)
            r9 = r2
            goto L57
        L53:
            java.lang.Object r9 = r5.m13340v0(r6, r7, r8, r0)
        L57:
            if (r9 != r1) goto L5a
            return r1
        L5a:
            r4 = r8
            r8 = r5
            r5 = r4
            r4 = r7
            r7 = r6
            r6 = r4
        L60:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            int r6 = r6 + r9
            int r5 = r5 - r9
            r4 = r8
            r8 = r5
            r5 = r4
            r4 = r7
            r7 = r6
            r6 = r4
            goto L3a
        L6f:
            kotlin.Unit r5 = kotlin.Unit.f28134a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p222io.C5743c0.m13331q0(byte[], int, int, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: r */
    public final void m13332r() {
        C5764i c5764i = this.f26058g;
        c5764i.getClass();
        c5764i.m13353a(C7308b.f30891l);
        AbstractC5772q abstractC5772q = (AbstractC5772q) this._state;
        if ((abstractC5772q instanceof C5768m) || (abstractC5772q instanceof C5769n)) {
            m13300X();
            m13311e0();
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final Object m13333r0(C6846d c6846d, AbstractC9529c abstractC9529c) {
        Object objM13335s0;
        while (!c6846d.m15044h() && m13312f0(c6846d) != 0) {
            try {
            } catch (Throwable th2) {
                c6846d.m15048s();
                throw th2;
            }
        }
        return (c6846d.m15046l() <= 0 || (objM13335s0 = m13335s0(c6846d, abstractC9529c)) != EnumC9174a.COROUTINE_SUSPENDED) ? Unit.f28134a : objM13335s0;
    }

    /* JADX INFO: renamed from: s */
    public final void m13334s(int i11) {
        AbstractC5772q abstractC5772q;
        do {
            abstractC5772q = (AbstractC5772q) this._state;
            if (abstractC5772q == C5770o.f26137c) {
                return;
            } else {
                abstractC5772q.f26140b.m13364c();
            }
        } while (abstractC5772q != ((AbstractC5772q) this._state));
        int i12 = abstractC5772q.f26140b._availableForWrite$internal;
        if (abstractC5772q.f26140b._availableForRead$internal >= 1) {
            m13302Z();
        }
        if (i12 >= i11) {
            m13304a0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0051 A[Catch: all -> 0x0065, TryCatch #1 {all -> 0x0065, blocks: (B:30:0x005e, B:25:0x004b, B:27:0x0051), top: B:39:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:29:0x005d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [io.ktor.utils.io.c0] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [io.ktor.utils.io.c0] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v7, types: [lt.h] */
    /* JADX WARN: Type inference failed for: r6v8, types: [io.ktor.utils.io.c0, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x005e -> B:25:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: s0 */
    public final java.lang.Object m13335s0(lt.C6846d r7, su.AbstractC9529c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof io.ktor.utils.p222io.C5816x
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.x r0 = (io.ktor.utils.p222io.C5816x) r0
            int r1 = r0.f26307L
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26307L = r1
            goto L18
        L13:
            io.ktor.utils.io.x r0 = new io.ktor.utils.io.x
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f26310s
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f26307L
            kotlin.Unit r3 = kotlin.Unit.f28134a
            r4 = 1
            if (r2 == 0) goto L48
            if (r2 == r4) goto L3d
            r6 = 2
            if (r2 != r6) goto L35
            io.ktor.utils.io.c0 r6 = r0.f26308e
            lt.d r6 = (lt.C6846d) r6
            p522w9.AbstractC11267qe.m20542b(r8)     // Catch: java.lang.Throwable -> L33
            r6.m15048s()
            return r3
        L33:
            r7 = move-exception
            goto L6e
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            lt.d r6 = r0.f26309f
            io.ktor.utils.io.c0 r7 = r0.f26308e
            p522w9.AbstractC11267qe.m20542b(r8)     // Catch: java.lang.Throwable -> L33
            r5 = r7
            r7 = r6
            r6 = r5
            goto L5e
        L48:
            p522w9.AbstractC11267qe.m20542b(r8)
        L4b:
            boolean r8 = r7.m15044h()     // Catch: java.lang.Throwable -> L65
            if (r8 != 0) goto L6a
            r0.f26308e = r6     // Catch: java.lang.Throwable -> L65
            r0.f26309f = r7     // Catch: java.lang.Throwable -> L65
            r0.f26307L = r4     // Catch: java.lang.Throwable -> L65
            java.lang.Object r8 = r6.m13338u0(r4, r0)     // Catch: java.lang.Throwable -> L65
            if (r8 != r1) goto L5e
            return r1
        L5e:
            r6.getClass()     // Catch: java.lang.Throwable -> L65
            r6.m13312f0(r7)     // Catch: java.lang.Throwable -> L65
            goto L4b
        L65:
            r6 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
            goto L6e
        L6a:
            r7.m15048s()
            return r3
        L6e:
            r6.m15048s()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p222io.C5743c0.m13335s0(lt.d, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: t */
    public final int m13336t() {
        return ((AbstractC5772q) this._state).f26140b._availableForRead$internal;
    }

    public final String toString() {
        return "ByteBufferChannel(" + hashCode() + ArcCommonLog.TAG_COMMA + ((AbstractC5772q) this._state) + ')';
    }

    /* JADX INFO: renamed from: u */
    public final Throwable m13337u() {
        C5758c c5758c = (C5758c) this._closed;
        if (c5758c != null) {
            return c5758c.f26117a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: u0 */
    public final Object m13338u0(int i11, AbstractC9529c abstractC9529c) {
        C5739a0 c5739a0;
        Unit unit = Unit.f28134a;
        if (abstractC9529c instanceof C5739a0) {
            c5739a0 = (C5739a0) abstractC9529c;
            int i12 = c5739a0.f26023L;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c5739a0.f26023L = i12 - Integer.MIN_VALUE;
            } else {
                c5739a0 = new C5739a0(this, abstractC9529c);
            }
        } else {
            c5739a0 = new C5739a0(this, abstractC9529c);
        }
        Object obj = c5739a0.f26026s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c5739a0.f26023L;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(obj);
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i14 = c5739a0.f26025f;
            C5743c0 c5743c0 = c5739a0.f26024e;
            AbstractC11267qe.m20542b(obj);
            i11 = i14;
            this = c5743c0;
        }
        while (this.m13342w0(i11)) {
            c5739a0.f26024e = this;
            c5739a0.f26025f = i11;
            c5739a0.f26023L = 1;
            C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(c5739a0));
            c0904m.m2459p();
            while (true) {
                C5758c c5758c = (C5758c) this._closed;
                if (c5758c != null) {
                    AbstractC11244pa.m20523a(c5758c.m13348a());
                    throw null;
                }
                if (!this.m13342w0(i11)) {
                    c0904m.resumeWith(unit);
                    break;
                }
                while (true) {
                    if (((Continuation) this._writeOp) != null) {
                        throw new IllegalStateException("Operation is already in progress");
                    }
                    if (!this.m13342w0(i11)) {
                        break;
                    }
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f26052n;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, c0904m)) {
                        if (!this.m13342w0(i11) && atomicReferenceFieldUpdater.compareAndSet(this, c0904m, null)) {
                            break;
                        }
                        break;
                    }
                }
            }
            this.m13334s(i11);
            Object objM2458o = c0904m.m2458o();
            EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
            if (objM2458o == enumC9174a) {
                return enumC9174a;
            }
        }
        C5758c c5758c2 = (C5758c) this._closed;
        if (c5758c2 == null) {
            return unit;
        }
        AbstractC11244pa.m20523a(c5758c2.m13348a());
        throw null;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m13339v() {
        return ((AbstractC5772q) this._state) == C5770o.f26137c && ((C5758c) this._closed) != null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0055 -> B:22:0x0058). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x0057
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: v0 */
    public final java.lang.Object m13340v0(byte[] r6, int r7, int r8, su.AbstractC9529c r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof io.ktor.utils.p222io.C5818z
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.utils.io.z r0 = (io.ktor.utils.p222io.C5818z) r0
            int r1 = r0.f26322Q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26322Q = r1
            goto L18
        L13:
            io.ktor.utils.io.z r0 = new io.ktor.utils.io.z
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.f26320L
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f26322Q
            r3 = 1
            if (r2 == 0) goto L44
            if (r2 == r3) goto L32
            r5 = 2
            if (r2 != r5) goto L2a
            p522w9.AbstractC11267qe.m20542b(r9)
            return r9
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            int r5 = r0.f26319H
            int r6 = r0.f26325s
            byte[] r7 = r0.f26324f
            io.ktor.utils.io.c0 r8 = r0.f26323e
            p522w9.AbstractC11267qe.m20542b(r9)
            r4 = r8
            r8 = r5
            r5 = r4
            r4 = r7
            r7 = r6
            r6 = r4
            goto L58
        L44:
            p522w9.AbstractC11267qe.m20542b(r9)
        L47:
            r0.f26323e = r5
            r0.f26324f = r6
            r0.f26325s = r7
            r0.f26319H = r8
            r0.f26322Q = r3
            java.lang.Object r9 = r5.m13313g0(r0)
            if (r9 != r1) goto L58
            return r1
        L58:
            r5.getClass()
            int r9 = r5.m13316i0(r7, r8, r6)
            if (r9 <= 0) goto L47
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r9)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p222io.C5743c0.m13340v0(byte[], int, int, su.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: w */
    public final boolean m13341w() {
        return ((C5758c) this._closed) != null;
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m13342w0(int i11) {
        AbstractC5772q abstractC5772q = (AbstractC5772q) this._state;
        return ((C5758c) this._closed) == null && abstractC5772q.f26140b._availableForWrite$internal < i11 && abstractC5772q != C5765j.f26127c;
    }

    /* JADX INFO: renamed from: z */
    public final void m13343z(ByteBuffer byteBuffer, int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int iCapacity = byteBuffer.capacity() - this.f26055d;
        int i13 = i12 + i11;
        if (i13 <= iCapacity) {
            iCapacity = i13;
        }
        byteBuffer.limit(iCapacity);
        byteBuffer.position(i11);
    }

    public C5743c0(ByteBuffer byteBuffer) {
        this(false, AbstractC5763h.f26123d, 0);
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        AbstractC6405j.m14277e(byteBufferSlice, "content.slice()");
        C5767l c5767l = new C5767l(byteBufferSlice, 0);
        c5767l.f26140b.m13366e();
        this._state = c5767l.f26133g;
        m13301Y();
        AbstractC11355va.m20601a(this);
        m13311e0();
    }

    public C5743c0(boolean z9, InterfaceC7650g pool, int i11) {
        AbstractC6405j.m14278f(pool, "pool");
        this.f26053b = z9;
        this.f26054c = pool;
        this.f26055d = i11;
        this._state = C5765j.f26127c;
        this._closed = null;
        this._readOp = null;
        this._writeOp = null;
        this.f26058g = new C5764i(this);
        C7308b.f30891l.getClass();
        C5774s c5774s = ((AbstractC5772q) this._state).f26140b;
        this.f26059h = new C5757b();
        this.f26060i = new C5757b();
        this.f26061j = new C5741b0(0, this);
    }
}
