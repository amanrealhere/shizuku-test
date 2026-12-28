package com.sec.spac.core.domain.model;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/FraudValidationResult;", "", "", "blindFptSignature", "[B", "getBlindFptSignature", "()[B", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class FraudValidationResult {
    private final byte[] blindFptSignature;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!FraudValidationResult.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.sec.spac.core.domain.model.FraudValidationResult");
        return Arrays.equals(this.blindFptSignature, ((FraudValidationResult) obj).blindFptSignature);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.blindFptSignature);
    }

    public final String toString() {
        return AbstractC2834b.m8493j("FraudValidationResult(blindFptSignature=", Arrays.toString(this.blindFptSignature), ")");
    }
}
