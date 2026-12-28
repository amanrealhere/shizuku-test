package com.samsung.android.vexfwk.param;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/FocalLengthModeType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "FOCAL_LENGTH_MODE_LOW", "FOCAL_LENGTH_MODE_MID", "FOCAL_LENGTH_MODE_HIGH", "FOCAL_LENGTH_MODE_AUTO", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public enum FocalLengthModeType {
    FOCAL_LENGTH_MODE_LOW(0),
    FOCAL_LENGTH_MODE_MID(1),
    FOCAL_LENGTH_MODE_HIGH(2),
    FOCAL_LENGTH_MODE_AUTO(3);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/FocalLengthModeType$Companion;", "", "<init>", "()V", "fromInt", "Lcom/samsung/android/vexfwk/param/FocalLengthModeType;", "value", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FocalLengthModeType fromInt(int value) {
            Object next;
            Iterator<E> it = FocalLengthModeType.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((FocalLengthModeType) next).getValue() != value);
            FocalLengthModeType focalLengthModeType = (FocalLengthModeType) next;
            return focalLengthModeType == null ? FocalLengthModeType.FOCAL_LENGTH_MODE_LOW : focalLengthModeType;
        }

        private Companion() {
        }
    }

    FocalLengthModeType(int i11) {
        this.value = i11;
    }

    public static final FocalLengthModeType fromInt(int i11) {
        return INSTANCE.fromInt(i11);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
