package com.samsung.android.vexfwk.bitmap;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.hardware.HardwareBuffer;
import android.util.Log;
import android.util.Size;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;
import p104dv.AbstractC4040a;
import p127eq.C4291c;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11248pe;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/bitmap/VexFwkBitmap;", "", "<init>", "()V", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkBitmap {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkBitmap";
    private static final Lazy maxGpuBitmapSize$delegate = AbstractC11248pe.m20529b(new C4291c(6));

    @Metadata(m14255d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\tH\u0003J\"\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0007J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J8\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0018H\u0007J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010#\u001a\u00020$H\u0007J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020\u0010H\u0007J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010#\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J8\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010#\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0018H\u0007J(\u0010\u0019\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u0018H\u0007J0\u0010(\u001a\u00020\u00102\u0006\u0010%\u001a\u00020)2\u0006\u0010*\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u0013H\u0007J@\u0010\u0019\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u0018H\u0007J \u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u0018H\u0007J9\u00105\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u0018H\u0083 J9\u00107\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010#\u001a\u00020$2\u0006\u0010-\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u0018H\u0083 J9\u00108\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u0018H\u0083 JA\u00109\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u0018H\u0083 JI\u0010:\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020)2\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u0018H\u0083 R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006;"}, m14256d2 = {"Lcom/samsung/android/vexfwk/bitmap/VexFwkBitmap$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "maxGpuBitmapSize", "Landroid/util/Size;", "getMaxGpuBitmapSize", "()Landroid/util/Size;", "maxGpuBitmapSize$delegate", "Lkotlin/Lazy;", "queryMaxGpuBitmapSize", "copy", "Landroid/graphics/Bitmap;", "src", "config", "Landroid/graphics/Bitmap$Config;", "isMutable", "", "createDstBitmap", "toHardwareBufferFormat", "", "copyBitmap", "", "srcBitmap", "dstBitmap", "roi", "Landroid/graphics/Rect;", "left", "top", "right", "bottom", "dstArray", "", "srcArray", "srcRoi", "srcStride", "convertToBitmap", "", CaptureRoutineContract.Tool.PARAM_SIZE, "srcBytePerPixel", "format", "srcRoiLeft", "srcRoiTop", "srcRoiRight", "srcRoiBottom", "resizeBitmap", "bitmap", "maxWidth", "maxHeight", "copyBitmapToBitmapNative", "srcRopTop", "copyBitmapToIntArrayNative", "copyIntArrayToBitmapNative", "copyIntArrayToBitmapNative2", "copyByteArrayToBitmapNative", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Bitmap.Config.values().length];
                try {
                    iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Bitmap.Config.RGB_565.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Bitmap.Config.RGBA_F16.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Bitmap.Config.HARDWARE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void copyBitmapToBitmapNative(Bitmap srcBitmap, Bitmap dstBitmap, int srcRoiLeft, int srcRopTop, int srcRoiRight, int srcRoiBottom) {
            VexFwkBitmap.copyBitmapToBitmapNative(srcBitmap, dstBitmap, srcRoiLeft, srcRopTop, srcRoiRight, srcRoiBottom);
        }

        private final void copyBitmapToIntArrayNative(Bitmap srcBitmap, int[] dstArray, int srcRoiLeft, int srcRopTop, int srcRoiRight, int srcRoiBottom) {
            VexFwkBitmap.copyBitmapToIntArrayNative(srcBitmap, dstArray, srcRoiLeft, srcRopTop, srcRoiRight, srcRoiBottom);
        }

        private final void copyByteArrayToBitmapNative(byte[] srcArray, Bitmap dstBitmap, int srcRoiLeft, int srcRopTop, int srcRoiRight, int srcRoiBottom, int srcStride, int srcBytePerPixel) {
            VexFwkBitmap.copyByteArrayToBitmapNative(srcArray, dstBitmap, srcRoiLeft, srcRopTop, srcRoiRight, srcRoiBottom, srcStride, srcBytePerPixel);
        }

        @InterfaceC6854c
        private final void copyIntArrayToBitmapNative(int[] srcArray, Bitmap dstBitmap, int srcRoiLeft, int srcRopTop, int srcRoiRight, int srcRoiBottom) {
            VexFwkBitmap.copyIntArrayToBitmapNative(srcArray, dstBitmap, srcRoiLeft, srcRopTop, srcRoiRight, srcRoiBottom);
        }

        private final void copyIntArrayToBitmapNative2(int[] srcArray, Bitmap dstBitmap, int srcRoiLeft, int srcRopTop, int srcRoiRight, int srcRoiBottom, int srcStride) {
            VexFwkBitmap.copyIntArrayToBitmapNative2(srcArray, dstBitmap, srcRoiLeft, srcRopTop, srcRoiRight, srcRoiBottom, srcStride);
        }

        private final Bitmap createDstBitmap(Bitmap src, Bitmap.Config config) {
            Bitmap bitmapCreateBitmap;
            ColorSpace colorSpace = src.getColorSpace();
            if (colorSpace == null || (bitmapCreateBitmap = Bitmap.createBitmap(src.getWidth(), src.getHeight(), config, src.hasAlpha(), colorSpace)) == null) {
                bitmapCreateBitmap = Bitmap.createBitmap(src.getWidth(), src.getHeight(), config);
                AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
            }
            bitmapCreateBitmap.setDensity(src.getDensity());
            return bitmapCreateBitmap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Size queryMaxGpuBitmapSize() {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, config);
            AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(width, height, config)");
            Bitmap bitmapCopy = bitmapCreateBitmap.copy(Bitmap.Config.HARDWARE, false);
            Bitmap bitmapCopy2 = bitmapCopy != null ? bitmapCopy.copy(config, false) : null;
            boolean z9 = bitmapCopy2 != null;
            if (bitmapCopy2 != null) {
                bitmapCopy2.recycle();
            }
            if (bitmapCopy != null) {
                bitmapCopy.recycle();
            }
            bitmapCreateBitmap.recycle();
            if (!z9) {
                Log.w(VexFwkBitmap.TAG, "GPU warm-up readback failed. Use CPU copy for every hardware bitmap.");
                return new Size(0, 0);
            }
            RenderNode renderNode = new RenderNode("VexFwkMaxGpuBitmapSize");
            RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
            AbstractC6405j.m14277e(recordingCanvasBeginRecording, "beginRecording(...)");
            try {
                return new Size(recordingCanvasBeginRecording.getMaximumBitmapWidth(), recordingCanvasBeginRecording.getMaximumBitmapHeight());
            } finally {
                renderNode.endRecording();
            }
        }

        private final int toHardwareBufferFormat(Bitmap src) {
            if (src.getConfig() == Bitmap.Config.RGBA_1010102) {
                return 43;
            }
            Bitmap.Config config = src.getConfig();
            int i11 = config == null ? -1 : WhenMappings.$EnumSwitchMapping$0[config.ordinal()];
            if (i11 == 1) {
                return 1;
            }
            if (i11 == 2) {
                return 4;
            }
            if (i11 == 3) {
                return 22;
            }
            if (i11 != 4) {
                throw new IllegalArgumentException(src.getConfig() + " has no HardwareBuffer format");
            }
            HardwareBuffer hardwareBuffer = src.getHardwareBuffer();
            try {
                int format = hardwareBuffer.getFormat();
                AbstractC12489ke.m21999a(hardwareBuffer, null);
                return format;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12489ke.m21999a(hardwareBuffer, th2);
                    throw th3;
                }
            }
        }

        public final Bitmap convertToBitmap(byte[] srcArray, Size size, int srcStride, int srcBytePerPixel, Bitmap.Config format) {
            AbstractC6405j.m14278f(srcArray, "srcArray");
            AbstractC6405j.m14278f(size, "size");
            AbstractC6405j.m14278f(format, "format");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), format);
            Companion companion = VexFwkBitmap.INSTANCE;
            AbstractC6405j.m14275c(bitmapCreateBitmap);
            companion.copyByteArrayToBitmapNative(srcArray, bitmapCreateBitmap, 0, 0, size.getWidth(), size.getHeight(), srcStride, srcBytePerPixel);
            return bitmapCreateBitmap;
        }

        public final Bitmap copy(Bitmap src, Bitmap.Config config, boolean isMutable) {
            Bitmap bitmapCreateDstBitmap;
            AbstractC6405j.m14278f(src, "src");
            AbstractC6405j.m14278f(config, "config");
            Bitmap.Config config2 = Bitmap.Config.HARDWARE;
            boolean z9 = config == config2;
            if (z9 && isMutable) {
                throw new IllegalArgumentException("Hardware bitmaps are always immutable");
            }
            if (src.getConfig() != config2 && !z9) {
                return src.copy(config, isMutable);
            }
            if (src.getWidth() > getMaxGpuBitmapSize().getWidth() || src.getHeight() > getMaxGpuBitmapSize().getHeight()) {
                Log.d(VexFwkBitmap.TAG, src.getWidth() + "x" + src.getHeight() + " exceeds GPU limit " + getMaxGpuBitmapSize() + ". Copy by CPU.");
            } else {
                Bitmap bitmapCopy = src.copy(config, isMutable);
                if (bitmapCopy != null) {
                    return bitmapCopy;
                }
                if (!z9) {
                    return null;
                }
                Log.w(VexFwkBitmap.TAG, "Bitmap.copy(HARDWARE) failed within GPU limit " + getMaxGpuBitmapSize() + ": " + src.getWidth() + "x" + src.getHeight() + ". Copy by CPU.");
            }
            if (z9) {
                HardwareBuffer hardwareBufferCreate = HardwareBuffer.create(src.getWidth(), src.getHeight(), toHardwareBufferFormat(src), 1, 307L);
                try {
                    bitmapCreateDstBitmap = Bitmap.wrapHardwareBuffer(hardwareBufferCreate, src.getColorSpace());
                    AbstractC12489ke.m21999a(hardwareBufferCreate, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12489ke.m21999a(hardwareBufferCreate, th2);
                        throw th3;
                    }
                }
            } else {
                bitmapCreateDstBitmap = createDstBitmap(src, config);
            }
            if (bitmapCreateDstBitmap == null) {
                return null;
            }
            VexFwkBitmap.INSTANCE.copyBitmap(src, bitmapCreateDstBitmap);
            return bitmapCreateDstBitmap;
        }

        public final void copyBitmap(Bitmap srcBitmap, Bitmap dstBitmap) {
            AbstractC6405j.m14278f(srcBitmap, "srcBitmap");
            AbstractC6405j.m14278f(dstBitmap, "dstBitmap");
            copyBitmap(srcBitmap, dstBitmap, 0, 0, srcBitmap.getWidth(), srcBitmap.getHeight());
        }

        public final Size getMaxGpuBitmapSize() {
            return (Size) VexFwkBitmap.maxGpuBitmapSize$delegate.getValue();
        }

        public final Bitmap resizeBitmap(Bitmap bitmap, int maxWidth, int maxHeight) {
            AbstractC6405j.m14278f(bitmap, "bitmap");
            if ((maxHeight <= 0) || (maxWidth <= 0)) {
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    throw new IllegalArgumentException("bitmap.config is null");
                }
                Bitmap bitmapCopy = bitmap.copy(config, true);
                AbstractC6405j.m14277e(bitmapCopy, "copy(...)");
                return bitmapCopy;
            }
            double width = ((double) bitmap.getWidth()) / ((double) bitmap.getHeight());
            double d11 = maxWidth;
            double d12 = maxHeight;
            double d13 = d11 / d12;
            if (d13 > width) {
                maxWidth = AbstractC4040a.m11464a(d12 * width);
            } else if (d13 < width) {
                maxHeight = AbstractC4040a.m11464a(d11 / width);
            }
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, maxWidth, maxHeight, true);
            AbstractC6405j.m14277e(bitmapCreateScaledBitmap, "createScaledBitmap(this, width, height, filter)");
            return bitmapCreateScaledBitmap;
        }

        private Companion() {
        }

        public final void copyBitmap(Bitmap srcBitmap, Bitmap dstBitmap, Rect roi) {
            AbstractC6405j.m14278f(srcBitmap, "srcBitmap");
            AbstractC6405j.m14278f(dstBitmap, "dstBitmap");
            AbstractC6405j.m14278f(roi, "roi");
            copyBitmap(srcBitmap, dstBitmap, roi.left, roi.top, roi.right, roi.bottom);
        }

        public final void copyBitmap(Bitmap srcBitmap, Bitmap dstBitmap, int left, int top, int right, int bottom) {
            AbstractC6405j.m14278f(srcBitmap, "srcBitmap");
            AbstractC6405j.m14278f(dstBitmap, "dstBitmap");
            if ((left < 0) || (top < 0)) {
                throw new IllegalArgumentException(AbstractC6317a.m14167k("roiLeft(", ") or roiTop(", ") are less than 0", left, top));
            }
            if (!((right > srcBitmap.getWidth()) | (bottom > srcBitmap.getHeight()))) {
                int i11 = right - left;
                int i12 = bottom - top;
                if (!((i12 > dstBitmap.getHeight()) | (i11 > dstBitmap.getWidth()))) {
                    copyBitmapToBitmapNative(srcBitmap, dstBitmap, left, top, right, bottom);
                    return;
                }
                int width = dstBitmap.getWidth();
                int height = dstBitmap.getHeight();
                StringBuilder sbM8502s = AbstractC2834b.m8502s("roiWidth(", ") or roiHeight(", ") are out of dstBitmap(", i11, i12);
                sbM8502s.append(width);
                sbM8502s.append("x");
                sbM8502s.append(height);
                sbM8502s.append(")");
                throw new IllegalArgumentException(sbM8502s.toString());
            }
            int width2 = srcBitmap.getWidth();
            int height2 = srcBitmap.getHeight();
            StringBuilder sbM8502s2 = AbstractC2834b.m8502s("roiRight(", ") or roiBottom(", ") are out of srcBitmap(", right, bottom);
            sbM8502s2.append(width2);
            sbM8502s2.append("x");
            sbM8502s2.append(height2);
            sbM8502s2.append(")");
            throw new IllegalArgumentException(sbM8502s2.toString());
        }

        public final void copyBitmap(Bitmap srcBitmap, int[] dstArray) {
            AbstractC6405j.m14278f(srcBitmap, "srcBitmap");
            AbstractC6405j.m14278f(dstArray, "dstArray");
            copyBitmap(srcBitmap, dstArray, 0, 0, srcBitmap.getWidth(), srcBitmap.getHeight());
        }

        public final void copyBitmap(int[] srcArray, Bitmap dstBitmap) {
            AbstractC6405j.m14278f(srcArray, "srcArray");
            AbstractC6405j.m14278f(dstBitmap, "dstBitmap");
            if (dstBitmap.getHeight() * dstBitmap.getWidth() == srcArray.length) {
                copyBitmap(srcArray, dstBitmap, 0, 0, dstBitmap.getWidth(), dstBitmap.getHeight(), dstBitmap.getWidth());
                return;
            }
            int length = srcArray.length;
            int width = dstBitmap.getWidth();
            int height = dstBitmap.getHeight();
            int height2 = dstBitmap.getHeight() * dstBitmap.getWidth();
            StringBuilder sbM8502s = AbstractC2834b.m8502s("srcArray.size(", ") and dstBitmap.size(", "x", length, width);
            sbM8502s.append(height);
            sbM8502s.append("=");
            sbM8502s.append(height2);
            sbM8502s.append(") should be same.");
            throw new IllegalArgumentException(sbM8502s.toString());
        }

        public final void copyBitmap(Bitmap srcBitmap, int[] dstArray, Rect roi) {
            AbstractC6405j.m14278f(srcBitmap, "srcBitmap");
            AbstractC6405j.m14278f(dstArray, "dstArray");
            AbstractC6405j.m14278f(roi, "roi");
            copyBitmap(srcBitmap, dstArray, roi.left, roi.top, roi.right, roi.bottom);
        }

        public final void copyBitmap(Bitmap srcBitmap, int[] dstArray, int left, int top, int right, int bottom) {
            AbstractC6405j.m14278f(srcBitmap, "srcBitmap");
            AbstractC6405j.m14278f(dstArray, "dstArray");
            if (srcBitmap.getConfig() == Bitmap.Config.HARDWARE) {
                HardwareBuffer hardwareBuffer = srcBitmap.getHardwareBuffer();
                try {
                    if (hardwareBuffer.getFormat() == 1) {
                        AbstractC12489ke.m21999a(hardwareBuffer, null);
                    } else {
                        throw new IllegalArgumentException("srcBitmap.hardwareBuffer must have RGBA_8888");
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12489ke.m21999a(hardwareBuffer, th2);
                        throw th3;
                    }
                }
            } else if (srcBitmap.getConfig() != Bitmap.Config.ARGB_8888) {
                throw new IllegalArgumentException("srcBitmap.config must be ARGB_8888");
            }
            copyBitmapToIntArrayNative(srcBitmap, dstArray, left, top, right, bottom);
        }

        public final void copyBitmap(int[] srcArray, Bitmap dstBitmap, Rect srcRoi, int srcStride) {
            AbstractC6405j.m14278f(srcArray, "srcArray");
            AbstractC6405j.m14278f(dstBitmap, "dstBitmap");
            AbstractC6405j.m14278f(srcRoi, "srcRoi");
            copyBitmap(srcArray, dstBitmap, srcRoi.left, srcRoi.top, srcRoi.right, srcRoi.bottom, srcStride);
        }

        public final void copyBitmap(int[] srcArray, Bitmap dstBitmap, int srcRoiLeft, int srcRoiTop, int srcRoiRight, int srcRoiBottom, int srcStride) {
            AbstractC6405j.m14278f(srcArray, "srcArray");
            AbstractC6405j.m14278f(dstBitmap, "dstBitmap");
            copyIntArrayToBitmapNative2(srcArray, dstBitmap, srcRoiLeft, srcRoiTop, srcRoiRight, srcRoiBottom, srcStride);
        }
    }

    public static final Bitmap convertToBitmap(byte[] bArr, Size size, int i11, int i12, Bitmap.Config config) {
        return INSTANCE.convertToBitmap(bArr, size, i11, i12, config);
    }

    public static final Bitmap copy(Bitmap bitmap, Bitmap.Config config, boolean z9) {
        return INSTANCE.copy(bitmap, config, z9);
    }

    public static final void copyBitmap(Bitmap bitmap, Bitmap bitmap2) {
        INSTANCE.copyBitmap(bitmap, bitmap2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void copyBitmapToBitmapNative(Bitmap bitmap, Bitmap bitmap2, int i11, int i12, int i13, int i14);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void copyBitmapToIntArrayNative(Bitmap bitmap, int[] iArr, int i11, int i12, int i13, int i14);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void copyByteArrayToBitmapNative(byte[] bArr, Bitmap bitmap, int i11, int i12, int i13, int i14, int i15, int i16);

    /* JADX INFO: Access modifiers changed from: private */
    @InterfaceC6854c
    public static final native void copyIntArrayToBitmapNative(int[] iArr, Bitmap bitmap, int i11, int i12, int i13, int i14);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void copyIntArrayToBitmapNative2(int[] iArr, Bitmap bitmap, int i11, int i12, int i13, int i14, int i15);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Size maxGpuBitmapSize_delegate$lambda$1() {
        Size sizeQueryMaxGpuBitmapSize = INSTANCE.queryMaxGpuBitmapSize();
        Log.d(TAG, "maxGpuBitmapSize=" + sizeQueryMaxGpuBitmapSize);
        return sizeQueryMaxGpuBitmapSize;
    }

    public static final Bitmap resizeBitmap(Bitmap bitmap, int i11, int i12) {
        return INSTANCE.resizeBitmap(bitmap, i11, i12);
    }

    public static final void copyBitmap(Bitmap bitmap, Bitmap bitmap2, int i11, int i12, int i13, int i14) {
        INSTANCE.copyBitmap(bitmap, bitmap2, i11, i12, i13, i14);
    }

    public static final void copyBitmap(Bitmap bitmap, Bitmap bitmap2, Rect rect) {
        INSTANCE.copyBitmap(bitmap, bitmap2, rect);
    }

    public static final void copyBitmap(Bitmap bitmap, int[] iArr) {
        INSTANCE.copyBitmap(bitmap, iArr);
    }

    public static final void copyBitmap(Bitmap bitmap, int[] iArr, int i11, int i12, int i13, int i14) {
        INSTANCE.copyBitmap(bitmap, iArr, i11, i12, i13, i14);
    }

    public static final void copyBitmap(Bitmap bitmap, int[] iArr, Rect rect) {
        INSTANCE.copyBitmap(bitmap, iArr, rect);
    }

    public static final void copyBitmap(int[] iArr, Bitmap bitmap) {
        INSTANCE.copyBitmap(iArr, bitmap);
    }

    public static final void copyBitmap(int[] iArr, Bitmap bitmap, int i11, int i12, int i13, int i14, int i15) {
        INSTANCE.copyBitmap(iArr, bitmap, i11, i12, i13, i14, i15);
    }

    public static final void copyBitmap(int[] iArr, Bitmap bitmap, Rect rect, int i11) {
        INSTANCE.copyBitmap(iArr, bitmap, rect, i11);
    }
}
