package p513vy;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12602r1;

/* JADX INFO: renamed from: vy.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C10884w {

    /* JADX INFO: renamed from: d */
    public static final Pattern f43341d = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: e */
    public static final Pattern f43342e = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: a */
    public final String f43343a;

    /* JADX INFO: renamed from: b */
    public final String f43344b;

    /* JADX INFO: renamed from: c */
    public final String[] f43345c;

    public C10884w(String str, String str2, String[] strArr) {
        this.f43343a = str;
        this.f43344b = str2;
        this.f43345c = strArr;
    }

    /* JADX INFO: renamed from: a */
    public final Charset m20278a(Charset charset) {
        String str;
        String[] strArr = this.f43345c;
        int i11 = 0;
        int iM22135a = AbstractC12602r1.m22135a(0, strArr.length - 1, 2);
        if (iM22135a < 0) {
            str = null;
            break;
        }
        while (true) {
            if (!AbstractC12172v.m21687h(strArr[i11], "charset", true)) {
                if (i11 == iM22135a) {
                    str = null;
                    break;
                }
                i11 += 2;
            } else {
                str = strArr[i11 + 1];
                break;
            }
        }
        if (str == null) {
            return charset;
        }
        try {
            return Charset.forName(str);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C10884w) && AbstractC6405j.m14274b(((C10884w) obj).f43343a, this.f43343a);
    }

    public final int hashCode() {
        return this.f43343a.hashCode();
    }

    public final String toString() {
        return this.f43343a;
    }
}
