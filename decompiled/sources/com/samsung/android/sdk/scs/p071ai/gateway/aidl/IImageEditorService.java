package com.samsung.android.sdk.scs.p071ai.gateway.aidl;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IImageEditorService {
    Bundle cancel(int i11, Bundle bundle) throws RemoteException;

    Bundle generate(int i11, Bundle bundle) throws RemoteException;

    void prepare(int i11) throws RemoteException;

    void release(int i11) throws RemoteException;
}
