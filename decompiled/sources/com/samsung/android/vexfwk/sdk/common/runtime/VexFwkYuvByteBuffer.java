package com.samsung.android.vexfwk.sdk.common.runtime;

import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.vexfwk.image.VexFwkImageFormat;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B9\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fBA\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkYuvByteBuffer;", "", "data", "Ljava/nio/ByteBuffer;", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, "strideWidth", "strideHeight", "format", "Lcom/samsung/android/vexfwk/image/VexFwkImageFormat;", "<init>", "(Ljava/nio/ByteBuffer;IIIILcom/samsung/android/vexfwk/image/VexFwkImageFormat;)V", "yBuffer", "cbBuffer", "crBuffer", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;IIILcom/samsung/android/vexfwk/image/VexFwkImageFormat;)V", "layout", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkYuvByteBuffer$PlaneLayout;", "getLayout", "()Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkYuvByteBuffer$PlaneLayout;", "PlaneLayout", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkYuvByteBuffer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final PlaneLayout layout;

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J8\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002J\u001c\u0010\u0013\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0002¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkYuvByteBuffer$Companion;", "", "<init>", "()V", "buildPackedPlaneLayout", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkYuvByteBuffer$PlaneLayout;", "data", "Ljava/nio/ByteBuffer;", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, "strideWidth", "strideHeight", "format", "Lcom/samsung/android/vexfwk/image/VexFwkImageFormat;", "buildPlaneSeparatedLayout", "yBuffer", "cbBuffer", "crBuffer", "directSlice", "offset", CaptureRoutineContract.Tool.PARAM_SIZE, "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[VexFwkImageFormat.values().length];
                try {
                    iArr[VexFwkImageFormat.NV21.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[VexFwkImageFormat.NV12.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final PlaneLayout buildPackedPlaneLayout(ByteBuffer data, int width, int height, int strideWidth, int strideHeight, VexFwkImageFormat format) {
            Pair pair;
            int i11 = strideHeight * strideWidth;
            int i12 = i11 / 2;
            ByteBuffer byteBufferDirectSlice = directSlice(data, 0, i11);
            int i13 = WhenMappings.$EnumSwitchMapping$0[format.ordinal()];
            if (i13 == 1) {
                pair = new Pair(directSlice(data, i11 + 1, i12 - 1), directSlice(data, i11, i12));
            } else {
                if (i13 != 2) {
                    throw new IllegalArgumentException("YUV420 ByteBuffer format must be NV21 or NV12");
                }
                pair = new Pair(directSlice(data, i11, i12), directSlice(data, i11 + 1, i12 - 1));
            }
            int i14 = width / 2;
            int[] iArr = {width, i14, i14};
            int i15 = height / 2;
            return new PlaneLayout(new ByteBuffer[]{byteBufferDirectSlice, (ByteBuffer) pair.f28131a, (ByteBuffer) pair.f28132b}, iArr, new int[]{height, i15, i15}, new int[]{strideWidth, strideWidth, strideWidth}, new int[]{0, 0, 0});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final PlaneLayout buildPlaneSeparatedLayout(ByteBuffer yBuffer, ByteBuffer cbBuffer, ByteBuffer crBuffer, int width, int height, int strideWidth) {
            ByteBuffer[] byteBufferArr = {yBuffer, cbBuffer, crBuffer};
            int i11 = width / 2;
            int i12 = height / 2;
            int i13 = strideWidth / 2;
            return new PlaneLayout(byteBufferArr, new int[]{width, i11, i11}, new int[]{height, i12, i12}, new int[]{strideWidth, i13, i13}, new int[]{0, 0, 0});
        }

        private final ByteBuffer directSlice(ByteBuffer byteBuffer, int i11, int i12) {
            int iPosition = byteBuffer.position() + i11;
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.position(iPosition);
            byteBufferDuplicate.limit(iPosition + i12);
            ByteBuffer byteBufferSlice = byteBufferDuplicate.slice();
            AbstractC6405j.m14277e(byteBufferSlice, "slice(...)");
            return byteBufferSlice;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003JF\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkYuvByteBuffer$PlaneLayout;", "", "buffers", "", "Ljava/nio/ByteBuffer;", "widths", "", "heights", "strides", "slices", "<init>", "([Ljava/nio/ByteBuffer;[I[I[I[I)V", "getBuffers", "()[Ljava/nio/ByteBuffer;", "[Ljava/nio/ByteBuffer;", "getWidths", "()[I", "getHeights", "getStrides", "getSlices", "component1", "component2", "component3", "component4", "component5", "copy", "([Ljava/nio/ByteBuffer;[I[I[I[I)Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkYuvByteBuffer$PlaneLayout;", "equals", "", "other", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class PlaneLayout {
        private final ByteBuffer[] buffers;
        private final int[] heights;
        private final int[] slices;
        private final int[] strides;
        private final int[] widths;

        public PlaneLayout(ByteBuffer[] buffers, int[] widths, int[] heights, int[] strides, int[] slices) {
            AbstractC6405j.m14278f(buffers, "buffers");
            AbstractC6405j.m14278f(widths, "widths");
            AbstractC6405j.m14278f(heights, "heights");
            AbstractC6405j.m14278f(strides, "strides");
            AbstractC6405j.m14278f(slices, "slices");
            this.buffers = buffers;
            this.widths = widths;
            this.heights = heights;
            this.strides = strides;
            this.slices = slices;
        }

        public static /* synthetic */ PlaneLayout copy$default(PlaneLayout planeLayout, ByteBuffer[] byteBufferArr, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                byteBufferArr = planeLayout.buffers;
            }
            if ((i11 & 2) != 0) {
                iArr = planeLayout.widths;
            }
            if ((i11 & 4) != 0) {
                iArr2 = planeLayout.heights;
            }
            if ((i11 & 8) != 0) {
                iArr3 = planeLayout.strides;
            }
            if ((i11 & 16) != 0) {
                iArr4 = planeLayout.slices;
            }
            int[] iArr5 = iArr4;
            int[] iArr6 = iArr2;
            return planeLayout.copy(byteBufferArr, iArr, iArr6, iArr3, iArr5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ByteBuffer[] getBuffers() {
            return this.buffers;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int[] getWidths() {
            return this.widths;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int[] getHeights() {
            return this.heights;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int[] getStrides() {
            return this.strides;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int[] getSlices() {
            return this.slices;
        }

        public final PlaneLayout copy(ByteBuffer[] buffers, int[] widths, int[] heights, int[] strides, int[] slices) {
            AbstractC6405j.m14278f(buffers, "buffers");
            AbstractC6405j.m14278f(widths, "widths");
            AbstractC6405j.m14278f(heights, "heights");
            AbstractC6405j.m14278f(strides, "strides");
            AbstractC6405j.m14278f(slices, "slices");
            return new PlaneLayout(buffers, widths, heights, strides, slices);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaneLayout)) {
                return false;
            }
            PlaneLayout planeLayout = (PlaneLayout) other;
            return AbstractC6405j.m14274b(this.buffers, planeLayout.buffers) && AbstractC6405j.m14274b(this.widths, planeLayout.widths) && AbstractC6405j.m14274b(this.heights, planeLayout.heights) && AbstractC6405j.m14274b(this.strides, planeLayout.strides) && AbstractC6405j.m14274b(this.slices, planeLayout.slices);
        }

        public final ByteBuffer[] getBuffers() {
            return this.buffers;
        }

        public final int[] getHeights() {
            return this.heights;
        }

        public final int[] getSlices() {
            return this.slices;
        }

        public final int[] getStrides() {
            return this.strides;
        }

        public final int[] getWidths() {
            return this.widths;
        }

        public int hashCode() {
            return Arrays.hashCode(this.slices) + ((Arrays.hashCode(this.strides) + ((Arrays.hashCode(this.heights) + ((Arrays.hashCode(this.widths) + (Arrays.hashCode(this.buffers) * 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            String string = Arrays.toString(this.buffers);
            String string2 = Arrays.toString(this.widths);
            String string3 = Arrays.toString(this.heights);
            String string4 = Arrays.toString(this.strides);
            String string5 = Arrays.toString(this.slices);
            StringBuilder sbM17555p = AbstractC8471a.m17555p("PlaneLayout(buffers=", string, ", widths=", string2, ", heights=");
            AbstractC0073a.m146B(sbM17555p, string3, ", strides=", string4, ", slices=");
            return AbstractC0073a.m167s(sbM17555p, string5, ")");
        }
    }

    public VexFwkYuvByteBuffer(ByteBuffer data, int i11, int i12, int i13, int i14, VexFwkImageFormat format) {
        AbstractC6405j.m14278f(data, "data");
        AbstractC6405j.m14278f(format, "format");
        if (!data.isDirect()) {
            throw new IllegalArgumentException("YUV420 ByteBuffer must be direct");
        }
        if (!format.isNv21OrNv12()) {
            throw new IllegalArgumentException("YUV420 ByteBuffer format must be NV21 or NV12");
        }
        if (i11 <= 0 || i12 <= 0) {
            throw new IllegalArgumentException("YUV420 image width and height must be greater than 0");
        }
        if (i11 % 2 != 0 || i12 % 2 != 0) {
            throw new IllegalArgumentException("YUV420 image width and height must be even");
        }
        if (i13 < i11 || i14 < i12) {
            throw new IllegalArgumentException("YUV420 image stride must be greater than or equal to image size");
        }
        int i15 = ((i13 * i14) * 3) / 2;
        if (data.remaining() < i15) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(i15, data.remaining(), "YUV420 data is too small. Expected at least ", ", actual ").toString());
        }
        this.layout = INSTANCE.buildPackedPlaneLayout(data, i11, i12, i13, i14, format);
    }

    public final PlaneLayout getLayout() {
        return this.layout;
    }

    public VexFwkYuvByteBuffer(ByteBuffer yBuffer, ByteBuffer cbBuffer, ByteBuffer crBuffer, int i11, int i12, int i13, VexFwkImageFormat format) {
        AbstractC6405j.m14278f(yBuffer, "yBuffer");
        AbstractC6405j.m14278f(cbBuffer, "cbBuffer");
        AbstractC6405j.m14278f(crBuffer, "crBuffer");
        AbstractC6405j.m14278f(format, "format");
        if (yBuffer.isDirect() && cbBuffer.isDirect() && crBuffer.isDirect()) {
            if (!format.isNv21OrNv12()) {
                throw new IllegalArgumentException("YUV420 ByteBuffer format must be NV21 or NV12");
            }
            if (i11 > 0 && i12 > 0) {
                if (i11 % 2 != 0 || i12 % 2 != 0) {
                    throw new IllegalArgumentException("YUV420 image width and height must be even");
                }
                if (i13 >= i11) {
                    if (i13 % 2 == 0) {
                        int i14 = i13 * i12;
                        int i15 = (i12 / 2) * (i13 / 2);
                        if (yBuffer.remaining() >= i14) {
                            if (cbBuffer.remaining() >= i15) {
                                if (crBuffer.remaining() >= i15) {
                                    this.layout = INSTANCE.buildPlaneSeparatedLayout(yBuffer, cbBuffer, crBuffer, i11, i12, i13);
                                    return;
                                }
                                throw new IllegalArgumentException(AbstractC6317a.m14163g(i15, crBuffer.remaining(), "Cr plane is too small. Expected at least ", ", actual ").toString());
                            }
                            throw new IllegalArgumentException(AbstractC6317a.m14163g(i15, cbBuffer.remaining(), "Cb plane is too small. Expected at least ", ", actual ").toString());
                        }
                        throw new IllegalArgumentException(AbstractC6317a.m14163g(i14, yBuffer.remaining(), "Y plane is too small. Expected at least ", ", actual ").toString());
                    }
                    throw new IllegalArgumentException("YUV420 image stride must be even for plane-separated input");
                }
                throw new IllegalArgumentException("YUV420 image stride must be greater than or equal to image size");
            }
            throw new IllegalArgumentException("YUV420 image width and height must be greater than 0");
        }
        throw new IllegalArgumentException("YUV420 ByteBuffers must be direct");
    }
}
