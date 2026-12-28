package com.samsung.android.sdk.scs.p071ai.gateway;

import android.os.IBinder;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class AiServiceFactory<T> implements IServiceFactory<T> {
    private final Function<IBinder, T> creator;

    public AiServiceFactory(Function<IBinder, T> function) {
        this.creator = function;
    }

    @Override // com.samsung.android.sdk.scs.p071ai.gateway.IServiceFactory
    public T createService(IBinder iBinder) {
        return this.creator.apply(iBinder);
    }
}
