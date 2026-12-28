package com.samsung.android.sdk.routines.p070v3.data;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.imagetranslation.common.LttEngineErrors;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import com.samsung.android.sdk.routines.p070v3.internal.Log;

/* JADX INFO: loaded from: classes2.dex */
public class ConditionValidity {
    public final int customCode;
    public final Validity validity;

    public static class Error extends ConditionValidity {
        public Error(int customCode) {
            super(Validity.CUSTOM_ERROR, customCode);
        }
    }

    public static class InvalidParameter extends ConditionValidity {
        public InvalidParameter() {
            super(Validity.INVALID_PARAMETER);
        }
    }

    public static class NotAvailable extends ConditionValidity {
        public NotAvailable() {
            super(Validity.NOT_AVAILABLE);
        }
    }

    public static class NotSupport extends ConditionValidity {
        public NotSupport() {
            super(Validity.NOT_SUPPORTED);
        }
    }

    public static class Valid extends ConditionValidity {
        public Valid() {
            super(Validity.VALID);
        }
    }

    public enum Validity {
        VALID(1),
        INVALID_PARAMETER(-1),
        NOT_AVAILABLE(-2),
        NOT_SUPPORTED(-3),
        PERMISSION_DENIED(LttEngineErrors.ERROR_INPAINTING_VEX_MANAGER_NULL),
        CUSTOM_WARNING(-998),
        CUSTOM_ERROR(-999);

        public final int value;

        Validity(int i11) {
            this.value = i11;
        }
    }

    public enum ValidityType {
        GENERAL,
        CUSTOM_ERROR,
        CUSTOM_WARNING
    }

    public static class Warning extends ConditionValidity {
        public Warning(int customCode) {
            super(Validity.CUSTOM_WARNING, customCode);
        }
    }

    public ConditionValidity(Validity validity) {
        this.validity = validity;
        this.customCode = EnumC1814f0.EDITION_MAX_VALUE;
    }

    public boolean isValidCustomCode() {
        Validity validity = this.validity;
        if (validity == Validity.CUSTOM_WARNING || validity == Validity.CUSTOM_ERROR) {
            return CustomCodeBase.isValidCodeValue(this.customCode);
        }
        return false;
    }

    public ConditionValidity(Validity validity, int i11) {
        if (!CustomCodeBase.isValidCodeValue(i11)) {
            Log.m8644e("RoutineSDK", "ConditionValidity: Out of range of customCode=0x" + Integer.toHexString(i11));
            this.validity = Validity.NOT_AVAILABLE;
            this.customCode = EnumC1814f0.EDITION_MAX_VALUE;
            return;
        }
        this.validity = validity;
        this.customCode = i11;
    }
}
