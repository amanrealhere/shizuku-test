package com.samsung.android.lvmmanager.p065ai.response;

import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeBase64;
import com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeInterface;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.StringUtil;
import com.samsung.android.lvmmanager.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class Base64Sender extends ResponseSenderBase {
    private static final String TAG = "LVM_Base64Sender";

    private ArrayList<String> convertBase64ArrayFromBase64(ArrayList<ImageResponse> imageResponses) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (ImageResponse imageResponse : imageResponses) {
            if (imageResponse.getBase() != null && imageResponse.getBase().getRaw() != null) {
                arrayList.add((String) imageResponse.getBase().getRaw());
            }
        }
        return arrayList;
    }

    private ArrayList<ImageTypeInterface> convertImageTypeArrayFromBase64(ArrayList<ImageResponse> imageResponses) {
        ArrayList<ImageTypeInterface> arrayList = new ArrayList<>();
        for (ImageResponse imageResponse : imageResponses) {
            if (imageResponse.getMask() != null && imageResponse.getMask().getRaw() != null) {
                arrayList.add(new ImageTypeBase64((String) imageResponse.getMask().getRaw()));
            }
        }
        return arrayList;
    }

    private ArrayList<String> convertStrings(ArrayList<ImageTypeInterface> images) {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<ImageTypeInterface> it = images.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next().getRaw());
        }
        return arrayList;
    }

    private String[] extractAndRemoveBase64ArrayFromResult(int resultNoneNullCnt, ArrayList<String> resultArray) {
        String[] strArr = new String[resultNoneNullCnt];
        Iterator<String> it = resultArray.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            String next = it.next();
            if (StringUtil.isNullOrEmpty(next)) {
                LogFilter.m8460i(TAG, "@extractAndRemoveBase64ArrayFromResult, result is null");
            } else {
                strArr[i11] = next;
                if (next == null) {
                    LogFilter.m8460i(TAG, "@extractAndRemoveBase64ArrayFromResult, decode is failed. skip the storing and move on to the next");
                } else {
                    i11++;
                    it.remove();
                }
            }
        }
        resultArray.clear();
        LogFilter.m8460i(TAG, "@extractAndRemoveBase64ArrayFromResult, result length is " + i11);
        return strArr;
    }

    @Override // com.samsung.android.lvmmanager.p065ai.response.ResponseSender
    public void sendBase64(ArrayList<ImageResponse> imageResponses, AIDelegate.Callback callback, long ms2) {
        String[] strArrExtractAndRemoveBase64ArrayFromResult;
        LogFilter.m8460i(TAG, "@sendBase64");
        ArrayList<String> arrayListConvertBase64ArrayFromBase64 = convertBase64ArrayFromBase64(imageResponses);
        ArrayList<ImageTypeInterface> arrayListConvertImageTypeArrayFromBase64 = convertImageTypeArrayFromBase64(imageResponses);
        int base64ResultNoneNullCnt = getBase64ResultNoneNullCnt(arrayListConvertBase64ArrayFromBase64);
        if (base64ResultNoneNullCnt == 0) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "result base64 array is empty", "");
            return;
        }
        String[] strArrExtractAndRemoveBase64ArrayFromResult2 = extractAndRemoveBase64ArrayFromResult(base64ResultNoneNullCnt, arrayListConvertBase64ArrayFromBase64);
        if (strArrExtractAndRemoveBase64ArrayFromResult2 == null) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "result base64 array is null", "");
            return;
        }
        if (strArrExtractAndRemoveBase64ArrayFromResult2.length == 0) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "result base64 array is empty", "");
            return;
        }
        ArrayList<String> arrayListConvertStrings = convertStrings(arrayListConvertImageTypeArrayFromBase64);
        if (getBase64ResultNoneNullCnt(arrayListConvertStrings) > 0) {
            strArrExtractAndRemoveBase64ArrayFromResult = extractAndRemoveBase64ArrayFromResult(base64ResultNoneNullCnt, arrayListConvertStrings);
            if (strArrExtractAndRemoveBase64ArrayFromResult == null || strArrExtractAndRemoveBase64ArrayFromResult.length == 0) {
                LogFilter.m8460i(TAG, "@sendBase64, refined masks are null");
            } else {
                LogFilter.m8460i(TAG, "@sendBase64, refined masks length " + strArrExtractAndRemoveBase64ArrayFromResult.length);
            }
        } else {
            strArrExtractAndRemoveBase64ArrayFromResult = null;
        }
        AIDelegate.ResponseResult responseResult = new AIDelegate.ResponseResult();
        responseResult.isError = false;
        responseResult.errorMessage = null;
        responseResult.responseImageType = AIDelegate.RESPONSE_IMAGE_TYPE.BASE64;
        responseResult.base64Images = strArrExtractAndRemoveBase64ArrayFromResult2;
        responseResult.base64RefinedMasks = strArrExtractAndRemoveBase64ArrayFromResult;
        Locale locale = Locale.US;
        LogFilter.m8460i(TAG, "scs access sever processing time : " + (System.currentTimeMillis() - ms2) + " ms");
        callback.onResponse(AIDelegate.Callback.RESULT_CODE.DONE, responseResult);
    }

    @Override // com.samsung.android.lvmmanager.p065ai.response.ResponseSender
    public void sendByteString(ArrayList<ImageResponse> imageResponses, AIDelegate.Callback callback, long ms2) {
        LogFilter.m8459e(TAG, "@sendByteString, not supported. run WA. proxy to b64");
        Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "byte string to base64 is not supported", "");
    }

    @Override // com.samsung.android.lvmmanager.p065ai.response.ResponseSender
    public void sendString(ArrayList<String> resultArray, AIDelegate.Callback callback, long ms2) {
        LogFilter.m8459e(TAG, "@sendString, not supported");
        Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "sendString not supported", "");
    }
}
