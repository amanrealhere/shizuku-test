package ws;

import java.nio.charset.Charset;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: ws.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC11475g {

    /* JADX INFO: renamed from: a */
    public static final byte[] f44438a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f44439b;

    /* JADX INFO: renamed from: c */
    public static final byte[] f44440c;

    /* JADX INFO: renamed from: d */
    public static final byte[] f44441d;

    static {
        Charset charset = AbstractC12151a.f46090a;
        byte[] bytes = "master secret".getBytes(charset);
        AbstractC6405j.m14277e(bytes, "this as java.lang.String).getBytes(charset)");
        f44438a = bytes;
        byte[] bytes2 = "key expansion".getBytes(charset);
        AbstractC6405j.m14277e(bytes2, "this as java.lang.String).getBytes(charset)");
        f44439b = bytes2;
        byte[] bytes3 = "client finished".getBytes(charset);
        AbstractC6405j.m14277e(bytes3, "this as java.lang.String).getBytes(charset)");
        f44440c = bytes3;
        byte[] bytes4 = "server finished".getBytes(charset);
        AbstractC6405j.m14277e(bytes4, "this as java.lang.String).getBytes(charset)");
        f44441d = bytes4;
    }

    /* JADX INFO: renamed from: a */
    public static final SecretKeySpec m20703a(C11467c suite, byte[] bArr) {
        AbstractC6405j.m14278f(suite, "suite");
        int i11 = suite.f44421p * 2;
        int i12 = suite.f44420o;
        String str = suite.f44410e;
        return new SecretKeySpec(bArr, i11, i12, AbstractC12165o.m21666U(str, "/", str));
    }

    /* JADX INFO: renamed from: b */
    public static final SecretKeySpec m20704b(C11467c suite, byte[] bArr) {
        AbstractC6405j.m14278f(suite, "suite");
        int i11 = suite.f44421p * 2;
        int i12 = suite.f44420o;
        String str = suite.f44410e;
        return new SecretKeySpec(bArr, i11 + i12, i12, AbstractC12165o.m21666U(str, "/", str));
    }
}
