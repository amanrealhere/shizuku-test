package io.ktor.utils.p222io;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import io.ktor.utils.p222io.internal.AbstractC5763h;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.C6413r;
import kotlin.jvm.internal.C6415t;
import kotlin.jvm.internal.Ref$BooleanRef;
import p268kt.C6438c;
import p522w9.AbstractC11115id;

/* JADX INFO: renamed from: io.ktor.utils.io.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C5806r extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Ref$BooleanRef f26260H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Appendable f26261L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C6413r f26262M;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6415t f26263b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f26264c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ char[] f26265d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6413r f26266e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6413r f26267f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Ref$BooleanRef f26268s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5806r(C6415t c6415t, int i11, char[] cArr, C6413r c6413r, C6413r c6413r2, Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, Appendable appendable, C6413r c6413r3) {
        super(1);
        this.f26263b = c6415t;
        this.f26264c = i11;
        this.f26265d = cArr;
        this.f26266e = c6413r;
        this.f26267f = c6413r2;
        this.f26268s = ref$BooleanRef;
        this.f26260H = ref$BooleanRef2;
        this.f26261L = appendable;
        this.f26262M = c6413r3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException {
        int i11;
        long jM20409a;
        long jM20409a2;
        boolean z9;
        int i12;
        boolean z11;
        boolean z12;
        char c11;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        char c12;
        boolean z19;
        boolean z21;
        boolean z22;
        ByteBuffer buffer = (ByteBuffer) obj;
        AbstractC6405j.m14278f(buffer, "buffer");
        int iPosition = buffer.position();
        C6415t c6415t = this.f26263b;
        ByteBuffer byteBuffer = (ByteBuffer) c6415t.f28155a;
        if (byteBuffer != null) {
            int iLimit = buffer.limit();
            buffer.limit(Math.min(buffer.limit(), byteBuffer.remaining() + buffer.position()));
            byteBuffer.put(buffer);
            byteBuffer.flip();
            buffer.limit(iLimit);
        } else {
            byteBuffer = buffer;
        }
        int i13 = this.f26264c;
        C6413r c6413r = this.f26266e;
        char[] out = this.f26265d;
        int length = out.length;
        if (i13 != Integer.MAX_VALUE) {
            length = Math.min(length, i13 - c6413r.f28153a);
        }
        AbstractC6405j.m14278f(out, "out");
        if (byteBuffer.hasArray()) {
            byte[] bArrArray = byteBuffer.array();
            int iPosition2 = byteBuffer.position() + byteBuffer.arrayOffset();
            int iRemaining = byteBuffer.remaining() + iPosition2;
            if (iPosition2 > iRemaining) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iRemaining > bArrArray.length) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (length > out.length) {
                throw AbstractC11115id.m20410b(length, out.length);
            }
            boolean z23 = false;
            int i14 = 0;
            while (true) {
                if (iPosition2 >= iRemaining || i14 >= length) {
                    i11 = iPosition;
                    z16 = z23;
                    byteBuffer.position(iPosition2 - byteBuffer.arrayOffset());
                    jM20409a2 = AbstractC11115id.m20409a(i14, 0);
                    z23 = z16;
                } else {
                    int i15 = iPosition2 + 1;
                    byte b9 = bArrArray[iPosition2];
                    if (b9 >= 0) {
                        char c13 = (char) b9;
                        i11 = iPosition;
                        if (c13 == '\r') {
                            z17 = true;
                            z23 = true;
                        } else if (c13 == '\n') {
                            z17 = false;
                            z23 = false;
                        } else {
                            z17 = !z23;
                        }
                        if (z17) {
                            out[i14] = c13;
                            i14++;
                            iPosition2 = i15;
                            iPosition = i11;
                        } else {
                            byteBuffer.position(iPosition2 - byteBuffer.arrayOffset());
                            jM20409a2 = AbstractC11115id.m20409a(i14, -1);
                        }
                    } else {
                        i11 = iPosition;
                        z16 = z23;
                        if ((b9 & 224) == 192) {
                            if (i15 >= iRemaining) {
                                byteBuffer.position(iPosition2 - byteBuffer.arrayOffset());
                                jM20409a2 = AbstractC11115id.m20409a(i14, 2);
                            } else {
                                int i16 = iPosition2 + 2;
                                char c14 = (char) ((bArrArray[i15] & 63) | ((b9 & 31) << 6));
                                if (c14 == '\r') {
                                    z22 = true;
                                    z16 = true;
                                } else if (c14 == '\n') {
                                    z22 = false;
                                    z16 = false;
                                } else {
                                    z22 = !z16;
                                }
                                if (z22) {
                                    out[i14] = c14;
                                    iPosition2 = i16;
                                    i14++;
                                    iPosition = i11;
                                    z23 = z16;
                                } else {
                                    byteBuffer.position(iPosition2 - byteBuffer.arrayOffset());
                                    jM20409a2 = AbstractC11115id.m20409a(i14, -1);
                                }
                            }
                            z23 = z16;
                        } else if ((b9 & 240) == 224) {
                            if (iRemaining - i15 < 2) {
                                byteBuffer.position(iPosition2 - byteBuffer.arrayOffset());
                                jM20409a2 = AbstractC11115id.m20409a(i14, 3);
                                z23 = z16;
                            } else {
                                byte b11 = bArrArray[i15];
                                i15 = iPosition2 + 3;
                                char c15 = (char) ((bArrArray[iPosition2 + 2] & 63) | ((b11 & 63) << 6) | ((b9 & 15) << 12));
                                if (c15 == '\r') {
                                    z23 = true;
                                    z18 = true;
                                } else {
                                    if (c15 == '\n') {
                                        z23 = false;
                                    } else if (z16) {
                                        z23 = z16;
                                    } else {
                                        z18 = true;
                                        z23 = z16;
                                    }
                                    z18 = false;
                                }
                                if (z18) {
                                    out[i14] = c15;
                                    i14++;
                                    iPosition2 = i15;
                                    iPosition = i11;
                                } else {
                                    byteBuffer.position((iPosition2 - 1) - byteBuffer.arrayOffset());
                                    jM20409a2 = AbstractC11115id.m20409a(i14, -1);
                                }
                            }
                        } else {
                            if ((b9 & 248) != 240) {
                                AbstractC11115id.m20412d(b9);
                                throw null;
                            }
                            if (iRemaining - i15 < 3) {
                                byteBuffer.position(iPosition2 - byteBuffer.arrayOffset());
                                jM20409a2 = AbstractC11115id.m20409a(i14, 4);
                            } else {
                                int i17 = iPosition2 + 4;
                                int i18 = ((bArrArray[iPosition2 + 2] & 63) << 6) | ((bArrArray[i15] & 63) << 12) | ((b9 & 7) << 18) | (bArrArray[iPosition2 + 3] & 63);
                                if (i18 > 1114111) {
                                    AbstractC11115id.m20411c(i18);
                                    throw null;
                                }
                                if (length - i14 >= 2) {
                                    char c16 = (char) ((i18 >>> 10) + 55232);
                                    char c17 = (char) ((i18 & 1023) + 56320);
                                    if (c16 == '\r') {
                                        z19 = true;
                                        z16 = true;
                                        c12 = '\n';
                                    } else {
                                        c12 = '\n';
                                        if (c16 == '\n') {
                                            z19 = false;
                                            z16 = false;
                                        } else {
                                            z19 = !z16;
                                        }
                                    }
                                    if (z19) {
                                        if (c17 == '\r') {
                                            z21 = true;
                                            z16 = true;
                                        } else if (c17 == c12) {
                                            z21 = false;
                                            z16 = false;
                                        } else {
                                            z21 = !z16;
                                        }
                                        if (z21) {
                                            int i19 = i14 + 1;
                                            out[i14] = c16;
                                            i14 += 2;
                                            out[i19] = c17;
                                            iPosition = i11;
                                            z23 = z16;
                                            iPosition2 = i17;
                                        }
                                    }
                                    z23 = z16;
                                    byteBuffer.position(iPosition2 - byteBuffer.arrayOffset());
                                    jM20409a2 = AbstractC11115id.m20409a(i14, -1);
                                } else {
                                    byteBuffer.position(iPosition2 - byteBuffer.arrayOffset());
                                    jM20409a2 = AbstractC11115id.m20409a(i14, 0);
                                }
                            }
                            z23 = z16;
                        }
                    }
                }
                int i21 = (int) (jM20409a2 & SeslTokenColorPrimitives.basic_token_gray_white);
                if (i21 == -1) {
                    int i22 = (int) (jM20409a2 >> 32);
                    if (z23) {
                        jM20409a2 = AbstractC11115id.m20409a(i22 - 1, -1);
                    } else {
                        byteBuffer.position(byteBuffer.position() + 1);
                        if (i22 > 0) {
                            int i23 = i22 - 1;
                            if (out[i23] == '\r') {
                                jM20409a2 = AbstractC11115id.m20409a(i23, -1);
                            }
                        }
                    }
                } else if (i21 == 0 && z23) {
                    byteBuffer.position(byteBuffer.position() - 1);
                    jM20409a2 = AbstractC11115id.m20409a(((int) (jM20409a2 >> 32)) - 1, 2);
                }
            }
        } else {
            i11 = iPosition;
            if (length > out.length) {
                throw AbstractC11115id.m20410b(length, out.length);
            }
            boolean z24 = false;
            int i24 = 0;
            while (true) {
                if (!byteBuffer.hasRemaining() || i24 >= length) {
                    jM20409a = AbstractC11115id.m20409a(i24, 0);
                    jM20409a2 = jM20409a;
                    break;
                }
                byte b12 = byteBuffer.get();
                if (b12 >= 0) {
                    char c18 = (char) b12;
                    if (c18 == '\r') {
                        z24 = true;
                        z9 = true;
                    } else {
                        if (c18 == '\n') {
                            z24 = false;
                        } else if (!z24) {
                            z9 = true;
                        }
                        z9 = false;
                    }
                    if (!z9) {
                        byteBuffer.position(byteBuffer.position() - 1);
                        jM20409a2 = AbstractC11115id.m20409a(i24, -1);
                        break;
                    }
                    i12 = i24 + 1;
                    out[i24] = c18;
                    i24 = i12;
                } else if ((b12 & 224) == 192) {
                    if (!byteBuffer.hasRemaining()) {
                        byteBuffer.position(byteBuffer.position() - 1);
                        jM20409a2 = AbstractC11115id.m20409a(i24, 2);
                        break;
                    }
                    char c19 = (char) (((b12 & 31) << 6) | (byteBuffer.get() & 63));
                    if (c19 == '\r') {
                        z24 = true;
                        z11 = true;
                    } else {
                        if (c19 == '\n') {
                            z24 = false;
                        } else if (!z24) {
                            z11 = true;
                        }
                        z11 = false;
                    }
                    if (!z11) {
                        byteBuffer.position(byteBuffer.position() - 2);
                        jM20409a2 = AbstractC11115id.m20409a(i24, -1);
                        break;
                    }
                    i12 = i24 + 1;
                    out[i24] = c19;
                    i24 = i12;
                } else {
                    if ((b12 & 240) != 224) {
                        if ((b12 & 248) != 240) {
                            AbstractC11115id.m20412d(b12);
                            throw null;
                        }
                        if (byteBuffer.remaining() < 3) {
                            byteBuffer.position(byteBuffer.position() - 1);
                            jM20409a2 = AbstractC11115id.m20409a(i24, 4);
                            break;
                        }
                        int i25 = ((b12 & 7) << 18) | ((byteBuffer.get() & 63) << 12) | ((byteBuffer.get() & 63) << 6) | (byteBuffer.get() & 63);
                        if (i25 > 1114111) {
                            AbstractC11115id.m20411c(i25);
                            throw null;
                        }
                        if (length - i24 < 2) {
                            byteBuffer.position(byteBuffer.position() - 4);
                            jM20409a = AbstractC11115id.m20409a(i24, 0);
                            jM20409a2 = jM20409a;
                            break;
                        }
                        char c21 = (char) ((i25 >>> 10) + 55232);
                        char c22 = (char) ((i25 & 1023) + 56320);
                        if (c21 == '\r') {
                            z14 = true;
                            z13 = true;
                            c11 = '\n';
                        } else {
                            c11 = '\n';
                            if (c21 == '\n') {
                                z14 = false;
                                z13 = false;
                            } else if (z24) {
                                z13 = z24;
                                z14 = false;
                            } else {
                                z13 = z24;
                                z14 = true;
                            }
                        }
                        if (z14) {
                            if (c22 == '\r') {
                                z24 = true;
                                z15 = true;
                            } else {
                                if (c22 == c11) {
                                    z24 = false;
                                } else if (z13) {
                                    z24 = z13;
                                } else {
                                    z15 = true;
                                    z24 = z13;
                                }
                                z15 = false;
                            }
                            if (z15) {
                                int i26 = i24 + 1;
                                out[i24] = c21;
                                i24 += 2;
                                out[i26] = c22;
                            }
                        } else {
                            z24 = z13;
                        }
                        byteBuffer.position(byteBuffer.position() - 4);
                        jM20409a2 = AbstractC11115id.m20409a(i24, -1);
                        break;
                    }
                    if (byteBuffer.remaining() < 2) {
                        byteBuffer.position(byteBuffer.position() - 1);
                        jM20409a2 = AbstractC11115id.m20409a(i24, 3);
                        break;
                    }
                    char c23 = (char) (((b12 & 15) << 12) | ((byteBuffer.get() & 63) << 6) | (byteBuffer.get() & 63));
                    if (c23 == '\r') {
                        z24 = true;
                        z12 = true;
                    } else {
                        if (c23 == '\n') {
                            z24 = false;
                        } else if (!z24) {
                            z12 = true;
                        }
                        z12 = false;
                    }
                    if (!z12) {
                        byteBuffer.position(byteBuffer.position() - 3);
                        jM20409a2 = AbstractC11115id.m20409a(i24, -1);
                        break;
                    }
                    i12 = i24 + 1;
                    out[i24] = c23;
                    i24 = i12;
                }
            }
            int i27 = (int) (jM20409a2 & SeslTokenColorPrimitives.basic_token_gray_white);
            if (i27 == -1) {
                int i28 = (int) (jM20409a2 >> 32);
                if (z24) {
                    jM20409a2 = AbstractC11115id.m20409a(i28 - 1, -1);
                } else {
                    byteBuffer.position(byteBuffer.position() + 1);
                    if (i28 > 0) {
                        int i29 = i28 - 1;
                        if (out[i29] == '\r') {
                            jM20409a2 = AbstractC11115id.m20409a(i29, -1);
                        }
                    }
                }
            } else if (i27 == 0 && z24) {
                byteBuffer.position(byteBuffer.position() - 1);
                jM20409a2 = AbstractC11115id.m20409a(((int) (jM20409a2 >> 32)) - 1, 2);
            }
        }
        ByteBuffer byteBuffer2 = (ByteBuffer) c6415t.f28155a;
        C6413r c6413r2 = this.f26262M;
        if (byteBuffer2 != null) {
            buffer.position((byteBuffer2.position() + i11) - c6413r2.f28153a);
            AbstractC5763h.f26121b.mo13349R(byteBuffer2);
            c6415t.f28155a = null;
            c6413r2.f28153a = 0;
        }
        int i31 = (int) (jM20409a2 >> 32);
        int i32 = (int) (jM20409a2 & SeslTokenColorPrimitives.basic_token_gray_white);
        this.f26267f.f28153a = Math.max(1, i32);
        Ref$BooleanRef ref$BooleanRef = this.f26268s;
        int i33 = -1;
        if (i32 == -1) {
            ref$BooleanRef.f28135a = true;
        }
        if (i32 != -1) {
            if (buffer.hasRemaining() && buffer.get(buffer.position()) == 13) {
                buffer.position(buffer.position() + 1);
                this.f26260H.f28135a = true;
            }
            i33 = -1;
        }
        if (i32 != i33 && buffer.hasRemaining() && buffer.get(buffer.position()) == 10) {
            buffer.position(buffer.position() + 1);
            ref$BooleanRef.f28135a = true;
        }
        Appendable appendable = this.f26261L;
        if (appendable instanceof StringBuilder) {
            ((StringBuilder) appendable).append(out, 0, i31);
        } else {
            appendable.append(CharBuffer.wrap(out, 0, i31), 0, i31);
        }
        c6413r.f28153a += i31;
        if (i31 == 0 && buffer.remaining() < i32) {
            Object objMo13350k = AbstractC5763h.f26121b.mo13350k();
            c6413r2.f28153a = buffer.remaining();
            ((ByteBuffer) objMo13350k).put(buffer);
            c6415t.f28155a = objMo13350k;
        }
        if (i13 == Integer.MAX_VALUE || c6413r.f28153a < i13 || ref$BooleanRef.f28135a) {
            return Unit.f28134a;
        }
        throw new C6438c("Line is longer than limit");
    }
}
