package p522w9;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import kotlin.jvm.internal.AbstractC6405j;
import lt.AbstractC6850h;
import lt.C6845c;
import lt.C6846d;
import mt.AbstractC7309c;
import mt.C7308b;
import p247jt.AbstractC6191b;
import p268kt.AbstractC6436a;

/* JADX INFO: renamed from: w9.hd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11096hd {
    /* JADX INFO: renamed from: a */
    public static final String m20399a(CharsetDecoder charsetDecoder, AbstractC6850h input) throws Throwable {
        CoderResult coderResultDecode;
        C7308b c7308bM15634e;
        AbstractC6405j.m14278f(input, "input");
        StringBuilder sb2 = new StringBuilder((int) Math.min(EnumC1814f0.EDITION_MAX_VALUE, input instanceof C6846d ? input.m15046l() : Math.max(input.m15046l(), 16L)));
        CharBuffer charBuffer = AbstractC6436a.f28219a;
        CharBuffer charBufferAllocate = CharBuffer.allocate(SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
        boolean z9 = true;
        C7308b c7308bM15633d = AbstractC7309c.m15633d(input, 1);
        int iRemaining = 0;
        if (c7308bM15633d != null) {
            int i11 = 1;
            int i12 = 1;
            int iRemaining2 = 0;
            while (true) {
                try {
                    int i13 = c7308bM15633d.f29796c;
                    int i14 = c7308bM15633d.f29795b;
                    int i15 = i13 - i14;
                    if (i15 >= i11) {
                        int i16 = EnumC1814f0.EDITION_MAX_VALUE - iRemaining2;
                        if (i16 != 0) {
                            try {
                                ByteBuffer byteBuffer = c7308bM15633d.f29794a;
                                ByteBuffer byteBuffer2 = AbstractC6191b.f27533a;
                                ByteBuffer byteBufferM20443c = AbstractC11151kc.m20443c(byteBuffer, i14, i15);
                                charBufferAllocate.clear();
                                if (i16 < 8192) {
                                    charBufferAllocate.limit(i16);
                                }
                                CoderResult coderResultDecode2 = charsetDecoder.decode(byteBufferM20443c, charBufferAllocate, false);
                                charBufferAllocate.flip();
                                iRemaining2 += charBufferAllocate.remaining();
                                sb2.append((CharSequence) charBufferAllocate);
                                if (coderResultDecode2.isMalformed() || coderResultDecode2.isUnmappable()) {
                                    AbstractC6436a.m14324e(coderResultDecode2);
                                }
                                i12 = (coderResultDecode2.isUnderflow() && byteBufferM20443c.hasRemaining()) ? i12 + 1 : 1;
                                if (byteBufferM20443c.limit() != i15) {
                                    throw new IllegalStateException("Buffer's limit change is not allowed");
                                }
                                c7308bM15633d.m15022c(byteBufferM20443c.position());
                                i11 = i12;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                            th = th;
                            if (z9) {
                                AbstractC7309c.m15630a(input, c7308bM15633d);
                            }
                            throw th;
                        }
                        i11 = 0;
                        i15 = c7308bM15633d.f29796c - c7308bM15633d.f29795b;
                    }
                    if (i15 == 0) {
                        try {
                            c7308bM15634e = AbstractC7309c.m15634e(input, c7308bM15633d);
                        } catch (Throwable th3) {
                            th = th3;
                            z9 = false;
                        }
                    } else if (i15 < i11 || c7308bM15633d.f29799f - c7308bM15633d.f29798e < 8) {
                        AbstractC7309c.m15630a(input, c7308bM15633d);
                        c7308bM15634e = AbstractC7309c.m15633d(input, i11);
                    } else {
                        c7308bM15634e = c7308bM15633d;
                    }
                    if (c7308bM15634e == null) {
                        break;
                    }
                    if (i11 <= 0) {
                        iRemaining = 1;
                        c7308bM15633d = c7308bM15634e;
                        break;
                    }
                    c7308bM15633d = c7308bM15634e;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            if (iRemaining != 0) {
                AbstractC7309c.m15630a(input, c7308bM15633d);
            }
            iRemaining = iRemaining2;
        }
        do {
            charBufferAllocate.clear();
            int i17 = EnumC1814f0.EDITION_MAX_VALUE - iRemaining;
            if (i17 == 0) {
                break;
            }
            if (i17 < 8192) {
                charBufferAllocate.limit(i17);
            }
            coderResultDecode = charsetDecoder.decode(AbstractC6436a.f28220b, charBufferAllocate, true);
            charBufferAllocate.flip();
            iRemaining += charBufferAllocate.remaining();
            sb2.append((CharSequence) charBufferAllocate);
            if (coderResultDecode.isUnmappable() || coderResultDecode.isMalformed()) {
                AbstractC6436a.m14324e(coderResultDecode);
            }
        } while (coderResultDecode.isOverflow());
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static final C6846d m20400b(CharsetEncoder charsetEncoder, CharSequence input, int i11, int i12) {
        AbstractC6405j.m14278f(input, "input");
        C6845c c6845c = new C6845c();
        try {
            m20401c(charsetEncoder, c6845c, input, i11, i12);
            return c6845c.m15032r();
        } catch (Throwable th2) {
            c6845c.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m20401c(CharsetEncoder charsetEncoder, C6845c destination, CharSequence input, int i11, int i12) {
        int i13;
        AbstractC6405j.m14278f(destination, "destination");
        AbstractC6405j.m14278f(input, "input");
        if (i11 >= i12) {
            return;
        }
        C7308b c7308bM15635f = AbstractC7309c.m15635f(destination, 1, null);
        while (true) {
            try {
                int iM14321b = AbstractC6436a.m14321b(charsetEncoder, input, i11, i12, c7308bM15635f);
                if (iM14321b < 0) {
                    throw new IllegalStateException("Check failed.");
                }
                i11 += iM14321b;
                if (i11 >= i12) {
                    i13 = 0;
                } else {
                    i13 = iM14321b == 0 ? 8 : 1;
                }
                if (i13 > 0) {
                    c7308bM15635f = AbstractC7309c.m15635f(destination, i13, c7308bM15635f);
                } else {
                    destination.m15026a();
                    C7308b c7308bM15635f2 = AbstractC7309c.m15635f(destination, 1, null);
                    int i14 = 1;
                    while (true) {
                        try {
                            i14 = AbstractC6436a.m14320a(charsetEncoder, c7308bM15635f2) ? 0 : i14 + 1;
                            if (i14 <= 0) {
                                destination.m15026a();
                                return;
                            }
                            c7308bM15635f2 = AbstractC7309c.m15635f(destination, 1, c7308bM15635f2);
                        } catch (Throwable th2) {
                            destination.m15026a();
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                destination.m15026a();
                throw th3;
            }
        }
    }
}
