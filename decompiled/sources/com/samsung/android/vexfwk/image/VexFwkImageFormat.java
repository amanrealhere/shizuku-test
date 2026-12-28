package com.samsung.android.vexfwk.image;

import android.hardware.HardwareBuffer;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/image/VexFwkImageFormat;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "UNKNOWN", "NV12", "NV21", "RGB_888", "RGBA_8888", "YUV_420_SP_VENUS", "isNv21OrNv12", "", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public enum VexFwkImageFormat {
    UNKNOWN(0),
    NV12(1),
    NV21(2),
    RGB_888(3),
    RGBA_8888(4),
    YUV_420_SP_VENUS(5);

    private static final int HARDWARE_BUFFER_FORMAT_YCBCR_420_SP_VENUS = 2141391876;
    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/image/VexFwkImageFormat$Companion;", "", "<init>", "()V", "HARDWARE_BUFFER_FORMAT_YCBCR_420_SP_VENUS", "", "from", "Lcom/samsung/android/vexfwk/image/VexFwkImageFormat;", "value", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:11:0x0018  */
        public final VexFwkImageFormat from(int value) {
            for (VexFwkImageFormat vexFwkImageFormat : VexFwkImageFormat.values()) {
                if (vexFwkImageFormat.getValue() == value) {
                    if (vexFwkImageFormat != null) {
                        return vexFwkImageFormat;
                    }
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(value, "Unknown image format "));
                }
            }
            vexFwkImageFormat = null;
            if (vexFwkImageFormat != null) {
                return vexFwkImageFormat;
            }
            throw new IllegalArgumentException(AbstractC8471a.m17545f(value, "Unknown image format "));
        }

        private Companion() {
        }

        public final VexFwkImageFormat from(HardwareBuffer hardwareBuffer) {
            AbstractC6405j.m14278f(hardwareBuffer, "hardwareBuffer");
            int format = hardwareBuffer.getFormat();
            if (format == 1) {
                return VexFwkImageFormat.RGBA_8888;
            }
            if (format == 35) {
                return VexFwkImageFormat.NV12;
            }
            if (format == VexFwkImageFormat.HARDWARE_BUFFER_FORMAT_YCBCR_420_SP_VENUS) {
                return VexFwkImageFormat.YUV_420_SP_VENUS;
            }
            throw new IllegalArgumentException(AbstractC8471a.m17545f(hardwareBuffer.getFormat(), "Unsupported hardware buffer format "));
        }
    }

    VexFwkImageFormat(int i11) {
        this.value = i11;
    }

    public static final VexFwkImageFormat from(int i11) {
        return INSTANCE.from(i11);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public final boolean isNv21OrNv12() {
        return this == NV21 || this == NV12;
    }

    public static final VexFwkImageFormat from(HardwareBuffer hardwareBuffer) {
        return INSTANCE.from(hardwareBuffer);
    }
}
