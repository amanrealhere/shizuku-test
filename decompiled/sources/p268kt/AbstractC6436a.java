package p268kt;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.MalformedInputException;
import kotlin.jvm.internal.AbstractC6405j;
import mt.C7308b;
import p247jt.AbstractC6191b;
import p522w9.AbstractC11151kc;

/* JADX INFO: renamed from: kt.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6436a {

    /* JADX INFO: renamed from: a */
    public static final CharBuffer f28219a = CharBuffer.allocate(0);

    /* JADX INFO: renamed from: b */
    public static final ByteBuffer f28220b;

    static {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
        AbstractC6405j.m14275c(byteBufferAllocate);
        f28220b = byteBufferAllocate;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m14320a(CharsetEncoder charsetEncoder, C7308b c7308b) {
        ByteBuffer byteBuffer = c7308b.f29794a;
        int i11 = c7308b.f29796c;
        int i12 = c7308b.f29798e - i11;
        ByteBuffer byteBuffer2 = AbstractC6191b.f27533a;
        ByteBuffer byteBufferM20443c = AbstractC11151kc.m20443c(byteBuffer, i11, i12);
        CoderResult coderResultEncode = charsetEncoder.encode(f28219a, byteBufferM20443c, true);
        if (coderResultEncode.isMalformed() || coderResultEncode.isUnmappable()) {
            m14324e(coderResultEncode);
        }
        boolean zIsUnderflow = coderResultEncode.isUnderflow();
        if (byteBufferM20443c.limit() != i12) {
            throw new IllegalStateException("Buffer's limit change is not allowed");
        }
        c7308b.m15020a(byteBufferM20443c.position());
        return zIsUnderflow;
    }

    /* JADX INFO: renamed from: b */
    public static final int m14321b(CharsetEncoder charsetEncoder, CharSequence input, int i11, int i12, C7308b c7308b) {
        AbstractC6405j.m14278f(input, "input");
        CharBuffer charBufferWrap = CharBuffer.wrap(input, i11, i12);
        int iRemaining = charBufferWrap.remaining();
        ByteBuffer byteBuffer = c7308b.f29794a;
        int i13 = c7308b.f29796c;
        int i14 = c7308b.f29798e - i13;
        ByteBuffer byteBuffer2 = AbstractC6191b.f27533a;
        ByteBuffer byteBufferM20443c = AbstractC11151kc.m20443c(byteBuffer, i13, i14);
        CoderResult coderResultEncode = charsetEncoder.encode(charBufferWrap, byteBufferM20443c, false);
        if (coderResultEncode.isMalformed() || coderResultEncode.isUnmappable()) {
            m14324e(coderResultEncode);
        }
        if (byteBufferM20443c.limit() != i14) {
            throw new IllegalStateException("Buffer's limit change is not allowed");
        }
        c7308b.m15020a(byteBufferM20443c.position());
        return iRemaining - charBufferWrap.remaining();
    }

    /* JADX INFO: renamed from: c */
    public static final byte[] m14322c(CharsetEncoder charsetEncoder, String input, int i11) {
        AbstractC6405j.m14278f(input, "input");
        if (i11 == input.length()) {
            byte[] bytes = input.getBytes(charsetEncoder.charset());
            AbstractC6405j.m14277e(bytes, "input as java.lang.String).getBytes(charset())");
            return bytes;
        }
        String strSubstring = input.substring(0, i11);
        AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        byte[] bytes2 = strSubstring.getBytes(charsetEncoder.charset());
        AbstractC6405j.m14277e(bytes2, "input.substring(fromInde…ring).getBytes(charset())");
        return bytes2;
    }

    /* JADX INFO: renamed from: d */
    public static final String m14323d(Charset charset) {
        AbstractC6405j.m14278f(charset, "<this>");
        String strName = charset.name();
        AbstractC6405j.m14277e(strName, "name()");
        return strName;
    }

    /* JADX INFO: renamed from: e */
    public static final void m14324e(CoderResult coderResult) {
        try {
            coderResult.throwException();
        } catch (MalformedInputException e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "Failed to decode bytes";
            }
            throw new C6437b(message);
        }
    }
}
