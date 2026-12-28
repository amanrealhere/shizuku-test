package com.samsung.android.vexfwk;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \n2\u00020\u0001:\u0003\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\u000b\f¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/VexFwkStatus;", "", "code", "", "<init>", "(I)V", "getCode", "()I", "OK", "ERR", "Companion", "Lcom/samsung/android/vexfwk/VexFwkStatus$ERR;", "Lcom/samsung/android/vexfwk/VexFwkStatus$OK;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class VexFwkStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int code;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/VexFwkStatus$Companion;", "", "<init>", "()V", "fromCode", "Lcom/samsung/android/vexfwk/VexFwkStatus;", "code", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VexFwkStatus fromCode(int code) {
            return code == 0 ? C3192OK.INSTANCE : new ERR(VexFwkError.INSTANCE.from(code));
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/vexfwk/VexFwkStatus$ERR;", "Lcom/samsung/android/vexfwk/VexFwkStatus;", "error", "Lcom/samsung/android/vexfwk/VexFwkError;", "<init>", "(Lcom/samsung/android/vexfwk/VexFwkError;)V", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class ERR extends VexFwkStatus {
        private final VexFwkError error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ERR(VexFwkError error) {
            super(error.getCode(), null);
            AbstractC6405j.m14278f(error, "error");
            this.error = error;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final VexFwkError getError() {
            return this.error;
        }

        public static /* synthetic */ ERR copy$default(ERR err, VexFwkError vexFwkError, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                vexFwkError = err.error;
            }
            return err.copy(vexFwkError);
        }

        public final ERR copy(VexFwkError error) {
            AbstractC6405j.m14278f(error, "error");
            return new ERR(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ERR) && this.error == ((ERR) other).error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "ERR(error=" + this.error + ")";
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.VexFwkStatus$OK */
    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/VexFwkStatus$OK;", "Lcom/samsung/android/vexfwk/VexFwkStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class C3192OK extends VexFwkStatus {
        public static final C3192OK INSTANCE = new C3192OK();

        private C3192OK() {
            super(0, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof C3192OK);
        }

        public int hashCode() {
            return 2081034314;
        }

        public String toString() {
            return "OK";
        }
    }

    public /* synthetic */ VexFwkStatus(int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11);
    }

    public static final VexFwkStatus fromCode(int i11) {
        return INSTANCE.fromCode(i11);
    }

    public final int getCode() {
        return this.code;
    }

    private VexFwkStatus(int i11) {
        this.code = i11;
    }
}
