package com.samsung.android.lvmmanager.p065ai.connector;

import android.content.Context;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.p065ai.response.Base64Sender;
import com.samsung.android.lvmmanager.p065ai.response.ByteArrayJpegEncodedSender;
import com.samsung.android.lvmmanager.p065ai.response.ResponseSender;
import com.samsung.android.lvmmanager.p065ai.type.EditImageRequestContent;
import com.samsung.android.lvmmanager.p065ai.type.SketchGuidedEditingRequestContent;
import com.samsung.android.lvmmanager.utils.LogFilter;

/* JADX INFO: loaded from: classes.dex */
public abstract class ConnectorSourceBase implements ConnectorSource {
    private static final String TAG = "LVM_ConnectorSourceBase";

    public ResponseSender getResponseStrategy(AIDelegate.RESPONSE_IMAGE_TYPE responseImageType) {
        if (responseImageType == AIDelegate.RESPONSE_IMAGE_TYPE.BASE64) {
            return new Base64Sender();
        }
        if (responseImageType == AIDelegate.RESPONSE_IMAGE_TYPE.BYTE_ARRAY_JPEG_ENCODED) {
            return new ByteArrayJpegEncodedSender();
        }
        LogFilter.m8459e(TAG, "@getResponseStrategy, input type is unknown or null. " + responseImageType);
        return null;
    }

    public abstract void runEditImage(Context context, EditImageRequestContent mutableContent, AIDelegate.Callback callback);

    public abstract void runSketchGuidedEditing(Context context, SketchGuidedEditingRequestContent mutableContent, String description, AIDelegate.Callback callback);
}
