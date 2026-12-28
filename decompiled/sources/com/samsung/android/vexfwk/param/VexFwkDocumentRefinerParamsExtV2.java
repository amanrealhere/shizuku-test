package com.samsung.android.vexfwk.param;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParamsExtV2;", "", "twoPageScanBaseWidth", "", "twoPageScanBaseHeight", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getTwoPageScanBaseWidth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTwoPageScanBaseHeight", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParamsExtV2;", "equals", "", "other", "hashCode", "toString", "", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkDocumentRefinerParamsExtV2 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Integer twoPageScanBaseHeight;
    private final Integer twoPageScanBaseWidth;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParamsExtV2$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParamsExtV2;", "<init>", "()V", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<VexFwkDocumentRefinerParamsExtV2> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:6:0x001c  */
        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public VexFwkDocumentRefinerParamsExtV2 fromBuffer(ByteBuffer buffer) {
            Integer numValueOf;
            AbstractC6405j.m14278f(buffer, "buffer");
            Integer num = null;
            if (buffer.remaining() >= 4) {
                numValueOf = Integer.valueOf(buffer.getInt());
                if (numValueOf.intValue() == -1) {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            if (buffer.remaining() >= 4) {
                Integer numValueOf2 = Integer.valueOf(buffer.getInt());
                if (numValueOf2.intValue() != -1) {
                    num = numValueOf2;
                }
            }
            return new VexFwkDocumentRefinerParamsExtV2(numValueOf, num);
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(VexFwkDocumentRefinerParamsExtV2 value) {
            AbstractC6405j.m14278f(value, "value");
            ByteBuffer byteBufferAllocateBuffer = allocateBuffer(8);
            Integer twoPageScanBaseWidth = value.getTwoPageScanBaseWidth();
            byteBufferAllocateBuffer.putInt(twoPageScanBaseWidth != null ? twoPageScanBaseWidth.intValue() : -1);
            Integer twoPageScanBaseHeight = value.getTwoPageScanBaseHeight();
            byteBufferAllocateBuffer.putInt(twoPageScanBaseHeight != null ? twoPageScanBaseHeight.intValue() : -1);
            return byteBufferAllocateBuffer;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VexFwkDocumentRefinerParamsExtV2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ VexFwkDocumentRefinerParamsExtV2 copy$default(VexFwkDocumentRefinerParamsExtV2 vexFwkDocumentRefinerParamsExtV2, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = vexFwkDocumentRefinerParamsExtV2.twoPageScanBaseWidth;
        }
        if ((i11 & 2) != 0) {
            num2 = vexFwkDocumentRefinerParamsExtV2.twoPageScanBaseHeight;
        }
        return vexFwkDocumentRefinerParamsExtV2.copy(num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getTwoPageScanBaseWidth() {
        return this.twoPageScanBaseWidth;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTwoPageScanBaseHeight() {
        return this.twoPageScanBaseHeight;
    }

    public final VexFwkDocumentRefinerParamsExtV2 copy(Integer twoPageScanBaseWidth, Integer twoPageScanBaseHeight) {
        return new VexFwkDocumentRefinerParamsExtV2(twoPageScanBaseWidth, twoPageScanBaseHeight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VexFwkDocumentRefinerParamsExtV2)) {
            return false;
        }
        VexFwkDocumentRefinerParamsExtV2 vexFwkDocumentRefinerParamsExtV2 = (VexFwkDocumentRefinerParamsExtV2) other;
        return AbstractC6405j.m14274b(this.twoPageScanBaseWidth, vexFwkDocumentRefinerParamsExtV2.twoPageScanBaseWidth) && AbstractC6405j.m14274b(this.twoPageScanBaseHeight, vexFwkDocumentRefinerParamsExtV2.twoPageScanBaseHeight);
    }

    public final Integer getTwoPageScanBaseHeight() {
        return this.twoPageScanBaseHeight;
    }

    public final Integer getTwoPageScanBaseWidth() {
        return this.twoPageScanBaseWidth;
    }

    public int hashCode() {
        Integer num = this.twoPageScanBaseWidth;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.twoPageScanBaseHeight;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "VexFwkDocumentRefinerParamsExtV2(twoPageScanBaseWidth=" + this.twoPageScanBaseWidth + ", twoPageScanBaseHeight=" + this.twoPageScanBaseHeight + ")";
    }

    public VexFwkDocumentRefinerParamsExtV2(Integer num, Integer num2) {
        this.twoPageScanBaseWidth = num;
        this.twoPageScanBaseHeight = num2;
    }

    public /* synthetic */ VexFwkDocumentRefinerParamsExtV2(Integer num, Integer num2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : num2);
    }
}
