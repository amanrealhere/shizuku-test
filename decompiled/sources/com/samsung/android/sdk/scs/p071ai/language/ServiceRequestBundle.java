package com.samsung.android.sdk.scs.p071ai.language;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
final class ServiceRequestBundle implements AutoCloseable {
    private final Bundle bundle;
    private final AtomicBoolean closed = new AtomicBoolean(false);

    public ServiceRequestBundle(Bundle bundle) {
        this.bundle = bundle;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            LlmRequestParams.closeDataParcelFileDescriptors(this.bundle);
        }
    }

    public Bundle getBundle() {
        return this.bundle;
    }
}
