package pl.droidsonroids.gif;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import androidx.fragment.app.C0436e0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import md.C7247b;
import p271kx.C6455o;
import p306m8.C7237a;
import p306m8.C7238b;
import p321nd.C7539a;
import p545x9.AbstractC11684c6;

/* JADX INFO: loaded from: classes2.dex */
final class GifInfoHandle {

    /* JADX INFO: renamed from: a */
    public volatile long f34750a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.io.Closeable, java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    static {
        String[] strArrM15589E;
        C7539a c7539a;
        InputStream inputStream;
        InputStream inputStream2;
        ?? r16;
        ?? r11;
        try {
            System.loadLibrary("pl_droidsonroids_gif");
        } catch (UnsatisfiedLinkError unused) {
            C6455o c6455o = null;
            if (AbstractC11684c6.f45189a == null) {
                try {
                    AbstractC11684c6.f45189a = (Context) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", null).invoke(null, null);
                } catch (Exception e2) {
                    throw new IllegalStateException("LibraryLoader not initialized. Call LibraryLoader.initialize() before using library classes.", e2);
                }
            }
            Context context = AbstractC11684c6.f45189a;
            boolean z9 = false;
            C7238b c7238b = new C7238b(0);
            if (context == null) {
                throw new IllegalArgumentException("Given context is null");
            }
            C7238b.m15539B("Beginning load of %s...", "pl_droidsonroids_gif");
            C7539a c7539a2 = (C7539a) c7238b.f30698c;
            HashSet hashSet = (HashSet) c7238b.f30697b;
            if (hashSet.contains("pl_droidsonroids_gif")) {
                C7238b.m15539B("%s already loaded previously!", "pl_droidsonroids_gif");
                return;
            }
            try {
                c7539a2.getClass();
                System.loadLibrary("pl_droidsonroids_gif");
                hashSet.add("pl_droidsonroids_gif");
                C7238b.m15539B("%s (%s) was loaded normally!", "pl_droidsonroids_gif", null);
            } catch (UnsatisfiedLinkError e11) {
                C7238b.m15539B("Loading the library normally failed: %s", Log.getStackTraceString(e11));
                C7238b.m15539B("%s (%s) was not loaded normally, re-linking...", "pl_droidsonroids_gif", null);
                ?? M15572y = c7238b.m15572y(context);
                if (M15572y.exists()) {
                    c7539a = c7539a2;
                } else {
                    File dir = context.getDir("lib", 0);
                    File fileM15572y = c7238b.m15572y(context);
                    c7539a2.getClass();
                    File[] fileArrListFiles = dir.listFiles(new C7237a(System.mapLibraryName("pl_droidsonroids_gif")));
                    if (fileArrListFiles != null) {
                        for (File file : fileArrListFiles) {
                            if (!file.getAbsolutePath().equals(fileM15572y.getAbsolutePath())) {
                                file.delete();
                            }
                        }
                    }
                    C7247b c7247b = (C7247b) c7238b.f30699d;
                    String[] strArr = Build.SUPPORTED_ABIS;
                    if (strArr.length <= 0) {
                        String str = Build.CPU_ABI2;
                        strArr = (str == null || str.length() == 0) ? new String[]{Build.CPU_ABI} : new String[]{Build.CPU_ABI, str};
                    }
                    String strMapLibraryName = System.mapLibraryName("pl_droidsonroids_gif");
                    c7247b.getClass();
                    try {
                        C6455o c6455oM15588D = C7247b.m15588D(context, strMapLibraryName, strArr);
                        try {
                            if (c6455oM15588D == null) {
                                try {
                                    strArrM15589E = C7247b.m15589E(context, strMapLibraryName);
                                } catch (Exception e12) {
                                    strArrM15589E = new String[]{e12.toString()};
                                }
                                throw new C0436e0(strMapLibraryName, strArr, strArrM15589E);
                            }
                            ZipFile zipFile = (ZipFile) c6455oM15588D.f28242b;
                            int i11 = 0;
                            while (true) {
                                int i12 = i11 + 1;
                                if (i11 < 5) {
                                    C7238b.m15539B("Found %s! Extracting...", strMapLibraryName);
                                    try {
                                        if (M15572y.exists() || M15572y.createNewFile()) {
                                            try {
                                                inputStream2 = zipFile.getInputStream((ZipEntry) c6455oM15588D.f28243c);
                                                try {
                                                    ?? fileOutputStream = new FileOutputStream((File) M15572y);
                                                    try {
                                                        byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_WEB];
                                                        long j11 = 0;
                                                        ?? r5 = z9;
                                                        while (true) {
                                                            int i13 = inputStream2.read(bArr);
                                                            if (i13 == -1) {
                                                                break;
                                                            }
                                                            fileOutputStream.write(bArr, r5, i13);
                                                            j11 += (long) i13;
                                                            c7539a2 = c7539a2;
                                                            r5 = 0;
                                                        }
                                                        fileOutputStream.flush();
                                                        fileOutputStream.getFD().sync();
                                                        if (j11 == M15572y.length()) {
                                                            C7247b.m15592y(inputStream2);
                                                            C7247b.m15592y(fileOutputStream);
                                                            M15572y.setReadable(true, r5);
                                                            M15572y.setExecutable(true, r5);
                                                            M15572y.setWritable(true);
                                                            try {
                                                                zipFile.close();
                                                                break;
                                                            } catch (IOException unused2) {
                                                                break;
                                                            }
                                                        }
                                                        C7247b.m15592y(inputStream2);
                                                        C7247b.m15592y(fileOutputStream);
                                                    } catch (FileNotFoundException unused3) {
                                                        c7539a2 = c7539a2;
                                                        r11 = fileOutputStream;
                                                        C7247b.m15592y(inputStream2);
                                                        C7247b.m15592y(r11);
                                                        i11 = i12;
                                                        c7539a2 = c7539a2;
                                                        z9 = false;
                                                    } catch (IOException unused4) {
                                                        c7539a2 = c7539a2;
                                                        r11 = fileOutputStream;
                                                        C7247b.m15592y(inputStream2);
                                                        C7247b.m15592y(r11);
                                                        i11 = i12;
                                                        c7539a2 = c7539a2;
                                                        z9 = false;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        inputStream = inputStream2;
                                                        r16 = fileOutputStream;
                                                        C7247b.m15592y(inputStream);
                                                        C7247b.m15592y(r16);
                                                        throw th;
                                                    }
                                                } catch (FileNotFoundException unused5) {
                                                    r11 = 0;
                                                    C7247b.m15592y(inputStream2);
                                                    C7247b.m15592y(r11);
                                                    i11 = i12;
                                                    c7539a2 = c7539a2;
                                                    z9 = false;
                                                } catch (IOException unused6) {
                                                    r11 = 0;
                                                    C7247b.m15592y(inputStream2);
                                                    C7247b.m15592y(r11);
                                                    i11 = i12;
                                                    c7539a2 = c7539a2;
                                                    z9 = false;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    inputStream = inputStream2;
                                                    r16 = 0;
                                                    C7247b.m15592y(inputStream);
                                                    C7247b.m15592y(r16);
                                                    throw th;
                                                }
                                            } catch (FileNotFoundException unused7) {
                                                inputStream2 = null;
                                            } catch (IOException unused8) {
                                                inputStream2 = null;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                inputStream = null;
                                            }
                                        }
                                    } catch (IOException unused9) {
                                    }
                                    c7539a2 = c7539a2;
                                    i11 = i12;
                                    c7539a2 = c7539a2;
                                    z9 = false;
                                } else {
                                    c7539a = c7539a2;
                                    try {
                                        zipFile.close();
                                    } catch (IOException unused10) {
                                    }
                                }
                            }
                            c7539a = c7539a2;
                        } catch (Throwable th5) {
                            th = th5;
                            c6455o = c6455oM15588D;
                            if (c6455o != null) {
                                try {
                                    ((ZipFile) c6455o.f28242b).close();
                                } catch (IOException unused11) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                String absolutePath = M15572y.getAbsolutePath();
                c7539a.getClass();
                System.load(absolutePath);
                hashSet.add("pl_droidsonroids_gif");
                C7238b.m15539B("%s (%s) was re-linked!", "pl_droidsonroids_gif", null);
            }
        }
    }

    private static native void bindSurface(long j11, Surface surface, long[] jArr);

    public static native int createTempNativeFileDescriptor() throws GifIOException;

    public static native int extractNativeFileDescriptor(FileDescriptor fileDescriptor, boolean z9) throws GifIOException;

    private static native void free(long j11);

    private static native long getAllocationByteCount(long j11);

    private static native String getComment(long j11);

    private static native int getCurrentFrameIndex(long j11);

    private static native int getCurrentLoop(long j11);

    private static native int getCurrentPosition(long j11);

    private static native int getDuration(long j11);

    private static native int getFrameDuration(long j11, int i11);

    private static native int getHeight(long j11);

    private static native int getLoopCount(long j11);

    private static native long getMetadataByteCount(long j11);

    private static native int getNativeErrorCode(long j11);

    private static native int getNumberOfFrames(long j11);

    private static native long[] getSavedState(long j11);

    private static native long getSourceLength(long j11);

    private static native int getWidth(long j11);

    private static native void glTexImage2D(long j11, int i11, int i12);

    private static native void glTexSubImage2D(long j11, int i11, int i12);

    private static native void initTexImageDescriptor(long j11);

    private static native boolean isAnimationCompleted(long j11);

    private static native boolean isOpaque(long j11);

    public static native long openByteArray(byte[] bArr) throws GifIOException;

    public static native long openDirectByteBuffer(ByteBuffer byteBuffer) throws GifIOException;

    public static native long openFile(String str) throws GifIOException;

    public static native long openNativeFileDescriptor(int i11, long j11) throws GifIOException;

    public static native long openStream(InputStream inputStream) throws GifIOException;

    private static native void postUnbindSurface(long j11);

    private static native long renderFrame(long j11, Bitmap bitmap);

    private static native boolean reset(long j11);

    private static native long restoreRemainder(long j11);

    private static native int restoreSavedState(long j11, long[] jArr, Bitmap bitmap);

    private static native void saveRemainder(long j11);

    private static native void seekToFrame(long j11, int i11, Bitmap bitmap);

    private static native void seekToFrameGL(long j11, int i11);

    private static native void seekToTime(long j11, int i11, Bitmap bitmap);

    private static native void setLoopCount(long j11, char c11);

    private static native void setOptions(long j11, char c11, boolean z9);

    private static native void setSpeedFactor(long j11, float f11);

    private static native void startDecoderThread(long j11);

    private static native void stopDecoderThread(long j11);

    /* JADX INFO: renamed from: a */
    public final synchronized int m17327a() {
        return getCurrentFrameIndex(this.f34750a);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized int m17328b() {
        return getCurrentLoop(this.f34750a);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized int m17329c() {
        return getCurrentPosition(this.f34750a);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized int m17330d() {
        return getDuration(this.f34750a);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized int m17331e(int i11) {
        int numberOfFrames = getNumberOfFrames(this.f34750a);
        if (i11 < 0 || i11 >= numberOfFrames) {
            throw new IndexOutOfBoundsException("Frame index is not in range <0;" + numberOfFrames + '>');
        }
        return getFrameDuration(this.f34750a, i11);
    }

    /* JADX INFO: renamed from: f */
    public final synchronized int m17332f() {
        return getHeight(this.f34750a);
    }

    public final void finalize() throws Throwable {
        try {
            m17338l();
        } finally {
            super.finalize();
        }
    }

    /* JADX INFO: renamed from: g */
    public final synchronized int m17333g() {
        return getLoopCount(this.f34750a);
    }

    /* JADX INFO: renamed from: h */
    public final synchronized int m17334h() {
        return getNativeErrorCode(this.f34750a);
    }

    /* JADX INFO: renamed from: i */
    public final synchronized int m17335i() {
        return getNumberOfFrames(this.f34750a);
    }

    /* JADX INFO: renamed from: j */
    public final synchronized int m17336j() {
        return getWidth(this.f34750a);
    }

    /* JADX INFO: renamed from: k */
    public final synchronized boolean m17337k() {
        return isOpaque(this.f34750a);
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m17338l() {
        free(this.f34750a);
        this.f34750a = 0L;
    }

    /* JADX INFO: renamed from: m */
    public final synchronized long m17339m(Bitmap bitmap) {
        return renderFrame(this.f34750a, bitmap);
    }

    /* JADX INFO: renamed from: n */
    public final synchronized boolean m17340n() {
        return reset(this.f34750a);
    }

    /* JADX INFO: renamed from: o */
    public final synchronized long m17341o() {
        return restoreRemainder(this.f34750a);
    }

    /* JADX INFO: renamed from: p */
    public final synchronized void m17342p() {
        saveRemainder(this.f34750a);
    }

    /* JADX INFO: renamed from: q */
    public final synchronized void m17343q(int i11, Bitmap bitmap) {
        seekToFrame(this.f34750a, i11, bitmap);
    }

    /* JADX INFO: renamed from: r */
    public final synchronized void m17344r(int i11, Bitmap bitmap) {
        seekToTime(this.f34750a, i11, bitmap);
    }
}
