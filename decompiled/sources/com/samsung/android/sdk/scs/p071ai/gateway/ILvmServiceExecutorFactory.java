package com.samsung.android.sdk.scs.p071ai.gateway;

import android.os.IInterface;

/* JADX INFO: loaded from: classes2.dex */
public interface ILvmServiceExecutorFactory {
    AiServiceExecutor<? extends IInterface> createImageEditor(AiServiceExecutorFactory.ServiceType serviceType, String str);
}
