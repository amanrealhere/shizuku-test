package com.samsung.android.lvmmanager.p065ai.direct;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.p065ai.connector.ConnectorSourceBase;
import com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeBase64;
import com.samsung.android.lvmmanager.p065ai.response.ImageResponse;
import com.samsung.android.lvmmanager.p065ai.response.ResponseSender;
import com.samsung.android.lvmmanager.p065ai.type.EditImageRequestContent;
import com.samsung.android.lvmmanager.p065ai.type.SketchGuidedEditingRequestContent;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.LvmUtils;
import com.samsung.android.lvmmanager.utils.StringUtil;
import com.samsung.android.lvmmanager.utils.Utils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Locale;
import srib.aivs.lvmpm.LVMInterface;

/* JADX INFO: loaded from: classes.dex */
public class LvmOnDevicePackage extends ConnectorSourceBase {
    private static final String TAG = "LvmOnDevicePackage";
    private LVMInterface sribMidasInterface;
    private volatile boolean mIsCanceled = false;
    private String mConfigPath = "/data/lvm/lvm_config.json";

    private Bitmap getBitmap(byte[] outputBuff, int width, int height) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(outputBuff);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferWrap);
        return bitmapCreateBitmap;
    }

    @Override // com.samsung.android.lvmmanager.p065ai.connector.ConnectorSource
    public void cancel() {
        LogFilter.m8460i(TAG, "@cancel");
        this.mIsCanceled = true;
    }

    @Override // com.samsung.android.lvmmanager.p065ai.connector.ConnectorSource
    public void request(Context context, AIDelegate.REQ_TYPE reqType, AIDelegate.RequestContent mutableContent, AIDelegate.Callback callback) {
        LogFilter.m8460i(TAG, "@request");
        if (reqType == AIDelegate.REQ_TYPE.REQ_TYPE_EDIT_IMG) {
            runEditImage(context, (EditImageRequestContent) mutableContent, callback);
            return;
        }
        LogFilter.m8460i(TAG, "@request, not supported request type " + reqType);
    }

    @Override // com.samsung.android.lvmmanager.p065ai.connector.ConnectorSourceBase
    public void runEditImage(Context context, EditImageRequestContent mutableContent, AIDelegate.Callback callback) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LVMInterface lVMInterface = new LVMInterface();
        lVMInterface.f39106a = 0L;
        this.sribMidasInterface = lVMInterface;
        LogFilter.m8460i(TAG, "@runEditImage, config path = " + this.mConfigPath);
        LVMInterface lVMInterface2 = this.sribMidasInterface;
        lVMInterface2.f39106a = lVMInterface2.initialize(1, this.mConfigPath);
        int width = mutableContent.baseImage.getWidth();
        int height = mutableContent.baseImage.getHeight();
        LVMInterface lVMInterface3 = this.sribMidasInterface;
        byte[] bArrRunInoutpaintingBuf = lVMInterface3.runInoutpaintingBuf(lVMInterface3.f39106a, LvmUtils.convertBitmapToARGB8888(mutableContent.baseImage), LvmUtils.convertBitmapToAlpha8(mutableContent.maskImage), height, width, 0);
        LVMInterface lVMInterface4 = this.sribMidasInterface;
        lVMInterface4.release(lVMInterface4.f39106a);
        lVMInterface4.f39106a = 0L;
        if (this.mIsCanceled) {
            LogFilter.m8460i(TAG, "@request, request canceled");
            return;
        }
        if (bArrRunInoutpaintingBuf == null) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "null buffer is returned", "");
            return;
        }
        LogFilter.m8460i(TAG, "successfully doing onDevice in/outPainting");
        Bitmap bitmap = getBitmap(bArrRunInoutpaintingBuf, width, height);
        if (bitmap == null) {
            Utils.safeRecycle(bitmap);
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "output bitmap is null", "");
            return;
        }
        Locale locale = Locale.US;
        LogFilter.m8460i(TAG, "lvm onDevice processing time : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        ArrayList<String> arrayList = new ArrayList();
        String strConvertBitmapToBase64 = Utils.convertBitmapToBase64(bitmap);
        Utils.safeRecycle(bitmap);
        if (StringUtil.isNullOrEmpty(strConvertBitmapToBase64)) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "base64 is null", "");
            return;
        }
        arrayList.add(strConvertBitmapToBase64);
        ArrayList<ImageResponse> arrayList2 = new ArrayList<>();
        for (String str : arrayList) {
            ImageResponse imageResponse = new ImageResponse();
            imageResponse.setBase(new ImageTypeBase64(str));
            arrayList2.add(imageResponse);
        }
        ResponseSender responseStrategy = getResponseStrategy(mutableContent.responseImageType);
        if (responseStrategy == null) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "unknown or null response image type", "");
        } else {
            responseStrategy.sendBase64(arrayList2, callback, jCurrentTimeMillis);
        }
    }

    @Override // com.samsung.android.lvmmanager.p065ai.connector.ConnectorSourceBase
    public void runSketchGuidedEditing(Context context, SketchGuidedEditingRequestContent mutableContent, String description, AIDelegate.Callback callback) {
        LogFilter.m8460i(TAG, "@runAIDrawing");
        LogFilter.m8459e(TAG, "@runAIDrawing, not supported yet");
        Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_UNKNOWN, "not supported method. runAIDrawing", "");
    }

    public void setConfigPath(String path) {
        this.mConfigPath = path;
    }

    @Override // com.samsung.android.lvmmanager.p065ai.connector.ConnectorSource
    public void setTimeoutTime(int ms2) {
        LogFilter.m8460i(TAG, "@setTimeoutTime, not supported method");
    }
}
