package com.samsung.android.sdk.scs.p071ai.core;

import android.os.Bundle;
import com.samsung.android.sdk.scs.p071ai.text.entity.BasicEntity;
import com.samsung.android.sdk.scs.p071ai.text.entity.BasicEntityExtractor;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class BasicEntityResult {
    private BasicEntityResult() {
    }

    public static List<BasicEntity> fromBundle(Bundle bundle) {
        return BasicEntityExtractor.parseEntities(bundle);
    }

    public static List<BasicEntity> fromResult(GenericInferenceResult genericInferenceResult) {
        return fromBundle(genericInferenceResult != null ? genericInferenceResult.getBundle() : null);
    }
}
