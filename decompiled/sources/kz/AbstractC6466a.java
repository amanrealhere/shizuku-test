package kz;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Objects;
import java.util.function.IntUnaryOperator;
import p112e5.C4193a;
import p234j5.C6099a;
import p361oz.C8071b;
import p361oz.C8072c;
import p361oz.C8073d;

/* JADX INFO: renamed from: kz.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6466a {

    /* JADX INFO: renamed from: a */
    public static final byte[] f28271a;

    static {
        char c11 = File.separatorChar;
        f28271a = new byte[0];
        System.lineSeparator();
        EnumC6467b.LF.getClass();
        EnumC6467b.CRLF.getClass();
        ThreadLocal.withInitial(new C2848a(27));
        ThreadLocal.withInitial(new C2848a(28));
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m14373a(InputStream inputStream) throws IOException {
        int i11 = C8073d.f34137f;
        final C8072c c8072c = new C8072c();
        Charset.defaultCharset();
        Charset.defaultCharset();
        new IntUnaryOperator() { // from class: lz.a
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i12) {
                c8072c.getClass();
                if (i12 <= Integer.MAX_VALUE) {
                    return i12;
                }
                throw new IllegalArgumentException(String.format("Request %,d exceeds maximum %,d", Integer.valueOf(i12), Integer.valueOf(EnumC1814f0.EDITION_MAX_VALUE)));
            }
        };
        C8073d c8073d = new C8073d();
        C8071b c8071b = new C8071b(new C4193a(19), new C6099a(2, c8073d));
        try {
            byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
            Objects.requireNonNull(inputStream, "inputStream");
            while (true) {
                int i12 = inputStream.read(bArr);
                if (-1 == i12) {
                    byte[] bArrM17161d = c8073d.m17161d();
                    c8071b.close();
                    return bArrM17161d;
                }
                c8071b.write(bArr, 0, i12);
            }
        } catch (Throwable th2) {
            try {
                c8071b.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
