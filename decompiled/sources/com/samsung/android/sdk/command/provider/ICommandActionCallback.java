package com.samsung.android.sdk.command.provider;

import com.samsung.android.sdk.command.Command;

/* JADX INFO: loaded from: classes2.dex */
public interface ICommandActionCallback {
    void onActionFinished(int i11, String str);

    @Deprecated
    void onActionFinished(int i11, String str, Command command);
}
