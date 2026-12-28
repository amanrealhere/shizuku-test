package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import com.samsung.android.visual.p074ai.sdkcommon.IC2paManifestsCallback;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes2.dex */
public abstract class C2paManifestsCallback extends IC2paManifestsCallback.Stub {
    @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paManifestsCallback
    public void onPfdCreation(ParcelFileDescriptor parcelFileDescriptor, boolean z9) throws RemoteException {
        try {
            try {
                try {
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptor.getFileDescriptor());
                    try {
                        InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
                        try {
                            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                            try {
                                onResult((String) bufferedReader.lines().collect(Collectors.joining("\n")), z9, true);
                                bufferedReader.close();
                                inputStreamReader.close();
                                fileInputStream.close();
                                parcelFileDescriptor.close();
                            } catch (Throwable th2) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            try {
                                inputStreamReader.close();
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                            throw th4;
                        }
                    } catch (Throwable th6) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                        }
                        throw th6;
                    }
                } catch (IOException | SecurityException e2) {
                    Log.e("C2paClient", "Error while closing pfd");
                    onError(C2paError.PFD_READ_ERROR.getErrString());
                    e2.printStackTrace();
                }
            } catch (Exception unused) {
                onError(C2paError.PFD_READ_ERROR.getErrString());
                Log.e("C2paClient", "Error while reading c2pa manifest from pfd");
                parcelFileDescriptor.close();
            }
        } catch (Throwable th8) {
            try {
                parcelFileDescriptor.close();
            } catch (IOException | SecurityException e11) {
                Log.e("C2paClient", "Error while closing pfd");
                onError(C2paError.PFD_READ_ERROR.getErrString());
                e11.printStackTrace();
            }
            throw th8;
        }
    }
}
