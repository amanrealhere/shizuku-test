package com.samsung.android.vexfwk.hardware;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.util.Log;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.vexfwk.bitmap.VexFwkBitmap;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/hardware/VexFwkHardwareBufferNative;", "", "<init>", "()V", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkHardwareBufferNative {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkHardwareBufferNative";

    @Metadata(m14255d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0007JK\u0010\r\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\u0019JK\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u000b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0017H\u0007¢\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0012H\u0007J\u0010\u0010$\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u000bH\u0007J&\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,H\u0007J0\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u0017H\u0007J\u0018\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'H\u0007J\u0018\u00103\u001a\u0002042\u0006\u00102\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'H\u0007J\u0018\u00105\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u000b2\u0006\u00102\u001a\u00020'H\u0007J\u0010\u00106\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u000bH\u0007J\u0010\u00107\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u000bH\u0007J\u0018\u00108\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0007J)\u00109\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u00172\u0006\u0010;\u001a\u00020\u0017H\u0083 J)\u0010<\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u00172\u0006\u0010;\u001a\u00020\u0017H\u0083 JG\u0010=\u001a\u00020\u00172\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000bH\u0083 JG\u0010>\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u000b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0017H\u0083 J\u0019\u0010?\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0012H\u0083 J\u0019\u0010@\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020'H\u0083 J\u0019\u0010B\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020'H\u0083 J\u0011\u0010D\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u000bH\u0083 J\u0019\u0010E\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u0012H\u0083 J\u0019\u0010G\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0083 J\u0019\u0010H\u001a\u00020\t2\u0006\u0010F\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u000bH\u0083 J\u0019\u0010I\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0083 R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006J"}, m14256d2 = {"Lcom/samsung/android/vexfwk/hardware/VexFwkHardwareBufferNative$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "takeDump", "", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "fileName", "copyToByteBuffer", "dstBuffers", "", "Ljava/nio/ByteBuffer;", "dstWidths", "", "dstHeights", "dstStrides", "dstSlices", "dstFormat", "", "srcBuffer", "([Ljava/nio/ByteBuffer;[I[I[I[IILandroid/hardware/HardwareBuffer;)V", "copyFromByteBuffer", "dstBuffer", "srcBuffers", "srcWidths", "srcHeights", "srcStrides", "srcSlices", "srcFormat", "(Landroid/hardware/HardwareBuffer;[Ljava/nio/ByteBuffer;[I[I[I[II)V", "copyFromArgbIntArray", "convertToFloatArray", "", "convertToBitmap", "Landroid/graphics/Bitmap;", "src", "toMutable", "", "colorSpace", "Landroid/graphics/ColorSpace;", "left", "top", "right", "bottom", "copyFromBitmap", "dst", "copyFromBitmapByFitInto", "Landroid/graphics/Rect;", "copyToBitmap", "convertToByteBuffer", "convertToArgbIntArray", "copyHardwareBufferToHardwareBuffer", "copyHardwareBufferToByteBufferNative", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, "copyByteBufferToHardwareBufferNative", "copyHardwareBufferToByteBufferV1Native", "copyByteBufferToHardwareBufferV1Native", "copyFromArgbIntArrayNative", "copyFromBitmapNative", "srcBitmap", "copyToBitmapNative", "dstBitmap", "convertToByteBufferNative", "copyToArgbIntArrayNative", "dstArray", "copyHardwareBufferToHardwareBufferNative", "copyHardwareBufferToFloatArrayNative", "takeDumpNative", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Bitmap convertToBitmap$default(Companion companion, HardwareBuffer hardwareBuffer, boolean z9, ColorSpace colorSpace, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                z9 = true;
            }
            if ((i11 & 4) != 0) {
                colorSpace = null;
            }
            return companion.convertToBitmap(hardwareBuffer, z9, colorSpace);
        }

        private final ByteBuffer convertToByteBufferNative(HardwareBuffer srcBuffer) {
            return VexFwkHardwareBufferNative.convertToByteBufferNative(srcBuffer);
        }

        private final void copyByteBufferToHardwareBufferNative(ByteBuffer srcBuffer, HardwareBuffer dstBuffer, int width, int height) {
            VexFwkHardwareBufferNative.copyByteBufferToHardwareBufferNative(srcBuffer, dstBuffer, width, height);
        }

        private final int copyByteBufferToHardwareBufferV1Native(HardwareBuffer hardwareBuffer, ByteBuffer[] byteBufferArr, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i11) {
            return VexFwkHardwareBufferNative.copyByteBufferToHardwareBufferV1Native(hardwareBuffer, byteBufferArr, iArr, iArr2, iArr3, iArr4, i11);
        }

        private final void copyFromArgbIntArrayNative(HardwareBuffer dstBuffer, int[] srcBuffer) {
            VexFwkHardwareBufferNative.copyFromArgbIntArrayNative(dstBuffer, srcBuffer);
        }

        private final void copyFromBitmapNative(HardwareBuffer dstBuffer, Bitmap srcBitmap) {
            VexFwkHardwareBufferNative.copyFromBitmapNative(dstBuffer, srcBitmap);
        }

        private final void copyHardwareBufferToByteBufferNative(HardwareBuffer srcBuffer, ByteBuffer dstBuffer, int width, int height) {
            VexFwkHardwareBufferNative.copyHardwareBufferToByteBufferNative(srcBuffer, dstBuffer, width, height);
        }

        private final int copyHardwareBufferToByteBufferV1Native(ByteBuffer[] byteBufferArr, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i11, HardwareBuffer hardwareBuffer) {
            return VexFwkHardwareBufferNative.copyHardwareBufferToByteBufferV1Native(byteBufferArr, iArr, iArr2, iArr3, iArr4, i11, hardwareBuffer);
        }

        private final void copyHardwareBufferToFloatArrayNative(float[] dstArray, HardwareBuffer srcBuffer) {
            VexFwkHardwareBufferNative.copyHardwareBufferToFloatArrayNative(dstArray, srcBuffer);
        }

        private final void copyHardwareBufferToHardwareBufferNative(HardwareBuffer dstBuffer, HardwareBuffer srcBuffer) {
            VexFwkHardwareBufferNative.copyHardwareBufferToHardwareBufferNative(dstBuffer, srcBuffer);
        }

        private final void copyToArgbIntArrayNative(HardwareBuffer srcBuffer, int[] dstArray) {
            VexFwkHardwareBufferNative.copyToArgbIntArrayNative(srcBuffer, dstArray);
        }

        private final void copyToBitmapNative(HardwareBuffer srcBuffer, Bitmap dstBitmap) {
            VexFwkHardwareBufferNative.copyToBitmapNative(srcBuffer, dstBitmap);
        }

        private final void takeDumpNative(HardwareBuffer hardwareBuffer, String fileName) {
            VexFwkHardwareBufferNative.takeDumpNative(hardwareBuffer, fileName);
        }

        public final int[] convertToArgbIntArray(HardwareBuffer srcBuffer) {
            AbstractC6405j.m14278f(srcBuffer, "srcBuffer");
            int[] iArr = new int[srcBuffer.getHeight() * srcBuffer.getWidth()];
            VexFwkHardwareBufferNative.INSTANCE.copyToArgbIntArrayNative(srcBuffer, iArr);
            return iArr;
        }

        public final Bitmap convertToBitmap(HardwareBuffer src, boolean toMutable, ColorSpace colorSpace) {
            String name;
            Bitmap bitmapCreateBitmap;
            Bitmap bitmapWrapHardwareBuffer;
            AbstractC6405j.m14278f(src, "src");
            String str = VexFwkHardwareBufferNative.TAG;
            if (colorSpace == null || (name = colorSpace.getName()) == null) {
                name = "null";
            }
            Log.d(str, "convertToBitmap!! colorSpace=" + name + ", toMutable=" + toMutable);
            try {
                bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(src, colorSpace);
                AbstractC6405j.m14275c(bitmapWrapHardwareBuffer);
            } catch (Exception e2) {
                Log.d(VexFwkHardwareBufferNative.TAG, "WrapHardwareBuffer failed: " + e2.getMessage() + " Create Bitmap instead.");
                if (colorSpace != null) {
                    bitmapCreateBitmap = Bitmap.createBitmap(src.getWidth(), src.getHeight(), Bitmap.Config.ARGB_8888, true, colorSpace);
                    Companion companion = VexFwkHardwareBufferNative.INSTANCE;
                    AbstractC6405j.m14275c(bitmapCreateBitmap);
                    companion.copyToBitmap(src, bitmapCreateBitmap);
                } else {
                    bitmapCreateBitmap = Bitmap.createBitmap(src.getWidth(), src.getHeight(), Bitmap.Config.ARGB_8888);
                    Companion companion2 = VexFwkHardwareBufferNative.INSTANCE;
                    AbstractC6405j.m14275c(bitmapCreateBitmap);
                    companion2.copyToBitmap(src, bitmapCreateBitmap);
                }
                bitmapWrapHardwareBuffer = bitmapCreateBitmap;
            }
            if (!toMutable || bitmapWrapHardwareBuffer.isMutable()) {
                return bitmapWrapHardwareBuffer;
            }
            Bitmap bitmapCopy = VexFwkBitmap.INSTANCE.copy(bitmapWrapHardwareBuffer, Bitmap.Config.ARGB_8888, true);
            if (bitmapCopy != null) {
                return bitmapCopy;
            }
            throw new IllegalStateException("Failed to copy bitmap to ARGB_8888");
        }

        public final ByteBuffer convertToByteBuffer(HardwareBuffer srcBuffer) {
            AbstractC6405j.m14278f(srcBuffer, "srcBuffer");
            return convertToByteBufferNative(srcBuffer);
        }

        public final float[] convertToFloatArray(HardwareBuffer srcBuffer) {
            AbstractC6405j.m14278f(srcBuffer, "srcBuffer");
            if (srcBuffer.getFormat() != 1) {
                throw new IllegalStateException("Only support RGBA_8888 format.");
            }
            float[] fArr = new float[srcBuffer.getHeight() * srcBuffer.getWidth()];
            VexFwkHardwareBufferNative.INSTANCE.copyHardwareBufferToFloatArrayNative(fArr, srcBuffer);
            return fArr;
        }

        public final void copyFromArgbIntArray(HardwareBuffer dstBuffer, int[] srcBuffer) {
            AbstractC6405j.m14278f(dstBuffer, "dstBuffer");
            AbstractC6405j.m14278f(srcBuffer, "srcBuffer");
            if (dstBuffer.getFormat() != 1) {
                throw new IllegalArgumentException("dstHwBuffer should be RGBA_8888 format.");
            }
            copyFromArgbIntArrayNative(dstBuffer, srcBuffer);
        }

        public final void copyFromBitmap(HardwareBuffer dst, Bitmap src) {
            AbstractC6405j.m14278f(dst, "dst");
            AbstractC6405j.m14278f(src, "src");
            copyFromBitmapNative(dst, src);
        }

        public final Rect copyFromBitmapByFitInto(HardwareBuffer dst, Bitmap src) {
            Bitmap bitmapResizeBitmap;
            AbstractC6405j.m14278f(dst, "dst");
            AbstractC6405j.m14278f(src, "src");
            if (src.getWidth() > dst.getWidth() || src.getHeight() > dst.getHeight()) {
                Log.d(VexFwkHardwareBufferNative.TAG, "Resize srcBitmap to fit into dstHardwareBuffer");
                bitmapResizeBitmap = VexFwkBitmap.INSTANCE.resizeBitmap(src, dst.getWidth(), dst.getHeight());
            } else {
                bitmapResizeBitmap = src;
            }
            copyFromBitmap(dst, bitmapResizeBitmap);
            Rect rect = new Rect(0, 0, bitmapResizeBitmap.getWidth(), bitmapResizeBitmap.getHeight());
            if (!bitmapResizeBitmap.equals(src)) {
                bitmapResizeBitmap.recycle();
            }
            return rect;
        }

        public final void copyFromByteBuffer(HardwareBuffer dstBuffer, ByteBuffer[] srcBuffers, int[] srcWidths, int[] srcHeights, int[] srcStrides, int[] srcSlices, int srcFormat) {
            AbstractC6405j.m14278f(dstBuffer, "dstBuffer");
            AbstractC6405j.m14278f(srcBuffers, "srcBuffers");
            AbstractC6405j.m14278f(srcWidths, "srcWidths");
            AbstractC6405j.m14278f(srcHeights, "srcHeights");
            AbstractC6405j.m14278f(srcStrides, "srcStrides");
            AbstractC6405j.m14278f(srcSlices, "srcSlices");
            for (ByteBuffer byteBuffer : srcBuffers) {
                if (!byteBuffer.isDirect()) {
                    throw new IllegalStateException("srcBuffer should be direct buffer");
                }
            }
            if (srcWidths.length != 3 || srcHeights.length != 3 || srcStrides.length != 3 || srcSlices.length != 3) {
                throw new IllegalStateException(AbstractC0073a.m156h(srcStrides.length, srcSlices.length, " slices ", AbstractC2834b.m8502s("widths ", " heights ", " strides ", srcWidths.length, srcHeights.length)).toString());
            }
            copyByteBufferToHardwareBufferV1Native(dstBuffer, srcBuffers, srcWidths, srcHeights, srcStrides, srcSlices, srcFormat);
        }

        public final void copyHardwareBufferToHardwareBuffer(HardwareBuffer dstBuffer, HardwareBuffer srcBuffer) {
            AbstractC6405j.m14278f(dstBuffer, "dstBuffer");
            AbstractC6405j.m14278f(srcBuffer, "srcBuffer");
            copyHardwareBufferToHardwareBufferNative(dstBuffer, srcBuffer);
        }

        public final void copyToBitmap(HardwareBuffer src, Bitmap dst) {
            AbstractC6405j.m14278f(src, "src");
            AbstractC6405j.m14278f(dst, "dst");
            copyToBitmapNative(src, dst);
        }

        public final void copyToByteBuffer(ByteBuffer[] dstBuffers, int[] dstWidths, int[] dstHeights, int[] dstStrides, int[] dstSlices, int dstFormat, HardwareBuffer srcBuffer) {
            AbstractC6405j.m14278f(dstBuffers, "dstBuffers");
            AbstractC6405j.m14278f(dstWidths, "dstWidths");
            AbstractC6405j.m14278f(dstHeights, "dstHeights");
            AbstractC6405j.m14278f(dstStrides, "dstStrides");
            AbstractC6405j.m14278f(dstSlices, "dstSlices");
            AbstractC6405j.m14278f(srcBuffer, "srcBuffer");
            for (ByteBuffer byteBuffer : dstBuffers) {
                if (!byteBuffer.isDirect()) {
                    throw new IllegalStateException("dstBuffer should be direct buffer");
                }
            }
            if (dstWidths.length != 3 || dstHeights.length != 3 || dstStrides.length != 3 || dstSlices.length != 3) {
                throw new IllegalStateException(AbstractC0073a.m156h(dstStrides.length, dstSlices.length, " slices ", AbstractC2834b.m8502s("widths ", " heights ", " strides ", dstWidths.length, dstHeights.length)).toString());
            }
            copyHardwareBufferToByteBufferV1Native(dstBuffers, dstWidths, dstHeights, dstStrides, dstSlices, dstFormat, srcBuffer);
        }

        public final void takeDump(HardwareBuffer hardwareBuffer, String fileName) {
            AbstractC6405j.m14278f(hardwareBuffer, "hardwareBuffer");
            AbstractC6405j.m14278f(fileName, "fileName");
            takeDumpNative(hardwareBuffer, fileName);
        }

        private Companion() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Bitmap convertToBitmap(HardwareBuffer src, int left, int top, int right, int bottom) {
            Object objM20541a;
            AbstractC6405j.m14278f(src, "src");
            try {
                Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(src, null);
                if (bitmapWrapHardwareBuffer == null) {
                    throw new IllegalStateException("wrapHardwareBuffer() is failed");
                }
                objM20541a = bitmapWrapHardwareBuffer;
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            Object obj = objM20541a;
            if (thM14262a != null) {
                Log.w(VexFwkHardwareBufferNative.TAG, "wrapHardwareBuffer() is failed. Create & copy Bitmap instead.");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(src.getWidth(), src.getHeight(), Bitmap.Config.ARGB_8888);
                AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(width, height, config)");
                VexFwkHardwareBufferNative.INSTANCE.copyToBitmap(src, bitmapCreateBitmap);
                obj = bitmapCreateBitmap;
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(right - left, bottom - top, Bitmap.Config.ARGB_8888);
            AbstractC6405j.m14277e(bitmapCreateBitmap2, "createBitmap(width, height, config)");
            VexFwkBitmap.INSTANCE.copyBitmap((Bitmap) obj, bitmapCreateBitmap2, left, top, right, bottom);
            return bitmapCreateBitmap2;
        }
    }

    public static final int[] convertToArgbIntArray(HardwareBuffer hardwareBuffer) {
        return INSTANCE.convertToArgbIntArray(hardwareBuffer);
    }

    public static final Bitmap convertToBitmap(HardwareBuffer hardwareBuffer, int i11, int i12, int i13, int i14) {
        return INSTANCE.convertToBitmap(hardwareBuffer, i11, i12, i13, i14);
    }

    public static final ByteBuffer convertToByteBuffer(HardwareBuffer hardwareBuffer) {
        return INSTANCE.convertToByteBuffer(hardwareBuffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native ByteBuffer convertToByteBufferNative(HardwareBuffer hardwareBuffer);

    public static final float[] convertToFloatArray(HardwareBuffer hardwareBuffer) {
        return INSTANCE.convertToFloatArray(hardwareBuffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void copyByteBufferToHardwareBufferNative(ByteBuffer byteBuffer, HardwareBuffer hardwareBuffer, int i11, int i12);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int copyByteBufferToHardwareBufferV1Native(HardwareBuffer hardwareBuffer, ByteBuffer[] byteBufferArr, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i11);

    public static final void copyFromArgbIntArray(HardwareBuffer hardwareBuffer, int[] iArr) {
        INSTANCE.copyFromArgbIntArray(hardwareBuffer, iArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void copyFromArgbIntArrayNative(HardwareBuffer hardwareBuffer, int[] iArr);

    public static final void copyFromBitmap(HardwareBuffer hardwareBuffer, Bitmap bitmap) {
        INSTANCE.copyFromBitmap(hardwareBuffer, bitmap);
    }

    public static final Rect copyFromBitmapByFitInto(HardwareBuffer hardwareBuffer, Bitmap bitmap) {
        return INSTANCE.copyFromBitmapByFitInto(hardwareBuffer, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void copyFromBitmapNative(HardwareBuffer hardwareBuffer, Bitmap bitmap);

    public static final void copyFromByteBuffer(HardwareBuffer hardwareBuffer, ByteBuffer[] byteBufferArr, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i11) {
        INSTANCE.copyFromByteBuffer(hardwareBuffer, byteBufferArr, iArr, iArr2, iArr3, iArr4, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void copyHardwareBufferToByteBufferNative(HardwareBuffer hardwareBuffer, ByteBuffer byteBuffer, int i11, int i12);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native int copyHardwareBufferToByteBufferV1Native(ByteBuffer[] byteBufferArr, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i11, HardwareBuffer hardwareBuffer);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void copyHardwareBufferToFloatArrayNative(float[] fArr, HardwareBuffer hardwareBuffer);

    public static final void copyHardwareBufferToHardwareBuffer(HardwareBuffer hardwareBuffer, HardwareBuffer hardwareBuffer2) {
        INSTANCE.copyHardwareBufferToHardwareBuffer(hardwareBuffer, hardwareBuffer2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void copyHardwareBufferToHardwareBufferNative(HardwareBuffer hardwareBuffer, HardwareBuffer hardwareBuffer2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void copyToArgbIntArrayNative(HardwareBuffer hardwareBuffer, int[] iArr);

    public static final void copyToBitmap(HardwareBuffer hardwareBuffer, Bitmap bitmap) {
        INSTANCE.copyToBitmap(hardwareBuffer, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void copyToBitmapNative(HardwareBuffer hardwareBuffer, Bitmap bitmap);

    public static final void copyToByteBuffer(ByteBuffer[] byteBufferArr, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i11, HardwareBuffer hardwareBuffer) {
        INSTANCE.copyToByteBuffer(byteBufferArr, iArr, iArr2, iArr3, iArr4, i11, hardwareBuffer);
    }

    public static final void takeDump(HardwareBuffer hardwareBuffer, String str) {
        INSTANCE.takeDump(hardwareBuffer, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void takeDumpNative(HardwareBuffer hardwareBuffer, String str);

    public static final Bitmap convertToBitmap(HardwareBuffer hardwareBuffer, boolean z9, ColorSpace colorSpace) {
        return INSTANCE.convertToBitmap(hardwareBuffer, z9, colorSpace);
    }
}
