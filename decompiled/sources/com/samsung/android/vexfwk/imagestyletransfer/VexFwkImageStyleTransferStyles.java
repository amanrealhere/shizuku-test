package com.samsung.android.vexfwk.imagestyletransfer;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/imagestyletransfer/VexFwkImageStyleTransferStyles;", "", "<init>", "()V", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageStyleTransferStyles {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/vexfwk/imagestyletransfer/VexFwkImageStyleTransferStyles$Companion;", "", "<init>", "()V", "fromIntToStyleTransferType", "Lcom/samsung/android/vexfwk/imagestyletransfer/VexFwkImageStyleTransferStyles$Companion$StyleTransferType;", "value", "", "StyleTransferType", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/imagestyletransfer/VexFwkImageStyleTransferStyles$Companion$StyleTransferType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "STYLE_COLOR_PENCIL", "STYLE_COMIC", "STYLE_WATERCOLOR", "STYLE_BLUE_INK", "STYLE_PASTEL", "STYLE_MARKER", "STYLE_LINE_ART", "STYLE_OIL_PAINT", "STYLE_CUBIST", "STYLE_PEN_AND_WASH", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public enum StyleTransferType {
            STYLE_COLOR_PENCIL(0),
            STYLE_COMIC(1),
            STYLE_WATERCOLOR(2),
            STYLE_BLUE_INK(3),
            STYLE_PASTEL(4),
            STYLE_MARKER(5),
            STYLE_LINE_ART(6),
            STYLE_OIL_PAINT(7),
            STYLE_CUBIST(8),
            STYLE_PEN_AND_WASH(9);

            private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
            private final int value;

            StyleTransferType(int i11) {
                this.value = i11;
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public final int getValue() {
                return this.value;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StyleTransferType fromIntToStyleTransferType(int value) {
            for (StyleTransferType styleTransferType : StyleTransferType.values()) {
                if (styleTransferType.getValue() == value) {
                    return styleTransferType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }
}
