package p403qr;

import androidx.fragment.app.C0468m0;
import bw.C1219i;
import ec.C4223b;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: qr.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8610b {

    /* JADX INFO: renamed from: h */
    public static final C8610b f36304h;

    /* JADX INFO: renamed from: a */
    public final C8660r f36305a;

    /* JADX INFO: renamed from: b */
    public final Executor f36306b;

    /* JADX INFO: renamed from: c */
    public final Object[][] f36307c;

    /* JADX INFO: renamed from: d */
    public final List f36308d;

    /* JADX INFO: renamed from: e */
    public final Boolean f36309e;

    /* JADX INFO: renamed from: f */
    public final Integer f36310f;

    /* JADX INFO: renamed from: g */
    public final Integer f36311g;

    static {
        C1219i c1219i = new C1219i(6, false);
        c1219i.f5121d = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
        c1219i.f5123f = Collections.EMPTY_LIST;
        f36304h = new C8610b(c1219i);
    }

    public C8610b(C1219i c1219i) {
        this.f36305a = (C8660r) c1219i.f5119b;
        this.f36306b = (Executor) c1219i.f5120c;
        this.f36307c = (Object[][]) c1219i.f5121d;
        this.f36308d = (List) c1219i.f5123f;
        this.f36309e = (Boolean) c1219i.f5122e;
        this.f36310f = (Integer) c1219i.f5124s;
        this.f36311g = (Integer) c1219i.f5117H;
    }

    /* JADX INFO: renamed from: c */
    public static C1219i m17683c(C8610b c8610b) {
        C1219i c1219i = new C1219i(6, false);
        c1219i.f5119b = c8610b.f36305a;
        c1219i.f5120c = c8610b.f36306b;
        c1219i.f5121d = c8610b.f36307c;
        c1219i.f5123f = c8610b.f36308d;
        c1219i.f5122e = c8610b.f36309e;
        c1219i.f5124s = c8610b.f36310f;
        c1219i.f5117H = c8610b.f36311g;
        return c1219i;
    }

    /* JADX INFO: renamed from: a */
    public final Object m17684a(C4223b c4223b) {
        AbstractC12580pf.m22112i(c4223b, "key");
        int i11 = 0;
        while (true) {
            Object[][] objArr = this.f36307c;
            if (i11 >= objArr.length) {
                return null;
            }
            if (c4223b.equals(objArr[i11][0])) {
                return objArr[i11][1];
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m17685b() {
        return Boolean.TRUE.equals(this.f36309e);
    }

    /* JADX INFO: renamed from: d */
    public final C8610b m17686d(C8660r c8660r) {
        C1219i c1219iM17683c = m17683c(this);
        c1219iM17683c.f5119b = c8660r;
        return new C8610b(c1219iM17683c);
    }

    /* JADX INFO: renamed from: e */
    public final C8610b m17687e(C4223b c4223b, Object obj) {
        Object[][] objArr;
        AbstractC12580pf.m22112i(c4223b, "key");
        AbstractC12580pf.m22112i(obj, "value");
        C1219i c1219iM17683c = m17683c(this);
        int i11 = 0;
        while (true) {
            objArr = this.f36307c;
            if (i11 >= objArr.length) {
                i11 = -1;
                break;
            }
            if (c4223b.equals(objArr[i11][0])) {
                break;
            }
            i11++;
        }
        Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr.length + (i11 == -1 ? 1 : 0), 2);
        c1219iM17683c.f5121d = objArr2;
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        if (i11 == -1) {
            ((Object[][]) c1219iM17683c.f5121d)[objArr.length] = new Object[]{c4223b, obj};
        } else {
            ((Object[][]) c1219iM17683c.f5121d)[i11] = new Object[]{c4223b, obj};
        }
        return new C8610b(c1219iM17683c);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f36305a, "deadline");
        c0468m0M22073b.m1372j(null, "authority");
        c0468m0M22073b.m1372j(null, "callCredentials");
        Executor executor = this.f36306b;
        c0468m0M22073b.m1372j(executor != null ? executor.getClass() : null, "executor");
        c0468m0M22073b.m1372j(null, "compressorName");
        c0468m0M22073b.m1372j(Arrays.deepToString(this.f36307c), "customOptions");
        c0468m0M22073b.m1374l("waitForReady", m17685b());
        c0468m0M22073b.m1372j(this.f36310f, "maxInboundMessageSize");
        c0468m0M22073b.m1372j(this.f36311g, "maxOutboundMessageSize");
        c0468m0M22073b.m1372j(null, "onReadyThreshold");
        c0468m0M22073b.m1372j(this.f36308d, "streamTracerFactories");
        return c0468m0M22073b.toString();
    }
}
