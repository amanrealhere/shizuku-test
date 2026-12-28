package p356ot;

import ac.C0222h;
import androidx.fragment.app.C0436e0;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import p021ay.AbstractC0878d0;
import p021ay.C0868a0;
import p106dy.C4061j;
import p305m7.C7224m;
import p326nt.InterfaceC7650g;
import p474u9.AbstractC10275u5;
import p474u9.AbstractC10326z6;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11714f0;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ot.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C8027x implements CoroutineScope {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5753h0 f33978a;

    /* JADX INFO: renamed from: b */
    public final CoroutineContext f33979b;

    /* JADX INFO: renamed from: c */
    public final long f33980c;

    /* JADX INFO: renamed from: d */
    public EnumC8022s f33981d;

    /* JADX INFO: renamed from: e */
    public final C8016m f33982e;

    /* JADX INFO: renamed from: f */
    public final C0222h f33983f;

    /* JADX INFO: renamed from: s */
    public final C4061j f33984s;

    public C8027x(InterfaceC5753h0 byteChannel, CoroutineContext coroutineContext, InterfaceC7650g interfaceC7650g) {
        AbstractC6405j.m14278f(byteChannel, "byteChannel");
        AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
        this.f33978a = byteChannel;
        this.f33979b = coroutineContext;
        this.f33980c = 2147483647L;
        this.f33981d = EnumC8022s.HEADER;
        this.f33982e = new C8016m();
        this.f33983f = new C0222h((byte) 0, 11);
        this.f33984s = AbstractC10326z6.m19579a(8, 6, null);
        AbstractC0878d0.m2344B(this, new C0868a0("ws-reader"), CoroutineStart.ATOMIC, new C7224m(interfaceC7650g, this, null, 2));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (r7.m17065c(r6, r0) == r1) goto L29;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x007c -> B:13:0x002d). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m17063a(C8027x c8027x, ByteBuffer byteBuffer, AbstractC9529c abstractC9529c) {
        C8026w c8026w;
        C8027x c8027x2;
        ByteBuffer byteBuffer2;
        if (abstractC9529c instanceof C8026w) {
            c8026w = (C8026w) abstractC9529c;
            int i11 = c8026w.f33974L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c8026w.f33974L = i11 - Integer.MIN_VALUE;
            } else {
                c8026w = new C8026w(c8027x, abstractC9529c);
            }
        } else {
            c8026w = new C8026w(c8027x, abstractC9529c);
        }
        Object objM13281E = c8026w.f33977s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c8026w.f33974L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM13281E);
            byteBuffer.clear();
            if (c8027x.f33981d != EnumC8022s.CLOSED) {
                InterfaceC5753h0 interfaceC5753h0 = c8027x.f33978a;
                c8026w.f33975e = c8027x;
                c8026w.f33976f = byteBuffer;
                c8026w.f33974L = 1;
                objM13281E = ((C5743c0) interfaceC5753h0).m13281E(byteBuffer, c8026w);
                if (objM13281E != enumC9174a) {
                    ByteBuffer byteBuffer3 = byteBuffer;
                    c8027x2 = c8027x;
                    byteBuffer2 = byteBuffer3;
                    if (((Number) objM13281E).intValue() == -1) {
                        c8027x2.f33981d = EnumC8022s.CLOSED;
                    } else {
                        byteBuffer2.flip();
                        c8026w.f33975e = c8027x2;
                        c8026w.f33976f = byteBuffer2;
                        c8026w.f33974L = 2;
                    }
                }
                return enumC9174a;
            }
            return Unit.f28134a;
        }
        if (i12 == 1) {
            byteBuffer2 = c8026w.f33976f;
            c8027x2 = c8026w.f33975e;
            AbstractC11267qe.m20542b(objM13281E);
            if (((Number) objM13281E).intValue() == -1) {
                c8027x2.f33981d = EnumC8022s.CLOSED;
            } else {
                byteBuffer2.flip();
                c8026w.f33975e = c8027x2;
                c8026w.f33976f = byteBuffer2;
                c8026w.f33974L = 2;
            }
            return Unit.f28134a;
        }
        if (i12 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        byteBuffer2 = c8026w.f33976f;
        c8027x2 = c8026w.f33975e;
        AbstractC11267qe.m20542b(objM13281E);
        C8027x c8027x3 = c8027x2;
        byteBuffer = byteBuffer2;
        c8027x = c8027x3;
        byteBuffer.compact();
        if (c8027x.f33981d != EnumC8022s.CLOSED) {
            InterfaceC5753h0 interfaceC5753h1 = c8027x.f33978a;
            c8026w.f33975e = c8027x;
            c8026w.f33976f = byteBuffer;
            c8026w.f33974L = 1;
            objM13281E = ((C5743c0) interfaceC5753h1).m13281E(byteBuffer, c8026w);
            if (objM13281E != enumC9174a) {
                ByteBuffer byteBuffer4 = byteBuffer;
                c8027x2 = c8027x;
                byteBuffer2 = byteBuffer4;
                if (((Number) objM13281E).intValue() == -1) {
                    c8027x2.f33981d = EnumC8022s.CLOSED;
                } else {
                    byteBuffer2.flip();
                    c8026w.f33975e = c8027x2;
                    c8026w.f33976f = byteBuffer2;
                    c8026w.f33974L = 2;
                }
            }
            return enumC9174a;
        }
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: b */
    public final Object m17064b(AbstractC9529c abstractC9529c) {
        C8024u c8024u;
        Object c8007d;
        Object c8008e;
        C8027x c8027x = this;
        if (abstractC9529c instanceof C8024u) {
            c8024u = (C8024u) abstractC9529c;
            int i11 = c8024u.f33964H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c8024u.f33964H = i11 - Integer.MIN_VALUE;
            } else {
                c8024u = new C8024u(c8027x, abstractC9529c);
            }
        } else {
            c8024u = new C8024u(c8027x, abstractC9529c);
        }
        Object obj = c8024u.f33966f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c8024u.f33964H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C0222h c0222h = c8027x.f33983f;
            if (c0222h.f676b <= 0) {
                C8016m c8016m = c8027x.f33982e;
                c8027x.f33981d = c8016m.m17058a() == EnumC8019p.CLOSE ? EnumC8022s.CLOSED : EnumC8022s.HEADER;
                boolean z9 = c8016m.f33946b;
                EnumC8019p enumC8019pM17058a = c8016m.m17058a();
                Integer num = c8016m.f33955k;
                ByteBuffer byteBuffer = (ByteBuffer) c0222h.f678d;
                ByteBuffer byteBuffer2 = (ByteBuffer) c0222h.f677c;
                AbstractC6405j.m14275c(byteBuffer2);
                byteBuffer2.flip();
                ByteBuffer view = byteBuffer2.slice();
                if (num != null) {
                    byteBuffer.clear();
                    byteBuffer.asIntBuffer().put(num.intValue());
                    byteBuffer.clear();
                    AbstractC6405j.m14277e(view, "view");
                    AbstractC11714f0.m20994a(view, byteBuffer);
                }
                c0222h.f677c = null;
                ByteBuffer byteBufferAsReadOnlyBuffer = view.asReadOnlyBuffer();
                AbstractC6405j.m14277e(byteBufferAsReadOnlyBuffer, "buffer!!.run {\n        f….asReadOnlyBuffer()\n    }");
                byte[] bArr = new byte[byteBufferAsReadOnlyBuffer.remaining()];
                byteBufferAsReadOnlyBuffer.get(bArr);
                boolean z11 = c8016m.f33947c;
                boolean z12 = c8016m.f33948d;
                boolean z13 = c8016m.f33949e;
                int i13 = AbstractC8009f.f33936a[enumC8019pM17058a.ordinal()];
                if (i13 != 1) {
                    if (i13 == 2) {
                        c8007d = new C8012i(z9, EnumC8019p.TEXT, bArr, z11, z12, z13);
                    } else if (i13 == 3) {
                        c8008e = new C8008e(bArr);
                    } else if (i13 == 4) {
                        c8008e = new C8010g(true, EnumC8019p.PING, bArr, false, false, false);
                    } else {
                        if (i13 != 5) {
                            throw new C0436e0(7);
                        }
                        c8008e = new C8011h(true, EnumC8019p.PONG, bArr, false, false, false);
                    }
                    c8024u.f33965e = c8027x;
                    c8024u.f33964H = 1;
                    if (c8027x.f33984s.mo11474k(c8008e, c8024u) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    c8007d = new C8007d(z9, EnumC8019p.BINARY, bArr, z11, z12, z13);
                }
                c8008e = c8007d;
                c8024u.f33965e = c8027x;
                c8024u.f33964H = 1;
                if (c8027x.f33984s.mo11474k(c8008e, c8024u) == enumC9174a) {
                    return enumC9174a;
                }
            }
            return Unit.f28134a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c8027x = c8024u.f33965e;
        AbstractC11267qe.m20542b(obj);
        C8016m c8016m2 = c8027x.f33982e;
        AtomicReference atomicReference = c8016m2.f33945a;
        if (!atomicReference.compareAndSet(EnumC8014k.BODY, EnumC8014k.HEADER0)) {
            throw new IllegalStateException("It should be state BODY but it is " + atomicReference.get());
        }
        c8016m2.f33951g = 0;
        c8016m2.f33954j = 0L;
        c8016m2.f33953i = 0;
        c8016m2.f33955k = null;
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m17065c(ByteBuffer byteBuffer, AbstractC9529c abstractC9529c) throws C8017n, C8020q {
        C8025v c8025v;
        long j11;
        if (abstractC9529c instanceof C8025v) {
            c8025v = (C8025v) abstractC9529c;
            int i11 = c8025v.f33969L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c8025v.f33969L = i11 - Integer.MIN_VALUE;
            } else {
                c8025v = new C8025v(this, abstractC9529c);
            }
        } else {
            c8025v = new C8025v(this, abstractC9529c);
        }
        Object obj = c8025v.f33972s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c8025v.f33969L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
        } else {
            if (i12 != 1 && i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ByteBuffer byteBuffer2 = c8025v.f33971f;
            C8027x c8027x = c8025v.f33970e;
            AbstractC11267qe.m20542b(obj);
            byteBuffer = byteBuffer2;
            this = c8027x;
        }
        while (byteBuffer.hasRemaining()) {
            EnumC8022s enumC8022s = this.f33981d;
            C0222h c0222h = this.f33983f;
            C8016m c8016m = this.f33982e;
            int i13 = AbstractC8023t.f33963a[enumC8022s.ordinal()];
            if (i13 == 1) {
                c8016m.getClass();
                AtomicReference atomicReference = c8016m.f33945a;
                if (!AbstractC6405j.m14274b(byteBuffer.order(), ByteOrder.BIG_ENDIAN)) {
                    throw new IllegalArgumentException(("Buffer order should be BIG_ENDIAN but it is " + byteBuffer.order()).toString());
                }
                while (true) {
                    Object obj2 = atomicReference.get();
                    AbstractC6405j.m14275c(obj2);
                    int i14 = AbstractC8015l.f33944a[((EnumC8014k) obj2).ordinal()];
                    int i15 = 8;
                    if (i14 != 1) {
                        if (i14 == 2) {
                            int iRemaining = byteBuffer.remaining();
                            int i16 = c8016m.f33953i;
                            if (iRemaining < i16) {
                                break;
                            }
                            if (i16 == 2) {
                                j11 = ((long) byteBuffer.getShort()) & 65535;
                            } else {
                                if (i16 != 8) {
                                    throw new IllegalStateException();
                                }
                                j11 = byteBuffer.getLong();
                            }
                            c8016m.f33954j = j11;
                            atomicReference.set(c8016m.f33950f ? EnumC8014k.MASK_KEY : EnumC8014k.BODY);
                        } else {
                            if (i14 != 3) {
                                if (i14 == 4) {
                                    break;
                                }
                                throw new C0436e0(7);
                            }
                            if (byteBuffer.remaining() < 4) {
                                break;
                            }
                            c8016m.f33955k = Integer.valueOf(byteBuffer.getInt());
                            atomicReference.set(EnumC8014k.BODY);
                        }
                    } else {
                        if (byteBuffer.remaining() < 2) {
                            break;
                        }
                        byte b9 = byteBuffer.get();
                        byte b11 = byteBuffer.get();
                        c8016m.f33946b = (b9 & 128) != 0;
                        c8016m.f33947c = (b9 & 64) != 0;
                        c8016m.f33948d = (b9 & 32) != 0;
                        c8016m.f33949e = (b9 & 16) != 0;
                        int i17 = b9 & 15;
                        c8016m.f33951g = i17;
                        if (i17 == 0 && c8016m.f33952h == 0) {
                            throw new C8020q("Can't continue finished frames");
                        }
                        if (i17 == 0) {
                            c8016m.f33951g = c8016m.f33952h;
                        } else if (c8016m.f33952h != 0 && !c8016m.m17058a().m17061c()) {
                            throw new C8020q("Can't start new data frame before finishing previous one");
                        }
                        if (!c8016m.m17058a().m17061c()) {
                            c8016m.f33952h = c8016m.f33946b ? 0 : c8016m.f33951g;
                        } else if (!c8016m.f33946b) {
                            throw new C8020q("control frames can't be fragmented");
                        }
                        c8016m.f33950f = (b11 & 128) != 0;
                        int i18 = b11 & 127;
                        if (c8016m.m17058a().m17061c() && i18 > 125) {
                            throw new C8020q("control frames can't be larger than 125 bytes");
                        }
                        if (i18 == 126) {
                            i15 = 2;
                        } else if (i18 != 127) {
                            i15 = 0;
                        }
                        c8016m.f33953i = i15;
                        c8016m.f33954j = i15 == 0 ? i18 : 0L;
                        if (i15 > 0) {
                            atomicReference.set(EnumC8014k.LENGTH);
                        } else if (c8016m.f33950f) {
                            atomicReference.set(EnumC8014k.MASK_KEY);
                        } else {
                            atomicReference.set(EnumC8014k.BODY);
                        }
                    }
                }
                if (atomicReference.get() != EnumC8014k.BODY) {
                    break;
                }
                this.f33981d = EnumC8022s.BODY;
                long j12 = c8016m.f33954j;
                if (j12 > 2147483647L || j12 > this.f33980c) {
                    throw new C8017n(c8016m.f33954j);
                }
                int i19 = (int) j12;
                c0222h.getClass();
                if (c0222h.f676b != 0) {
                    throw new IllegalStateException("remaining should be 0");
                }
                c0222h.f676b = i19;
                ByteBuffer byteBuffer3 = (ByteBuffer) c0222h.f677c;
                if (byteBuffer3 == null || byteBuffer3.capacity() < i19) {
                    c0222h.f677c = ByteBuffer.allocate(i19);
                }
                ByteBuffer byteBuffer4 = (ByteBuffer) c0222h.f677c;
                AbstractC6405j.m14275c(byteBuffer4);
                byteBuffer4.clear();
                int i21 = c0222h.f676b;
                ByteBuffer byteBuffer5 = (ByteBuffer) c0222h.f677c;
                AbstractC6405j.m14275c(byteBuffer5);
                c0222h.f676b = i21 - AbstractC10275u5.m19541a(byteBuffer, byteBuffer5, c0222h.f676b);
                c8025v.f33970e = this;
                c8025v.f33971f = byteBuffer;
                c8025v.f33969L = 1;
                if (this.m17064b(c8025v) == enumC9174a) {
                    return enumC9174a;
                }
            } else if (i13 == 2) {
                int i22 = c0222h.f676b;
                ByteBuffer byteBuffer6 = (ByteBuffer) c0222h.f677c;
                AbstractC6405j.m14275c(byteBuffer6);
                c0222h.f676b = i22 - AbstractC10275u5.m19541a(byteBuffer, byteBuffer6, c0222h.f676b);
                c8025v.f33970e = this;
                c8025v.f33971f = byteBuffer;
                c8025v.f33969L = 2;
                if (this.m17064b(c8025v) == enumC9174a) {
                    return enumC9174a;
                }
            } else if (i13 == 3) {
                break;
            }
        }
        return Unit.f28134a;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f33979b;
    }
}
