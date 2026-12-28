package com.samsung.android.sdk.routines.p070v3.data;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import com.samsung.android.sdk.routines.p070v3.internal.Log;

/* JADX INFO: loaded from: classes2.dex */
public class ActionValidity {
    public final int customCode;
    public final Validity validity;

    public static class Default extends ActionValidity {
        public Default(Validity validity) {
            super(validity);
        }
    }

    public static class Error extends ActionValidity {
        public Error(int customCode) {
            super(customCode);
        }
    }

    public enum Validity {
        VALID(1),
        INVALID_PARAMETER(-1),
        NOT_AVAILABLE(-2),
        NOT_SUPPORTED(-3),
        CUSTOM_ERROR(-999);

        public final int value;

        Validity(int i11) {
            this.value = i11;
        }
    }

    public ActionValidity(Validity validity) {
        this.validity = validity;
        this.customCode = EnumC1814f0.EDITION_MAX_VALUE;
    }

    public boolean isValidCustomCode() {
        if (this.validity != Validity.CUSTOM_ERROR) {
            return false;
        }
        return CustomCodeBase.isValidCodeValue(this.customCode);
    }

    public ActionValidity(int i11) {
        if (!CustomCodeBase.isValidCodeValue(i11)) {
            Log.m8644e("ActionValidity", "ActionValidity: Out of range of code value: 0x" + Integer.toHexString(i11));
            this.validity = Validity.NOT_AVAILABLE;
            this.customCode = EnumC1814f0.EDITION_MAX_VALUE;
            return;
        }
        this.validity = Validity.CUSTOM_ERROR;
        this.customCode = i11;
    }
}
