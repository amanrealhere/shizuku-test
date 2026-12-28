package com.samsung.android.app.smartcapture.solution.util;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import k50.C6326a;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import org.tensorflow.lite.C7965d;
import org.tensorflow.lite.EnumC7966e;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.TensorFlowLite;
import org.tensorflow.lite.gpu.CompatibilityList;
import org.tensorflow.lite.gpu.GpuDelegate;
import p321nd.C7539a;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/util/TFLiteModelLoader;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TFLiteModelLoader {

    /* JADX INFO: renamed from: a */
    public static final TFLiteModelLoader f17651a = new TFLiteModelLoader();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f17652b;

    static {
        Logger.f13199a.getClass();
        f17652b = Logger.Companion.m6513b("TFLiteModelLoader");
    }

    private TFLiteModelLoader() {
    }

    /* JADX INFO: renamed from: a */
    public static Interpreter m8306a(Context context, String modelPath, boolean z9, boolean z11) throws IOException {
        MappedByteBuffer map;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(modelPath, "modelPath");
        if (z11) {
            File file = new File(modelPath);
            FileInputStream fileInputStream = new FileInputStream(modelPath);
            try {
                map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length());
                AbstractC6405j.m14277e(map, "map(...)");
                fileInputStream.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(fileInputStream, th2);
                    throw th3;
                }
            }
        } else {
            AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(modelPath);
            try {
                FileInputStream fileInputStream2 = new FileInputStream(assetFileDescriptorOpenFd.getFileDescriptor());
                try {
                    MappedByteBuffer map2 = fileInputStream2.getChannel().map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength());
                    fileInputStream2.close();
                    assetFileDescriptorOpenFd.close();
                    AbstractC6405j.m14277e(map2, "loadMappedFile(...)");
                    map = map2;
                } catch (Throwable th4) {
                    try {
                        fileInputStream2.close();
                        throw th4;
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                        throw th4;
                    }
                }
            } catch (Throwable th6) {
                if (assetFileDescriptorOpenFd == null) {
                    throw th6;
                }
                try {
                    assetFileDescriptorOpenFd.close();
                    throw th6;
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                    throw th6;
                }
            }
        }
        CompatibilityList compatibilityList = new CompatibilityList();
        LoggerBase loggerBase = f17652b;
        if (z9 && compatibilityList.m17035a()) {
            try {
                C7965d c7965dM8307b = m8307b();
                C7539a c7539a = new C7539a(9);
                C6326a c6326a = new C6326a();
                TensorFlowLite.m17019a();
                c6326a.f27947a = c7539a;
                ((ArrayList) c7965dM8307b.f33829e).add(c6326a);
                return new Interpreter(map, c7965dM8307b);
            } catch (Exception e2) {
                loggerBase.mo6510b(AbstractC2834b.m8492i("NnApiDelegate is not supported on this device or not available: ", e2.getMessage()), new Object[0]);
                try {
                    C7965d c7965dM8307b2 = m8307b();
                    ((ArrayList) c7965dM8307b2.f33829e).add(new GpuDelegate());
                    return new Interpreter(map, c7965dM8307b2);
                } catch (Exception e11) {
                    loggerBase.mo6510b(AbstractC2834b.m8492i("GpuDelegate is not supported on this device or not available: ", e11.getMessage()), new Object[0]);
                }
            }
        }
        C7965d c7965dM8307b3 = m8307b();
        loggerBase.mo6511c("Interpreter created with options: " + c7965dM8307b3, new Object[0]);
        return new Interpreter(map, c7965dM8307b3);
    }

    /* JADX INFO: renamed from: b */
    public static C7965d m8307b() {
        C7965d c7965d = new C7965d();
        c7965d.f33826b = EnumC7966e.FROM_SYSTEM_ONLY;
        Boolean bool = Boolean.TRUE;
        c7965d.f33827c = bool;
        c7965d.f33825a = 4;
        c7965d.f33828d = bool;
        return c7965d;
    }
}
