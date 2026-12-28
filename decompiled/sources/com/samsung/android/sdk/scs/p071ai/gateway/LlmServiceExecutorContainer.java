package com.samsung.android.sdk.scs.p071ai.gateway;

import android.content.Context;
import com.samsung.android.sdk.scs.p071ai.gateway.executor.VoidContainer;
import com.samsung.android.sdk.scs.p071ai.language.AppInfo;

/* JADX INFO: loaded from: classes2.dex */
public abstract class LlmServiceExecutorContainer extends AiServiceExecutorContainer<AppInfo> implements VoidContainer {

    /* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.gateway.LlmServiceExecutorContainer$1 */
    public static /* synthetic */ class C29871 {

        /* JADX INFO: renamed from: $SwitchMap$com$samsung$android$sdk$scs$ai$language$AppInfo$RequestType */
        static final /* synthetic */ int[] f18346x4e450857;

        static {
            int[] iArr = new int[AppInfo.RequestType.values().length];
            f18346x4e450857 = iArr;
            try {
                iArr[AppInfo.RequestType.ONDEVICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public LlmServiceExecutorContainer(Context context) {
        super(context);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.gateway.executor.VoidContainer
    public void release() {
        releaseExecutors(this.mServiceExecutorMap);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.gateway.AiServiceExecutorContainer
    public AiServiceExecutorFactory.ServiceType getServiceType(AppInfo appInfo) {
        if (appInfo == null) {
            return AiServiceExecutorFactory.ServiceType.SIVS;
        }
        return C29871.f18346x4e450857[appInfo.getRequestType().ordinal()] != 1 ? AiServiceExecutorFactory.ServiceType.SIVS : AiServiceExecutorFactory.ServiceType.AI_CORE;
    }
}
