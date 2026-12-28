package com.samsung.android.sdk.scs.base.connection;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface ServiceConnectionStatus {
    public static final int BINDFAIL = 3;
    public static final int CONNECTED = 1;
    public static final int DISCONNECTED = 2;
}
