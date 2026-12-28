package p522w9;

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import kotlin.jvm.internal.AbstractC6405j;
import lt.AbstractC6850h;
import lt.C6845c;
import lt.C6846d;
import mt.AbstractC7309c;
import mt.C7308b;
import p566xx.AbstractC12151a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: w9.ne */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11210ne {
    /* JADX INFO: renamed from: a */
    public static final void m20505a(int i11) {
        throw new EOFException(AbstractC8471a.m17546g(i11, "Premature end of stream: expected ", " bytes"));
    }

    /* JADX INFO: renamed from: b */
    public static final byte[] m20506b(C6846d c6846d, int i11) {
        AbstractC6405j.m14278f(c6846d, "<this>");
        if (i11 == 0) {
            return AbstractC7309c.f30894a;
        }
        byte[] bArr = new byte[i11];
        AbstractC11097he.m20402a(c6846d, bArr, i11);
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ byte[] m20507c(C6846d c6846d) {
        long jM15046l = c6846d.m15046l();
        if (jM15046l <= 2147483647L) {
            return m20506b(c6846d, (int) jM15046l);
        }
        throw new IllegalArgumentException("Unable to convert to a ByteArray: packet is too big");
    }

    /* JADX INFO: renamed from: d */
    public static String m20508d(AbstractC6850h abstractC6850h, Charset charset) {
        AbstractC6405j.m14278f(abstractC6850h, "<this>");
        AbstractC6405j.m14278f(charset, "charset");
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        AbstractC6405j.m14277e(charsetDecoderNewDecoder, "charset.newDecoder()");
        return AbstractC11096hd.m20399a(charsetDecoderNewDecoder, abstractC6850h);
    }

    /* JADX INFO: renamed from: e */
    public static final void m20509e(C6845c c6845c, CharSequence text, int i11, int i12, Charset charset) {
        int i13;
        AbstractC6405j.m14278f(c6845c, "<this>");
        AbstractC6405j.m14278f(text, "text");
        AbstractC6405j.m14278f(charset, "charset");
        if (charset != AbstractC12151a.f46090a) {
            CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
            AbstractC6405j.m14277e(charsetEncoderNewEncoder, "charset.newEncoder()");
            AbstractC11096hd.m20401c(charsetEncoderNewEncoder, c6845c, text, i11, i12);
            return;
        }
        C7308b c7308bM15635f = AbstractC7309c.m15635f(c6845c, 1, null);
        int i14 = i11;
        while (true) {
            try {
                CharSequence charSequence = text;
                int i15 = i12;
                int iM15631b = AbstractC7309c.m15631b(c7308bM15635f.f29794a, charSequence, i14, i15, c7308bM15635f.f29796c, c7308bM15635f.f29798e);
                int i16 = ((short) (iM15631b >>> 16)) & 65535;
                i14 += i16;
                c7308bM15635f.m15020a(((short) (iM15631b & 65535)) & 65535);
                if (i16 != 0 || i14 >= i15) {
                    i13 = i14 < i15 ? 1 : 0;
                } else {
                    i13 = 8;
                }
                if (i13 <= 0) {
                    c6845c.m15026a();
                    return;
                } else {
                    c7308bM15635f = AbstractC7309c.m15635f(c6845c, i13, c7308bM15635f);
                    text = charSequence;
                    i12 = i15;
                }
            } catch (Throwable th2) {
                c6845c.m15026a();
                throw th2;
            }
        }
    }
}
