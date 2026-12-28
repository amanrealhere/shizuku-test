package com.samsung.android.vexfwk.param;

import androidx.fragment.app.C0436e0;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J&\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0002\u0010\u0007R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0004\u0010\u0007¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParamsExtV1;", "", "isNeedIntermediateImage", "", "isClockSpeedUp", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParamsExtV1;", "equals", "other", "hashCode", "", "toString", "", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkDocumentRefinerParamsExtV1 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Boolean isClockSpeedUp;
    private final Boolean isNeedIntermediateImage;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParamsExtV1$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentRefinerParamsExtV1;", "<init>", "()V", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<VexFwkDocumentRefinerParamsExtV1> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:7:0x0016  */
        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public VexFwkDocumentRefinerParamsExtV1 fromBuffer(ByteBuffer buffer) {
            Boolean bool;
            AbstractC6405j.m14278f(buffer, "buffer");
            Boolean bool2 = null;
            if (buffer.remaining() < 4) {
                bool = null;
            } else {
                int i11 = buffer.getInt();
                if (i11 == 0) {
                    bool = Boolean.FALSE;
                } else if (i11 != 1) {
                    bool = null;
                } else {
                    bool = Boolean.TRUE;
                }
            }
            if (buffer.remaining() >= 4) {
                int i12 = buffer.getInt();
                if (i12 == 0) {
                    bool2 = Boolean.FALSE;
                } else if (i12 == 1) {
                    bool2 = Boolean.TRUE;
                }
            }
            return new VexFwkDocumentRefinerParamsExtV1(bool, bool2);
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(VexFwkDocumentRefinerParamsExtV1 value) {
            int i11;
            AbstractC6405j.m14278f(value, "value");
            ByteBuffer byteBufferAllocateBuffer = allocateBuffer(8);
            Boolean boolIsNeedIntermediateImage = value.isNeedIntermediateImage();
            int i12 = 1;
            if (boolIsNeedIntermediateImage == null) {
                i11 = -1;
            } else if (boolIsNeedIntermediateImage.equals(Boolean.FALSE)) {
                i11 = 0;
            } else {
                if (!boolIsNeedIntermediateImage.equals(Boolean.TRUE)) {
                    throw new C0436e0(7);
                }
                i11 = 1;
            }
            byteBufferAllocateBuffer.putInt(i11);
            Boolean boolIsClockSpeedUp = value.isClockSpeedUp();
            if (boolIsClockSpeedUp == null) {
                i12 = -1;
            } else if (boolIsClockSpeedUp.equals(Boolean.FALSE)) {
                i12 = 0;
            } else if (!boolIsClockSpeedUp.equals(Boolean.TRUE)) {
                throw new C0436e0(7);
            }
            byteBufferAllocateBuffer.putInt(i12);
            return byteBufferAllocateBuffer;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VexFwkDocumentRefinerParamsExtV1() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ VexFwkDocumentRefinerParamsExtV1 copy$default(VexFwkDocumentRefinerParamsExtV1 vexFwkDocumentRefinerParamsExtV1, Boolean bool, Boolean bool2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = vexFwkDocumentRefinerParamsExtV1.isNeedIntermediateImage;
        }
        if ((i11 & 2) != 0) {
            bool2 = vexFwkDocumentRefinerParamsExtV1.isClockSpeedUp;
        }
        return vexFwkDocumentRefinerParamsExtV1.copy(bool, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsNeedIntermediateImage() {
        return this.isNeedIntermediateImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsClockSpeedUp() {
        return this.isClockSpeedUp;
    }

    public final VexFwkDocumentRefinerParamsExtV1 copy(Boolean isNeedIntermediateImage, Boolean isClockSpeedUp) {
        return new VexFwkDocumentRefinerParamsExtV1(isNeedIntermediateImage, isClockSpeedUp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VexFwkDocumentRefinerParamsExtV1)) {
            return false;
        }
        VexFwkDocumentRefinerParamsExtV1 vexFwkDocumentRefinerParamsExtV1 = (VexFwkDocumentRefinerParamsExtV1) other;
        return AbstractC6405j.m14274b(this.isNeedIntermediateImage, vexFwkDocumentRefinerParamsExtV1.isNeedIntermediateImage) && AbstractC6405j.m14274b(this.isClockSpeedUp, vexFwkDocumentRefinerParamsExtV1.isClockSpeedUp);
    }

    public int hashCode() {
        Boolean bool = this.isNeedIntermediateImage;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isClockSpeedUp;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Boolean isClockSpeedUp() {
        return this.isClockSpeedUp;
    }

    public final Boolean isNeedIntermediateImage() {
        return this.isNeedIntermediateImage;
    }

    public String toString() {
        return "VexFwkDocumentRefinerParamsExtV1(isNeedIntermediateImage=" + this.isNeedIntermediateImage + ", isClockSpeedUp=" + this.isClockSpeedUp + ")";
    }

    public VexFwkDocumentRefinerParamsExtV1(Boolean bool, Boolean bool2) {
        this.isNeedIntermediateImage = bool;
        this.isClockSpeedUp = bool2;
    }

    public /* synthetic */ VexFwkDocumentRefinerParamsExtV1(Boolean bool, Boolean bool2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? null : bool2);
    }
}
