package p316n5;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import java.io.File;
import java.io.IOException;
import p457t9.C9781v;
import p602z2.C12977m;

/* JADX INFO: renamed from: n5.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7487h {

    /* JADX INFO: renamed from: a */
    public static final C12977m f31326a = new C12977m();

    /* JADX INFO: renamed from: b */
    public static final Object f31327b = new Object();

    /* JADX INFO: renamed from: c */
    public static C9781v f31328c = null;

    /* JADX WARN: Code duplicated, block: B:100:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x002e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:44:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00da  */
    /* JADX WARN: Code duplicated, block: B:66:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00de  */
    /* JADX WARN: Code duplicated, block: B:93:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static void m16033a(Context context, boolean z9) {
        int i11;
        boolean z11;
        File file;
        boolean z12;
        File file2;
        long length;
        boolean z13;
        File file3;
        C7486g c7486gM16031a;
        C7486g c7486g;
        int i12;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        if (z9 || f31328c == null) {
            synchronized (f31327b) {
                if (z9) {
                    i11 = 0;
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    assetFileDescriptorOpenFd.close();
                    file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length2 = file.length();
                    if (file.exists()) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    length = file2.length();
                    if (file2.exists()) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    long j11 = context.getApplicationContext().getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L)).lastUpdateTime;
                    file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        c7486gM16031a = C7486g.m16031a(file3);
                    } else {
                        c7486gM16031a = null;
                    }
                    if (c7486gM16031a == null) {
                        if (!z11) {
                            i11 = 327680;
                        } else if (z12) {
                            i11 = 1;
                        } else if (z13) {
                            i11 = 2;
                        }
                    } else if (!z11) {
                        i11 = 327680;
                    } else if (z12) {
                        i11 = 1;
                    } else if (z13) {
                        i11 = 2;
                    }
                    if (z9) {
                        i11 = 2;
                    }
                    if (c7486gM16031a != null) {
                        i11 = 3;
                    }
                    c7486g = new C7486g(j11, length, 1, i11);
                    if (c7486gM16031a != null) {
                        c7486g.m16032b(file3);
                    } else {
                        c7486g.m16032b(file3);
                    }
                    C9781v c9781v = new C9781v();
                    f31328c = c9781v;
                    f31326a.m22516i(c9781v);
                    return;
                }
                if (f31328c != null) {
                    return;
                }
                i11 = 0;
                try {
                    assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                    try {
                        if (assetFileDescriptorOpenFd.getLength() > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        assetFileDescriptorOpenFd.close();
                    } catch (Throwable th2) {
                        if (assetFileDescriptorOpenFd == null) {
                            throw th2;
                        }
                        try {
                            assetFileDescriptorOpenFd.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                } catch (IOException unused) {
                    z11 = false;
                }
                file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length3 = file.length();
                if (file.exists() || length3 <= 0) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                length = file2.length();
                if (file2.exists() || length <= 0) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                try {
                    long j12 = context.getApplicationContext().getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L)).lastUpdateTime;
                    file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        try {
                            c7486gM16031a = C7486g.m16031a(file3);
                        } catch (IOException unused2) {
                            C9781v c9781v2 = new C9781v();
                            f31328c = c9781v2;
                            f31326a.m22516i(c9781v2);
                            return;
                        }
                    } else {
                        c7486gM16031a = null;
                    }
                    if (c7486gM16031a == null && c7486gM16031a.f31324c == j12 && (i12 = c7486gM16031a.f31323b) != 2) {
                        i11 = i12;
                    } else if (!z11) {
                        i11 = 327680;
                    } else if (z12) {
                        i11 = 1;
                    } else if (z13) {
                        i11 = 2;
                    }
                    if (z9 && z13 && i11 != 1) {
                        i11 = 2;
                    }
                    if (c7486gM16031a != null && c7486gM16031a.f31323b == 2 && i11 == 1 && length3 < c7486gM16031a.f31325d) {
                        i11 = 3;
                    }
                    c7486g = new C7486g(j12, length, 1, i11);
                    if (c7486gM16031a != null || !c7486gM16031a.equals(c7486g)) {
                        try {
                            c7486g.m16032b(file3);
                        } catch (IOException unused3) {
                        }
                    }
                    C9781v c9781v3 = new C9781v();
                    f31328c = c9781v3;
                    f31326a.m22516i(c9781v3);
                    return;
                } catch (PackageManager.NameNotFoundException unused4) {
                    C9781v c9781v4 = new C9781v();
                    f31328c = c9781v4;
                    f31326a.m22516i(c9781v4);
                    return;
                }
                throw th;
            }
        }
    }
}
