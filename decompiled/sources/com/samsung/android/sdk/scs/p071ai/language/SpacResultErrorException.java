package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.sdk.scs.base.ResultException;

/* JADX INFO: loaded from: classes2.dex */
public final class SpacResultErrorException extends ResultException {
    private final String phase;
    private final String providerErrorCode;
    private final String providerErrorType;
    private final boolean retryable;
    private final String spacErrorCode;

    public SpacResultErrorException(int i11, String str, String str2, boolean z9, String str3, String str4) {
        this(i11, str, str2, z9, str3, null, str4);
    }

    public String getPhase() {
        return this.phase;
    }

    public String getProviderErrorCode() {
        return this.providerErrorCode;
    }

    public String getProviderErrorType() {
        return this.providerErrorType;
    }

    public String getSpacErrorCode() {
        return this.spacErrorCode;
    }

    public boolean isRetryable() {
        return this.retryable;
    }

    public SpacResultErrorException(int i11, String str, String str2, boolean z9, String str3, String str4, String str5) {
        super(i11, str5);
        this.spacErrorCode = str;
        this.phase = str2;
        this.retryable = z9;
        this.providerErrorCode = str3;
        this.providerErrorType = str4;
    }
}
