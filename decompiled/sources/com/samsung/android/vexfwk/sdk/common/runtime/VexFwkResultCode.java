package com.samsung.android.vexfwk.sdk.common.runtime;

import android.system.OsConstants;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkResultCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "OK", "NOK", "TIME_OUT", "DEAD_OBJ", "NO_INIT", "BAD_VAL", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public enum VexFwkResultCode {
    OK(0),
    NOK(-1),
    TIME_OUT(-2),
    DEAD_OBJ(-3),
    NO_INIT(-4),
    BAD_VAL(-5);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkResultCode$Companion;", "", "<init>", "()V", "fromInt", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkResultCode;", "value", "", "fromVexFwkStatus", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VexFwkResultCode fromInt(int value) {
            for (VexFwkResultCode vexFwkResultCode : VexFwkResultCode.values()) {
                if (vexFwkResultCode.getValue() == value) {
                    return vexFwkResultCode;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }

        public final VexFwkResultCode fromVexFwkStatus(int value) {
            if (value == 0) {
                return VexFwkResultCode.OK;
            }
            if (value == (-OsConstants.ETIMEDOUT)) {
                return VexFwkResultCode.TIME_OUT;
            }
            if (value == (-OsConstants.EPIPE)) {
                return VexFwkResultCode.DEAD_OBJ;
            }
            if (value == (-OsConstants.ENODEV)) {
                return VexFwkResultCode.NO_INIT;
            }
            if (value == (-OsConstants.EINVAL)) {
                return VexFwkResultCode.BAD_VAL;
            }
            return value == Integer.MIN_VALUE ? VexFwkResultCode.NOK : VexFwkResultCode.NOK;
        }

        private Companion() {
        }
    }

    VexFwkResultCode(int i11) {
        this.value = i11;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
