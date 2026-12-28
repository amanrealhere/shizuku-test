package com.samsung.android.lvmmanager.p065ai.response;

import com.google.protobuf.ByteString;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeBase64;
import com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeByteString;
import com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeInterface;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.StringUtil;
import com.samsung.android.lvmmanager.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class ByteArrayJpegEncodedSender extends ResponseSenderBase {
    private static final String TAG = "LVM_ByteArrayJpegEncodedSender";

    private ArrayList<String> convertBase64ArrayFromBase64(ArrayList<ImageResponse> imageResponses) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (ImageResponse imageResponse : imageResponses) {
            if (imageResponse.getBase() != null && imageResponse.getBase().getRaw() != null) {
                arrayList.add((String) imageResponse.getBase().getRaw());
            }
        }
        return arrayList;
    }

    private ArrayList<ByteString> convertByteStringArrayFromBytes(ArrayList<ImageResponse> imageResponses) {
        ArrayList<ByteString> arrayList = new ArrayList<>();
        for (ImageResponse imageResponse : imageResponses) {
            if (imageResponse.getBase() != null && imageResponse.getBase().getRaw() != null) {
                arrayList.add((ByteString) imageResponse.getBase().getRaw());
            }
        }
        return arrayList;
    }

    private ArrayList<ByteString> convertByteStrings(ArrayList<ImageTypeInterface> images) {
        ArrayList<ByteString> arrayList = new ArrayList<>();
        Iterator<ImageTypeInterface> it = images.iterator();
        while (it.hasNext()) {
            arrayList.add((ByteString) it.next().getRaw());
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

    private ArrayList<ImageTypeInterface> convertImageTypeArrayFromBytes(ArrayList<ImageResponse> imageResponses) {
        ArrayList<ImageTypeInterface> arrayList = new ArrayList<>();
        for (ImageResponse imageResponse : imageResponses) {
            if (imageResponse.getMask() != null && imageResponse.getMask().getRaw() != null) {
                arrayList.add(new ImageTypeByteString((ByteString) imageResponse.getMask().getRaw()));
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

    private byte[][] extractAndRemoveBytesArrayFromBase64Result(int resultNoneNullCnt, ArrayList<String> resultArray) {
        byte[][] bArr = new byte[resultNoneNullCnt][];
        Iterator<String> it = resultArray.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            String next = it.next();
            if (StringUtil.isNullOrEmpty(next)) {
                LogFilter.m8460i(TAG, "@extractAndRemoveBytesArrayFromResult, result is null");
            } else {
                byte[] bArrDecodeBase64ToByteArray = Utils.decodeBase64ToByteArray(next);
                bArr[i11] = bArrDecodeBase64ToByteArray;
                if (bArrDecodeBase64ToByteArray == null) {
                    LogFilter.m8460i(TAG, "@extractAndRemoveBytesArrayFromResult, decode is failed. skip the storing and move on to the next");
                } else {
                    i11++;
                    it.remove();
                }
            }
        }
        resultArray.clear();
        printResponseBytes(bArr);
        LogFilter.m8460i(TAG, "@extractAndRemoveBytesArrayFromResult, result length is " + i11);
        return bArr;
    }

    private byte[][] extractAndRemoveBytesArrayFromByteStringResult(int resultNoneNullCnt, ArrayList<ByteString> resultArray) {
        byte[][] bArr = new byte[resultNoneNullCnt][];
        Iterator<ByteString> it = resultArray.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            ByteString next = it.next();
            if (StringUtil.isNullOrEmpty(next)) {
                LogFilter.m8460i(TAG, "@extractAndRemoveBytesArrayFromResult, result is null");
            } else {
                byte[] bArrDecodeByteStringToByteArray = Utils.decodeByteStringToByteArray(next);
                bArr[i11] = bArrDecodeByteStringToByteArray;
                if (bArrDecodeByteStringToByteArray == null) {
                    LogFilter.m8460i(TAG, "@extractAndRemoveBytesArrayFromResult, decode is failed. skip the storing and move on to the next");
                } else {
                    i11++;
                    it.remove();
                }
            }
        }
        resultArray.clear();
        printResponseBytes(bArr);
        LogFilter.m8460i(TAG, "@extractAndRemoveBytesArrayFromByteStringResult, result length is " + i11);
        return bArr;
    }

    private void printResponseBytes(byte[][] bytesArray) {
        LogFilter.m8460i(TAG, "@printResponseBytes, Output image count: " + bytesArray.length);
        int length = 0;
        for (int i11 = 0; i11 < bytesArray.length; i11++) {
            byte[] bArr = bytesArray[i11];
            if (bArr != null) {
                length += bArr.length;
                StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "@printResponseBytes, image[", "] jpeg size: ");
                sbM19444j.append(bytesArray[i11].length);
                sbM19444j.append(" bytes");
                LogFilter.m8460i(TAG, sbM19444j.toString());
            }
        }
        LogFilter.m8460i(TAG, "@printResponseBytes, total bytes: " + length);
    }

    @Override // com.samsung.android.lvmmanager.p065ai.response.ResponseSender
    public void sendBase64(ArrayList<ImageResponse> imageResponses, AIDelegate.Callback callback, long ms2) {
        byte[][] bArrExtractAndRemoveBytesArrayFromBase64Result;
        LogFilter.m8460i(TAG, "@sendBase64");
        ArrayList<String> arrayListConvertBase64ArrayFromBase64 = convertBase64ArrayFromBase64(imageResponses);
        ArrayList<ImageTypeInterface> arrayListConvertImageTypeArrayFromBase64 = convertImageTypeArrayFromBase64(imageResponses);
        int base64ResultNoneNullCnt = getBase64ResultNoneNullCnt(arrayListConvertBase64ArrayFromBase64);
        if (base64ResultNoneNullCnt == 0) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "result bytes array is empty", "");
            return;
        }
        byte[][] bArrExtractAndRemoveBytesArrayFromBase64Result2 = extractAndRemoveBytesArrayFromBase64Result(base64ResultNoneNullCnt, arrayListConvertBase64ArrayFromBase64);
        if (bArrExtractAndRemoveBytesArrayFromBase64Result2 == null) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "result bytes array is null", "");
            return;
        }
        if (bArrExtractAndRemoveBytesArrayFromBase64Result2.length == 0) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "result bytes array is empty", "");
            return;
        }
        ArrayList<String> arrayListConvertStrings = convertStrings(arrayListConvertImageTypeArrayFromBase64);
        if (getBase64ResultNoneNullCnt(arrayListConvertStrings) > 0) {
            bArrExtractAndRemoveBytesArrayFromBase64Result = extractAndRemoveBytesArrayFromBase64Result(base64ResultNoneNullCnt, arrayListConvertStrings);
            if (bArrExtractAndRemoveBytesArrayFromBase64Result == null || bArrExtractAndRemoveBytesArrayFromBase64Result.length == 0) {
                LogFilter.m8460i(TAG, "@sendBase64, refined masks are null");
            } else {
                LogFilter.m8460i(TAG, "@sendBase64, refined masks length " + bArrExtractAndRemoveBytesArrayFromBase64Result.length);
            }
        } else {
            bArrExtractAndRemoveBytesArrayFromBase64Result = null;
        }
        AIDelegate.ResponseResult responseResult = new AIDelegate.ResponseResult();
        responseResult.isError = false;
        responseResult.errorMessage = null;
        responseResult.responseImageType = AIDelegate.RESPONSE_IMAGE_TYPE.BYTE_ARRAY_JPEG_ENCODED;
        responseResult.bytesImages = bArrExtractAndRemoveBytesArrayFromBase64Result2;
        responseResult.bytesRefinedMasks = bArrExtractAndRemoveBytesArrayFromBase64Result;
        Locale locale = Locale.US;
        LogFilter.m8460i(TAG, "scs access sever processing time : " + (System.currentTimeMillis() - ms2) + " ms");
        callback.onResponse(AIDelegate.Callback.RESULT_CODE.DONE, responseResult);
    }

    @Override // com.samsung.android.lvmmanager.p065ai.response.ResponseSender
    public void sendByteString(ArrayList<ImageResponse> imageResponses, AIDelegate.Callback callback, long ms2) {
        byte[][] bArrExtractAndRemoveBytesArrayFromByteStringResult;
        LogFilter.m8460i(TAG, "@sendByteString");
        ArrayList<ByteString> arrayListConvertByteStringArrayFromBytes = convertByteStringArrayFromBytes(imageResponses);
        ArrayList<ImageTypeInterface> arrayListConvertImageTypeArrayFromBytes = convertImageTypeArrayFromBytes(imageResponses);
        int byteStringResultNoneNullCnt = getByteStringResultNoneNullCnt(arrayListConvertByteStringArrayFromBytes);
        if (byteStringResultNoneNullCnt == 0) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "result byte string array is empty", "");
            return;
        }
        byte[][] bArrExtractAndRemoveBytesArrayFromByteStringResult2 = extractAndRemoveBytesArrayFromByteStringResult(byteStringResultNoneNullCnt, arrayListConvertByteStringArrayFromBytes);
        if (bArrExtractAndRemoveBytesArrayFromByteStringResult2 == null) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "result bytes array is null", "");
            return;
        }
        if (bArrExtractAndRemoveBytesArrayFromByteStringResult2.length == 0) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "result bytes array is empty", "");
            return;
        }
        ArrayList<ByteString> arrayListConvertByteStrings = convertByteStrings(arrayListConvertImageTypeArrayFromBytes);
        if (getByteStringResultNoneNullCnt(arrayListConvertByteStrings) > 0) {
            bArrExtractAndRemoveBytesArrayFromByteStringResult = extractAndRemoveBytesArrayFromByteStringResult(byteStringResultNoneNullCnt, arrayListConvertByteStrings);
            if (bArrExtractAndRemoveBytesArrayFromByteStringResult == null || bArrExtractAndRemoveBytesArrayFromByteStringResult.length == 0) {
                LogFilter.m8460i(TAG, "@sendByteString, refined masks are null");
            } else {
                LogFilter.m8460i(TAG, "@sendByteString, refined masks length " + bArrExtractAndRemoveBytesArrayFromByteStringResult.length);
            }
        } else {
            bArrExtractAndRemoveBytesArrayFromByteStringResult = null;
        }
        AIDelegate.ResponseResult responseResult = new AIDelegate.ResponseResult();
        responseResult.isError = false;
        responseResult.errorMessage = null;
        responseResult.responseImageType = AIDelegate.RESPONSE_IMAGE_TYPE.BYTE_ARRAY_JPEG_ENCODED;
        responseResult.bytesImages = bArrExtractAndRemoveBytesArrayFromByteStringResult2;
        responseResult.bytesRefinedMasks = bArrExtractAndRemoveBytesArrayFromByteStringResult;
        Locale locale = Locale.US;
        LogFilter.m8460i(TAG, "scs access sever processing time : " + (System.currentTimeMillis() - ms2) + " ms");
        callback.onResponse(AIDelegate.Callback.RESULT_CODE.DONE, responseResult);
    }

    @Override // com.samsung.android.lvmmanager.p065ai.response.ResponseSender
    public void sendString(ArrayList<String> resultArray, AIDelegate.Callback callback, long ms2) {
        LogFilter.m8459e(TAG, "@sendString, not supported");
        Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "sendString not supported", "");
    }
}
