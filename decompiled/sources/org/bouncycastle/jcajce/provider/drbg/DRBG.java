package org.bouncycastle.jcajce.provider.drbg;

import b50.AbstractC1064d;
import b50.AbstractC1068h;
import b50.AbstractC1071k;
import com.samsung.android.ocr.AbstractC2834b;
import e10.C4169c;
import e10.InterfaceC4167a;
import e10.InterfaceC4168b;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.SecureRandomSpi;
import java.security.Security;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import l00.C6485f0;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.ClassUtil;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p004a3.C0076d;
import p004a3.C0080h;
import q00.AbstractC8471a;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class DRBG {

    /* JADX INFO: renamed from: a */
    public static final String[][] f33411a = {new String[]{"sun.security.provider.Sun", "sun.security.provider.SecureRandom"}, new String[]{"org.apache.harmony.security.provider.crypto.CryptoProvider", "org.apache.harmony.security.provider.crypto.SHA1PRNG_SecureRandomImpl"}, new String[]{"com.android.org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLRandom"}, new String[]{"org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLRandom"}};

    /* JADX INFO: renamed from: b */
    public static final EntropyDaemon f33412b = new EntropyDaemon();

    /* JADX INFO: renamed from: c */
    public static Thread f33413c = null;

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.drbg.DRBG$1 */
    class C79141 implements InterfaceC4168b {
        @Override // e10.InterfaceC4168b
        public final InterfaceC4167a get(int i11) {
            return new HybridEntropySource(DRBG.f33412b, i11);
        }
    }

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.drbg.DRBG$2 */
    class C79152 implements InterfaceC4168b {
        @Override // e10.InterfaceC4168b
        public final InterfaceC4167a get(int i11) {
            return new OneShotHybridEntropySource(i11);
        }
    }

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.drbg.DRBG$3 */
    class C79163 implements PrivilegedAction<Boolean> {
        @Override // java.security.PrivilegedAction
        public final Boolean run() {
            try {
                return Boolean.valueOf(SecureRandom.class.getMethod("getInstanceStrong", null) != null);
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        }
    }

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.drbg.DRBG$4 */
    class C79174 implements PrivilegedAction<SecureRandom> {
        @Override // java.security.PrivilegedAction
        public final SecureRandom run() {
            try {
                return (SecureRandom) SecureRandom.class.getMethod("getInstanceStrong", null).invoke(null, null);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.drbg.DRBG$5 */
    class C79185 implements PrivilegedAction<String> {
        @Override // java.security.PrivilegedAction
        public final String run() {
            return Security.getProperty("securerandom.source");
        }
    }

    public static class CoreSecureRandom extends SecureRandom {
        public CoreSecureRandom(Object[] objArr) {
            super((SecureRandomSpi) objArr[1], (Provider) objArr[0]);
        }
    }

    public static class Default extends SecureRandomSpi {

        /* JADX INFO: renamed from: a */
        public static final C4169c f33415a = DRBG.m16818a(true);

        @Override // java.security.SecureRandomSpi
        public final byte[] engineGenerateSeed(int i11) {
            return f33415a.generateSeed(i11);
        }

        @Override // java.security.SecureRandomSpi
        public final void engineNextBytes(byte[] bArr) {
            f33415a.nextBytes(bArr);
        }

        @Override // java.security.SecureRandomSpi
        public final void engineSetSeed(byte[] bArr) {
            f33415a.setSeed(bArr);
        }
    }

    public static class HybridEntropySource implements InterfaceC4167a {

        /* JADX INFO: renamed from: a */
        public final AtomicBoolean f33416a;

        /* JADX INFO: renamed from: b */
        public final AtomicInteger f33417b;

        /* JADX INFO: renamed from: c */
        public final C4169c f33418c;

        /* JADX INFO: renamed from: d */
        public final SignallingEntropySource f33419d;

        /* JADX INFO: renamed from: e */
        public final int f33420e;

        /* JADX INFO: renamed from: f */
        public final byte[] f33421f;

        /* JADX INFO: renamed from: org.bouncycastle.jcajce.provider.drbg.DRBG$HybridEntropySource$1 */
        class C79201 implements InterfaceC4168b {
            @Override // e10.InterfaceC4168b
            public final InterfaceC4167a get(int i11) {
                throw null;
            }
        }

        public static class SignallingEntropySource implements IncrementalEntropySource {

            /* JADX INFO: renamed from: a */
            public final EntropyDaemon f33422a;

            /* JADX INFO: renamed from: b */
            public final AtomicBoolean f33423b;

            /* JADX INFO: renamed from: c */
            public final IncrementalEntropySource f33424c;

            /* JADX INFO: renamed from: d */
            public final int f33425d;

            /* JADX INFO: renamed from: e */
            public final AtomicReference f33426e = new AtomicReference();

            /* JADX INFO: renamed from: f */
            public final AtomicBoolean f33427f = new AtomicBoolean(false);

            public SignallingEntropySource(EntropyDaemon entropyDaemon, AtomicBoolean atomicBoolean, InterfaceC4168b interfaceC4168b, int i11) {
                this.f33422a = entropyDaemon;
                this.f33423b = atomicBoolean;
                this.f33424c = (IncrementalEntropySource) interfaceC4168b.get(i11);
                this.f33425d = (i11 + 7) / 8;
            }

            @Override // org.bouncycastle.jcajce.provider.drbg.IncrementalEntropySource
            /* JADX INFO: renamed from: a */
            public final byte[] mo16823a(long j11) {
                byte[] bArr = (byte[]) this.f33426e.getAndSet(null);
                if (bArr == null || bArr.length != this.f33425d) {
                    return this.f33424c.mo16823a(j11);
                }
                this.f33427f.set(false);
                return bArr;
            }

            @Override // e10.InterfaceC4167a
            /* JADX INFO: renamed from: b */
            public final byte[] mo11568b() {
                try {
                    return mo16823a(0L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException("initial entropy fetch interrupted");
                }
            }

            @Override // e10.InterfaceC4167a
            /* JADX INFO: renamed from: c */
            public final int mo11569c() {
                return this.f33425d * 8;
            }
        }

        public HybridEntropySource(EntropyDaemon entropyDaemon, int i11) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            this.f33416a = atomicBoolean;
            this.f33417b = new AtomicInteger(0);
            byte[] bArr = new byte[8];
            AbstractC1064d.m2629Q(System.currentTimeMillis(), 0, bArr);
            this.f33421f = bArr;
            InterfaceC4168b interfaceC4168bM16819b = DRBG.m16819b();
            this.f33420e = (i11 + 7) / 8;
            SignallingEntropySource signallingEntropySource = new SignallingEntropySource(entropyDaemon, atomicBoolean, interfaceC4168bM16819b, ((AbstractC1068h.m2667a(282, "org.bouncycastle.drbg.effective_256bits_entropy") + 7) / 8) * 8);
            this.f33419d = signallingEntropySource;
            this.f33418c = new C4169c(signallingEntropySource, new C0076d(new C11592b(new C6485f0()), signallingEntropySource.mo11568b(), AbstractC1064d.m2647h(AbstractC1071k.m2676d("Bouncy Castle Hybrid Entropy Source")), 11), false);
        }

        @Override // e10.InterfaceC4167a
        /* JADX INFO: renamed from: b */
        public final byte[] mo11568b() {
            byte[] bArr = new byte[this.f33420e];
            if (this.f33417b.getAndIncrement() > 128) {
                if (this.f33416a.getAndSet(false)) {
                    this.f33417b.set(0);
                    this.f33418c.m11570a(this.f33421f);
                } else {
                    SignallingEntropySource signallingEntropySource = this.f33419d;
                    if (!signallingEntropySource.f33427f.getAndSet(true)) {
                        EntropyDaemon entropyDaemon = signallingEntropySource.f33422a;
                        EntropyGatherer entropyGatherer = new EntropyGatherer(signallingEntropySource.f33424c, signallingEntropySource.f33423b, signallingEntropySource.f33426e);
                        synchronized (entropyDaemon.f33451a) {
                            entropyDaemon.f33451a.add(entropyGatherer);
                        }
                    }
                }
            }
            this.f33418c.nextBytes(bArr);
            return bArr;
        }

        @Override // e10.InterfaceC4167a
        /* JADX INFO: renamed from: c */
        public final int mo11569c() {
            return this.f33420e * 8;
        }
    }

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            String[][] strArr = DRBG.f33411a;
            configurableProvider.mo16803e("SecureRandom.DEFAULT", "org.bouncycastle.jcajce.provider.drbg.DRBG$Default");
            configurableProvider.mo16803e("SecureRandom.NONCEANDIV", "org.bouncycastle.jcajce.provider.drbg.DRBG$NonceAndIV");
        }
    }

    public static class NonceAndIV extends SecureRandomSpi {

        /* JADX INFO: renamed from: a */
        public static final C4169c f33428a = DRBG.m16818a(false);

        @Override // java.security.SecureRandomSpi
        public final byte[] engineGenerateSeed(int i11) {
            return f33428a.generateSeed(i11);
        }

        @Override // java.security.SecureRandomSpi
        public final void engineNextBytes(byte[] bArr) {
            f33428a.nextBytes(bArr);
        }

        @Override // java.security.SecureRandomSpi
        public final void engineSetSeed(byte[] bArr) {
            f33428a.setSeed(bArr);
        }
    }

    public static class OneShotHybridEntropySource implements InterfaceC4167a {

        /* JADX INFO: renamed from: a */
        public final AtomicBoolean f33429a;

        /* JADX INFO: renamed from: b */
        public final AtomicInteger f33430b;

        /* JADX INFO: renamed from: c */
        public final C4169c f33431c;

        /* JADX INFO: renamed from: d */
        public final OneShotSignallingEntropySource f33432d;

        /* JADX INFO: renamed from: e */
        public final int f33433e;

        /* JADX INFO: renamed from: f */
        public final byte[] f33434f;

        public static class OneShotSignallingEntropySource implements IncrementalEntropySource {

            /* JADX INFO: renamed from: a */
            public final AtomicBoolean f33436a;

            /* JADX INFO: renamed from: b */
            public final IncrementalEntropySource f33437b;

            /* JADX INFO: renamed from: c */
            public final int f33438c;

            /* JADX INFO: renamed from: d */
            public final AtomicReference f33439d = new AtomicReference();

            /* JADX INFO: renamed from: e */
            public final AtomicBoolean f33440e = new AtomicBoolean(false);

            public OneShotSignallingEntropySource(AtomicBoolean atomicBoolean, InterfaceC4168b interfaceC4168b, int i11) {
                this.f33436a = atomicBoolean;
                this.f33437b = (IncrementalEntropySource) interfaceC4168b.get(i11);
                this.f33438c = (i11 + 7) / 8;
            }

            @Override // org.bouncycastle.jcajce.provider.drbg.IncrementalEntropySource
            /* JADX INFO: renamed from: a */
            public final byte[] mo16823a(long j11) {
                byte[] bArr = (byte[]) this.f33439d.getAndSet(null);
                if (bArr == null || bArr.length != this.f33438c) {
                    return this.f33437b.mo16823a(j11);
                }
                this.f33440e.set(false);
                return bArr;
            }

            @Override // e10.InterfaceC4167a
            /* JADX INFO: renamed from: b */
            public final byte[] mo11568b() {
                try {
                    return mo16823a(0L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException("initial entropy fetch interrupted");
                }
            }

            @Override // e10.InterfaceC4167a
            /* JADX INFO: renamed from: c */
            public final int mo11569c() {
                return this.f33438c * 8;
            }
        }

        public OneShotHybridEntropySource(int i11) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            this.f33429a = atomicBoolean;
            this.f33430b = new AtomicInteger(0);
            byte[] bArr = new byte[8];
            AbstractC1064d.m2629Q(System.currentTimeMillis(), 0, bArr);
            this.f33434f = bArr;
            InterfaceC4168b interfaceC4168bM16819b = DRBG.m16819b();
            this.f33433e = (i11 + 7) / 8;
            OneShotSignallingEntropySource oneShotSignallingEntropySource = new OneShotSignallingEntropySource(atomicBoolean, interfaceC4168bM16819b, ((AbstractC1068h.m2667a(282, "org.bouncycastle.drbg.effective_256bits_entropy") + 7) / 8) * 8);
            this.f33432d = oneShotSignallingEntropySource;
            C0080h c0080h = new C0080h(new InterfaceC4168b() { // from class: org.bouncycastle.jcajce.provider.drbg.DRBG.OneShotHybridEntropySource.1
                @Override // e10.InterfaceC4168b
                public final InterfaceC4167a get(int i12) {
                    return OneShotHybridEntropySource.this.f33432d;
                }
            });
            c0080h.f203c = AbstractC1064d.m2647h(AbstractC1071k.m2676d("Bouncy Castle Hybrid Entropy Source"));
            this.f33431c = new C4169c(((InterfaceC4168b) c0080h.f202b).get(256), new C0076d(new C11592b(new C6485f0()), oneShotSignallingEntropySource.mo11568b(), (byte[]) c0080h.f203c, 11), false);
        }

        @Override // e10.InterfaceC4167a
        /* JADX INFO: renamed from: b */
        public final byte[] mo11568b() {
            byte[] bArr = new byte[this.f33433e];
            AtomicInteger atomicInteger = this.f33430b;
            int andIncrement = atomicInteger.getAndIncrement();
            C4169c c4169c = this.f33431c;
            if (andIncrement > 1024) {
                if (this.f33429a.getAndSet(false)) {
                    atomicInteger.set(0);
                    c4169c.m11570a(this.f33434f);
                } else {
                    OneShotSignallingEntropySource oneShotSignallingEntropySource = this.f33432d;
                    if (!oneShotSignallingEntropySource.f33440e.getAndSet(true)) {
                        Thread thread = new Thread(new EntropyGatherer(oneShotSignallingEntropySource.f33437b, oneShotSignallingEntropySource.f33436a, oneShotSignallingEntropySource.f33439d));
                        thread.setDaemon(true);
                        thread.start();
                    }
                }
            }
            c4169c.nextBytes(bArr);
            return bArr;
        }

        @Override // e10.InterfaceC4167a
        /* JADX INFO: renamed from: c */
        public final int mo11569c() {
            return this.f33433e * 8;
        }
    }

    public static class URLSeededEntropySourceProvider implements InterfaceC4168b {

        /* JADX INFO: renamed from: a */
        public final InputStream f33441a;

        public URLSeededEntropySourceProvider(final URL url) {
            this.f33441a = (InputStream) AccessController.doPrivileged(new PrivilegedAction<InputStream>() { // from class: org.bouncycastle.jcajce.provider.drbg.DRBG.URLSeededEntropySourceProvider.1
                @Override // java.security.PrivilegedAction
                public final InputStream run() {
                    try {
                        return url.openStream();
                    } catch (IOException e2) {
                        throw AbstractC1064d.m2614B(e2, "unable to open random source");
                    }
                }
            });
        }

        @Override // e10.InterfaceC4168b
        public final InterfaceC4167a get(int i11) {
            return new IncrementalEntropySource(this, i11) { // from class: org.bouncycastle.jcajce.provider.drbg.DRBG.URLSeededEntropySourceProvider.3

                /* JADX INFO: renamed from: a */
                public final int f33447a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f33448b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ URLSeededEntropySourceProvider f33449c;

                {
                    this.f33448b = i11;
                    this.f33449c = this;
                    this.f33447a = (i11 + 7) / 8;
                }

                @Override // org.bouncycastle.jcajce.provider.drbg.IncrementalEntropySource
                /* JADX INFO: renamed from: a */
                public final byte[] mo16823a(long j11) throws InterruptedException {
                    int i12 = this.f33447a;
                    final byte[] bArr = new byte[i12];
                    final int i13 = 0;
                    while (i13 != i12) {
                        final int i14 = i12 - i13;
                        final URLSeededEntropySourceProvider uRLSeededEntropySourceProvider = this.f33449c;
                        int iIntValue = ((Integer) AccessController.doPrivileged(new PrivilegedAction<Integer>() { // from class: org.bouncycastle.jcajce.provider.drbg.DRBG.URLSeededEntropySourceProvider.2
                            @Override // java.security.PrivilegedAction
                            public final Integer run() {
                                try {
                                    return Integer.valueOf(uRLSeededEntropySourceProvider.f33441a.read(bArr, i13, i14));
                                } catch (IOException unused) {
                                    throw new InternalError("unable to read random source");
                                }
                            }
                        })).intValue();
                        if (iIntValue <= -1) {
                            break;
                        }
                        i13 += iIntValue;
                        String[][] strArr = DRBG.f33411a;
                        if (j11 != 0) {
                            Thread.sleep(j11);
                        }
                    }
                    if (i13 == i12) {
                        return bArr;
                    }
                    throw new InternalError("unable to fully read random source");
                }

                @Override // e10.InterfaceC4167a
                /* JADX INFO: renamed from: b */
                public final byte[] mo11568b() {
                    try {
                        return mo16823a(0L);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new IllegalStateException("initial entropy fetch interrupted");
                    }
                }

                @Override // e10.InterfaceC4167a
                /* JADX INFO: renamed from: c */
                public final int mo11569c() {
                    return this.f33448b;
                }
            };
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4169c m16818a(boolean z9) {
        int i11;
        InterfaceC4168b c79152;
        if (AbstractC1068h.m2668b("org.bouncycastle.drbg.entropysource") != null) {
            final String strM2668b = AbstractC1068h.m2668b("org.bouncycastle.drbg.entropysource");
            c79152 = (InterfaceC4168b) AccessController.doPrivileged(new PrivilegedAction<InterfaceC4168b>() { // from class: org.bouncycastle.jcajce.provider.drbg.DRBG.6
                @Override // java.security.PrivilegedAction
                public final InterfaceC4168b run() {
                    String str = strM2668b;
                    try {
                        return (InterfaceC4168b) ClassUtil.m16901a(str, DRBG.class).newInstance();
                    } catch (Exception e2) {
                        throw new IllegalStateException(AbstractC8471a.m17565z(e2, AbstractC2834b.m8501r("entropy source ", str, " not created: ")), e2);
                    }
                }
            });
            i11 = 128;
        } else {
            i11 = 256;
            if (AbstractC1068h.m2669c("org.bouncycastle.drbg.entropy_thread")) {
                EntropyDaemon entropyDaemon = f33412b;
                synchronized (entropyDaemon) {
                    try {
                        if (f33413c == null) {
                            Thread thread = new Thread(entropyDaemon, "BC Entropy Daemon");
                            f33413c = thread;
                            thread.setDaemon(true);
                            f33413c.start();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                c79152 = new C79141();
            } else {
                c79152 = new C79152();
            }
        }
        return m16820c(z9, i11, c79152);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC4168b m16819b() {
        SecureRandom secureRandom;
        if (((Boolean) AccessController.doPrivileged(new C79163())).booleanValue() && (secureRandom = (SecureRandom) AccessController.doPrivileged(new C79174())) != null) {
            return new IncrementalEntropySourceProvider(secureRandom);
        }
        return m16821d();
    }

    /* JADX INFO: renamed from: c */
    public static C4169c m16820c(boolean z9, int i11, InterfaceC4168b interfaceC4168b) {
        byte[] bArrM2654o;
        InterfaceC4167a interfaceC4167a = interfaceC4168b.get(i11);
        byte[] bArrMo11568b = interfaceC4167a.mo11568b();
        if (z9) {
            byte[] bArrM2676d = AbstractC1071k.m2676d("Default");
            byte[] bArr = new byte[8];
            AbstractC1064d.m2629Q(Thread.currentThread().getId(), 0, bArr);
            byte[] bArr2 = new byte[8];
            AbstractC1064d.m2629Q(System.currentTimeMillis(), 0, bArr2);
            bArrM2654o = AbstractC1064d.m2654o(bArrM2676d, bArrMo11568b, bArr, bArr2);
        } else {
            byte[] bArrM2676d2 = AbstractC1071k.m2676d("Nonce");
            byte[] bArr3 = new byte[8];
            AbstractC1064d.m2631S(Thread.currentThread().getId(), 0, bArr3);
            byte[] bArr4 = new byte[8];
            AbstractC1064d.m2631S(System.currentTimeMillis(), 0, bArr4);
            bArrM2654o = AbstractC1064d.m2654o(bArrM2676d2, bArrMo11568b, bArr3, bArr4);
        }
        byte[] bArrM2647h = AbstractC1064d.m2647h(bArrM2654o);
        return new C4169c(interfaceC4168b.get(256), new C0076d(new C6485f0(), interfaceC4167a.mo11568b(), bArrM2647h, 12), z9);
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC4168b m16821d() {
        String str = (String) AccessController.doPrivileged(new C79185());
        if (str == null) {
            return new IncrementalEntropySourceProvider(new CoreSecureRandom(m16822e()));
        }
        try {
            return new URLSeededEntropySourceProvider(new URL(str));
        } catch (Exception unused) {
            return new IncrementalEntropySourceProvider(new CoreSecureRandom(m16822e()));
        }
    }

    /* JADX INFO: renamed from: e */
    public static final Object[] m16822e() {
        char c11 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            String[] strArr = f33411a[i11];
            try {
                return new Object[]{Class.forName(strArr[c11]).newInstance(), Class.forName(strArr[1]).newInstance()};
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
