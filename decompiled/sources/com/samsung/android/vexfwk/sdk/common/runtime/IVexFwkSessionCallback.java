package com.samsung.android.vexfwk.sdk.common.runtime;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/IVexFwkSessionCallback;", "", "onRequestProgressed", "", "partialResult", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionPartialResult;", "onRequestCompleted", "totalResult", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface IVexFwkSessionCallback {

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        public static void onRequestCompleted(IVexFwkSessionCallback iVexFwkSessionCallback, VexFwkSessionTotalResult totalResult) {
            AbstractC6405j.m14278f(totalResult, "totalResult");
        }

        public static void onRequestProgressed(IVexFwkSessionCallback iVexFwkSessionCallback, VexFwkSessionPartialResult partialResult) {
            AbstractC6405j.m14278f(partialResult, "partialResult");
        }
    }

    void onRequestCompleted(VexFwkSessionTotalResult totalResult);

    void onRequestProgressed(VexFwkSessionPartialResult partialResult);
}
