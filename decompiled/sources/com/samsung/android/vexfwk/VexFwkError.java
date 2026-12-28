package com.samsung.android.vexfwk;

import android.system.OsConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/VexFwkError;", "", "code", "", "<init>", "(Ljava/lang/String;II)V", "getCode", "()I", "UNKNOWN_ERROR", "TIME_OUT", "DEAD_OBJ", "NO_INIT", "BAD_VALUE", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public enum VexFwkError {
    UNKNOWN_ERROR(Integer.MIN_VALUE),
    TIME_OUT(-OsConstants.ETIMEDOUT),
    DEAD_OBJ(-OsConstants.EPIPE),
    NO_INIT(-OsConstants.ENODEV),
    BAD_VALUE(-OsConstants.EINVAL);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/VexFwkError$Companion;", "", "<init>", "()V", "from", "Lcom/samsung/android/vexfwk/VexFwkError;", "code", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017  */
        /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
        public final VexFwkError from(int code) {
            for (VexFwkError vexFwkError : VexFwkError.values()) {
                if (vexFwkError.getCode() == code) {
                    if (vexFwkError == null) {
                        return VexFwkError.UNKNOWN_ERROR;
                    }
                    return vexFwkError;
                }
            }
            vexFwkError = null;
            if (vexFwkError == null) {
                return VexFwkError.UNKNOWN_ERROR;
            }
            return vexFwkError;
        }

        private Companion() {
        }
    }

    VexFwkError(int i11) {
        this.code = i11;
    }

    public static final VexFwkError from(int i11) {
        return INSTANCE.from(i11);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
