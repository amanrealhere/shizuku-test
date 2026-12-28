package com.samsung.android.vexfwk.imagestyletransfer;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/vexfwk/imagestyletransfer/VexFwkImageStyleTransferCapabilityType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "CAPABILITY_STYLE_TRANSFER_COLOR_PENCIL", "CAPABILITY_STYLE_TRANSFER_COMIC", "CAPABILITY_STYLE_TRANSFER_WATERCOLOR", "CAPABILITY_STYLE_TRANSFER_BLUE_INK", "CAPABILITY_STYLE_TRANSFER_PASTEL", "CAPABILITY_STYLE_TRANSFER_MARKER", "CAPABILITY_STYLE_TRANSFER_LINE_ART", "CAPABILITY_STYLE_TRANSFER_OIL_PAINT", "CAPABILITY_STYLE_TRANSFER_CUBIST", "CAPABILITY_STYLE_TRANSFER_PEN_AND_WASH", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public enum VexFwkImageStyleTransferCapabilityType {
    CAPABILITY_STYLE_TRANSFER_COLOR_PENCIL(0),
    CAPABILITY_STYLE_TRANSFER_COMIC(1),
    CAPABILITY_STYLE_TRANSFER_WATERCOLOR(2),
    CAPABILITY_STYLE_TRANSFER_BLUE_INK(3),
    CAPABILITY_STYLE_TRANSFER_PASTEL(4),
    CAPABILITY_STYLE_TRANSFER_MARKER(5),
    CAPABILITY_STYLE_TRANSFER_LINE_ART(6),
    CAPABILITY_STYLE_TRANSFER_OIL_PAINT(7),
    CAPABILITY_STYLE_TRANSFER_CUBIST(8),
    CAPABILITY_STYLE_TRANSFER_PEN_AND_WASH(9);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/imagestyletransfer/VexFwkImageStyleTransferCapabilityType$Companion;", "", "<init>", "()V", "fromInt", "Lcom/samsung/android/vexfwk/imagestyletransfer/VexFwkImageStyleTransferCapabilityType;", "value", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VexFwkImageStyleTransferCapabilityType fromInt(int value) {
            for (VexFwkImageStyleTransferCapabilityType vexFwkImageStyleTransferCapabilityType : VexFwkImageStyleTransferCapabilityType.values()) {
                if (vexFwkImageStyleTransferCapabilityType.getValue() == value) {
                    return vexFwkImageStyleTransferCapabilityType;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }

        private Companion() {
        }
    }

    VexFwkImageStyleTransferCapabilityType(int i11) {
        this.value = i11;
    }

    public static final VexFwkImageStyleTransferCapabilityType fromInt(int i11) {
        return INSTANCE.fromInt(i11);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
