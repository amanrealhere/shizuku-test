package com.samsung.android.lvmmanager.p065ai.response;

import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public interface ResponseSender {
    void sendBase64(ArrayList<ImageResponse> imageResponses, AIDelegate.Callback callback, long ms2);

    void sendByteString(ArrayList<ImageResponse> imageResponses, AIDelegate.Callback callback, long ms2);

    void sendString(ArrayList<String> resultArray, AIDelegate.Callback callback, long ms2);
}
