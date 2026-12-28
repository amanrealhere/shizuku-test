package org.bouncycastle.jcajce.provider.symmetric.util;

import b50.AbstractC1064d;
import c10.C1330a;
import c10.C1388t0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import l10.C6522a;
import l10.C6523b;
import p410qz.AbstractC8801w;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p410qz.C8805x0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class GcmSpecUtil {

    /* JADX INFO: renamed from: a */
    public static final Class f33688a;

    /* JADX INFO: renamed from: b */
    public static final Constructor f33689b;

    /* JADX INFO: renamed from: c */
    public static final Method f33690c;

    /* JADX INFO: renamed from: d */
    public static final Method f33691d;

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil$1 */
    class C79551 implements PrivilegedExceptionAction {
        @Override // java.security.PrivilegedExceptionAction
        public final Object run() {
            return GcmSpecUtil.f33688a.getConstructor(Integer.TYPE, byte[].class);
        }
    }

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil$3 */
    class C79573 implements PrivilegedExceptionAction {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C1388t0 f33693a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AlgorithmParameterSpec f33694b;

        public C79573(C1388t0 c1388t0, AlgorithmParameterSpec algorithmParameterSpec) {
            this.f33693a = c1388t0;
            this.f33694b = algorithmParameterSpec;
        }

        @Override // java.security.PrivilegedExceptionAction
        public final Object run() {
            Method method = GcmSpecUtil.f33690c;
            AlgorithmParameterSpec algorithmParameterSpec = this.f33694b;
            return new C1330a(this.f33693a, ((Integer) method.invoke(algorithmParameterSpec, null)).intValue(), (byte[]) GcmSpecUtil.f33691d.invoke(algorithmParameterSpec, null), null);
        }
    }

    static {
        Constructor constructor;
        Method method;
        Class clsM16901a = ClassUtil.m16901a("javax.crypto.spec.GCMParameterSpec", GcmSpecUtil.class);
        f33688a = clsM16901a;
        Method method2 = null;
        if (clsM16901a == null) {
            f33689b = null;
            f33690c = null;
            f33691d = null;
            return;
        }
        try {
            constructor = (Constructor) AccessController.doPrivileged(new C79551());
        } catch (PrivilegedActionException unused) {
            constructor = null;
        }
        f33689b = constructor;
        final String str = "getTLen";
        try {
            method = (Method) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil.2
                @Override // java.security.PrivilegedExceptionAction
                public final Object run() {
                    return GcmSpecUtil.f33688a.getDeclaredMethod(str, null);
                }
            });
        } catch (PrivilegedActionException unused2) {
            method = null;
        }
        f33690c = method;
        final String str2 = "getIV";
        try {
            method2 = (Method) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil.2
                @Override // java.security.PrivilegedExceptionAction
                public final Object run() {
                    return GcmSpecUtil.f33688a.getDeclaredMethod(str2, null);
                }
            });
        } catch (PrivilegedActionException unused3) {
        }
        f33691d = method2;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC8801w m16902a(final AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        try {
            return (AbstractC8801w) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil.5
                @Override // java.security.PrivilegedExceptionAction
                public final Object run() {
                    Method method = GcmSpecUtil.f33691d;
                    AlgorithmParameterSpec algorithmParameterSpec2 = algorithmParameterSpec;
                    byte[] bArr = (byte[]) method.invoke(algorithmParameterSpec2, null);
                    int iIntValue = ((Integer) GcmSpecUtil.f33690c.invoke(algorithmParameterSpec2, null)).intValue() / 8;
                    byte[] bArrM2647h = AbstractC1064d.m2647h(bArr);
                    C6522a.m14543r(iIntValue);
                    C8756h c8756h = new C8756h(2);
                    c8756h.m17969a(new C8805x0(bArrM2647h));
                    if (iIntValue != 12) {
                        c8756h.m17969a(C8768l.m17997K(iIntValue));
                    }
                    C8737a1 c8737a1 = new C8737a1(c8756h);
                    c8737a1.f36616c = -1;
                    return AbstractC8801w.m18046D(c8737a1);
                }
            });
        } catch (Exception unused) {
            throw new InvalidParameterSpecException("Cannot process GCMParameterSpec");
        }
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC8801w m16903b(final AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
        try {
            return (AbstractC8801w) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil.4
                @Override // java.security.PrivilegedExceptionAction
                public final Object run() {
                    Method method = GcmSpecUtil.f33691d;
                    AlgorithmParameterSpec algorithmParameterSpec2 = algorithmParameterSpec;
                    byte[] bArr = (byte[]) method.invoke(algorithmParameterSpec2, null);
                    int iIntValue = ((Integer) GcmSpecUtil.f33690c.invoke(algorithmParameterSpec2, null)).intValue() / 8;
                    byte[] bArrM2647h = AbstractC1064d.m2647h(bArr);
                    C6523b.m14545r(iIntValue);
                    C8756h c8756h = new C8756h(2);
                    c8756h.m17969a(new C8805x0(bArrM2647h));
                    if (iIntValue != 12) {
                        c8756h.m17969a(C8768l.m17997K(iIntValue));
                    }
                    C8737a1 c8737a1 = new C8737a1(c8756h);
                    c8737a1.f36616c = -1;
                    return AbstractC8801w.m18046D(c8737a1);
                }
            });
        } catch (Exception unused) {
            throw new InvalidParameterSpecException("Cannot process GCMParameterSpec");
        }
    }

    /* JADX INFO: renamed from: c */
    public static AlgorithmParameterSpec m16904c(C8737a1 c8737a1) throws InvalidParameterSpecException {
        try {
            C6523b c6523bM14544q = C6523b.m14544q(c8737a1);
            return (AlgorithmParameterSpec) f33689b.newInstance(Integer.valueOf(c6523bM14544q.f28614b * 8), AbstractC1064d.m2647h(c6523bM14544q.f28613a));
        } catch (Exception e2) {
            throw new InvalidParameterSpecException(AbstractC8471a.m17565z(e2, new StringBuilder("Construction failed: ")));
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m16905d() {
        return f33689b != null;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m16906e(Class cls) {
        return f33688a == cls;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m16907f(AlgorithmParameterSpec algorithmParameterSpec) {
        Class cls = f33688a;
        return cls != null && cls.isInstance(algorithmParameterSpec);
    }
}
