package com.samsung.android.lvmmanager.p065ai.direct;

import android.content.Context;
import android.os.Handler;
import com.google.protobuf.ByteString;
import com.google.protobuf.C1897m;
import com.google.protobuf.C1909n;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeAbs;
import com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeBase64;
import com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeBuilder;
import com.samsung.android.lvmmanager.p065ai.direct.scs.ImageTypeByteString;
import com.samsung.android.lvmmanager.p065ai.error.ErrorLookup;
import com.samsung.android.lvmmanager.p065ai.response.ImageResponse;
import com.samsung.android.lvmmanager.p065ai.response.ResponseSender;
import com.samsung.android.lvmmanager.p065ai.type.ClientInfo;
import com.samsung.android.lvmmanager.p065ai.type.EditImageRequestContent;
import com.samsung.android.lvmmanager.utils.GrpcUtils;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.StringUtil;
import com.samsung.android.lvmmanager.utils.Utils;
import com.samsung.android.lvmmanager.utils.logger.LogCanceledTime;
import com.samsung.android.lvmmanager.utils.logger.LogLvmToServerTime;
import com.samsung.android.lvmmanager.utils.logger.LogNetworkLatency;
import com.samsung.android.lvmmanager.utils.logger.LogServerExecutionDuration;
import com.samsung.android.lvmmanager.utils.logger.LogServerLog;
import com.samsung.android.lvmmanager.utils.logger.Logger;
import com.samsung.scs.vision.DataResponse;
import com.samsung.scs.vision.Image;
import com.samsung.scs.vision.ScsVisionGrpc$ScsVisionStub;
import com.samsung.scs.vision.ScsVisionRequest;
import com.samsung.scs.vision.ScsVisionResponse;
import io.grpc.ManagedChannel;
import io.grpc.Metadata;
import io.grpc.stub.StreamObserver;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import p008a7.RunnableC0127e;
import p257k3.AbstractC6317a;
import p403qr.AbstractC8608a1;
import p403qr.C8633i;
import p403qr.C8676w0;
import p403qr.C8677w1;

/* JADX INFO: loaded from: classes.dex */
public abstract class RpcObserverBase {
    protected boolean mIsCanceled;
    protected StreamObserver mObserver;
    protected volatile boolean mServerResponseTimeout;
    private final String TAG = "RpcObserverBase";
    protected final Object mLock = new Object();

    public enum NOTIFY {
        TIMEOUT
    }

    public RpcObserverBase() {
        this.mServerResponseTimeout = false;
        this.mIsCanceled = false;
        this.mServerResponseTimeout = false;
        this.mIsCanceled = false;
    }

    private void addServerLog(AIDelegate.RequestContent content, boolean isCanceled) {
        LogServerLog logServerLog;
        if (isCanceled) {
            Logger.getInstance().put(content.logId, new LogCanceledTime().setParams(Long.valueOf(System.currentTimeMillis())));
        }
        Logger.Log log = Logger.getInstance().getLog(content.logId);
        if (log == null || (logServerLog = (LogServerLog) log.getLogItem("LogServerLog")) == null) {
            return;
        }
        Logger.getInstance().put(content.logId, new LogServerExecutionDuration().setParams(Long.valueOf(logServerLog.getServerExecutionDuration())));
        LogLvmToServerTime logLvmToServerTime = (LogLvmToServerTime) log.getLogItem("LogLvmToServerTime");
        if (logLvmToServerTime == null) {
            return;
        }
        LogServerLog.NetworkLatency networkLatency = logServerLog.getNetworkLatency(System.currentTimeMillis(), logLvmToServerTime.getToServerTimeRaw());
        Logger.getInstance().put(content.logId, new LogNetworkLatency().setParams(Long.valueOf(networkLatency.networkLatency), Long.valueOf(networkLatency.uploadDuration), Long.valueOf(networkLatency.downloadDuration)));
    }

    private String getErrorCode(Throwable t5) {
        String str = "";
        if (t5 == null) {
            LogFilter.m8459e("RpcObserverBase", "@getErrorCode, throwable is null");
            return "";
        }
        try {
            Metadata metadata = ((C8677w1) t5).f36481b;
            if (metadata == null) {
                LogFilter.m8459e("RpcObserverBase", "@getErrorCode, trailers are null");
                return "";
            }
            C8633i c8633i = Metadata.f25846e;
            BitSet bitSet = AbstractC8608a1.f36298d;
            String str2 = (String) metadata.m13226c(new C8676w0("error-code", c8633i));
            try {
                LogFilter.m8460i("RpcObserverBase", "@getErrorCode, error code " + str2);
                return str2;
            } catch (Exception e2) {
                e = e2;
                str = str2;
                LogFilter.m8459e("RpcObserverBase", "@getErrorCode, error parsing failed");
                LogFilter.m8459e("RpcObserverBase", "@getErrorCode, " + e.getMessage());
                return str;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    private String getErrorMessage(Throwable t5) {
        String str = "";
        if (t5 == null) {
            LogFilter.m8459e("RpcObserverBase", "@getErrorMessage, throwable is null");
            return "";
        }
        try {
            Metadata metadata = ((C8677w1) t5).f36481b;
            if (metadata == null) {
                LogFilter.m8459e("RpcObserverBase", "@getErrorMessage, trailers are null");
                return "";
            }
            C8633i c8633i = Metadata.f25846e;
            BitSet bitSet = AbstractC8608a1.f36298d;
            String str2 = (String) metadata.m13226c(new C8676w0("error-message", c8633i));
            try {
                LogFilter.m8460i("RpcObserverBase", "@getErrorMessage, error msg " + str2);
                return str2;
            } catch (Exception e2) {
                e = e2;
                str = str2;
                LogFilter.m8459e("RpcObserverBase", "@getErrorMessage, error parsing failed");
                LogFilter.m8459e("RpcObserverBase", "@getErrorMessage, " + e.getMessage());
                return str;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    private boolean isUnknownHostException(Throwable t5) {
        if (t5 == null) {
            LogFilter.m8459e("RpcObserverBase", "@isUnknownHostException, throwable is null");
            return false;
        }
        try {
            Throwable cause = ((C8677w1) t5).getCause();
            if (cause == null) {
                LogFilter.m8459e("RpcObserverBase", "@isUnknownHostException, cause is null");
                return false;
            }
            while (cause != null) {
                LogFilter.m8460i("RpcObserverBase", "@isUnknownHostException, next root");
                if (cause instanceof UnknownHostException) {
                    LogFilter.m8459e("RpcObserverBase", "@isUnknownHostException, instance of UnknownHostException");
                    return true;
                }
                cause = cause.getCause();
            }
            LogFilter.m8459e("RpcObserverBase", "@isUnknownHostException, not UnknownHostException");
            return false;
        } catch (Exception e2) {
            LogFilter.m8459e("RpcObserverBase", "@isUnknownHostException, " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$chunkBase64$1(Integer num) {
        return new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$chunkByteString$2(Integer num) {
        return new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetAndRefreshEndpoint$0(Context context, ClientInfo clientInfo) {
        LogFilter.m8460i("RpcObserverBase", "@resetAndRefreshEndpoint, thread start");
        SCSConfiguration.getInstance().updateEndpoint(context, clientInfo);
    }

    private String processCompleteImageBase64(Map<Integer, Map<Integer, String>> imgChunkMaps, int imgNumber, int chunkTot) {
        Map<Integer, String> map = imgChunkMaps.get(Integer.valueOf(imgNumber));
        if (map == null) {
            LogFilter.m8459e("RpcObserverBase", "@processCompleteImage, chunk is null " + imgNumber);
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 1; i11 <= chunkTot; i11++) {
            sb2.append(map.get(Integer.valueOf(i11)));
        }
        String string = sb2.toString();
        imgChunkMaps.remove(Integer.valueOf(imgNumber));
        return string;
    }

    private ByteString processCompleteImageByteString(Map<Integer, Map<Integer, ByteString>> imgChunkMaps, int imgNumber, int chunkTot) {
        int size;
        ByteString byteStringM3829f;
        Map<Integer, ByteString> map = imgChunkMaps.get(Integer.valueOf(imgNumber));
        if (map == null) {
            LogFilter.m8459e("RpcObserverBase", "@processCompleteImage, chunk is null " + imgNumber);
            return null;
        }
        C1897m c1897m = ByteString.f7388b;
        C1909n c1909n = new C1909n();
        for (int i11 = 1; i11 <= chunkTot; i11++) {
            ByteString byteString = map.get(Integer.valueOf(i11));
            if (byteString != null) {
                try {
                    byteString.mo3837E(c1909n);
                } catch (IOException e2) {
                    LogFilter.m8459e("RpcObserverBase", e2.getMessage());
                    return null;
                }
            }
        }
        synchronized (c1909n) {
            c1909n.m4318d();
            ArrayList arrayList = c1909n.f7825b;
            C1897m c1897m2 = ByteString.f7388b;
            if (arrayList == null) {
                Iterator it = arrayList.iterator();
                size = 0;
                while (it.hasNext()) {
                    it.next();
                    size++;
                }
            } else {
                size = arrayList.size();
            }
            byteStringM3829f = size == 0 ? ByteString.f7388b : ByteString.m3829f(size, arrayList.iterator());
        }
        imgChunkMaps.remove(Integer.valueOf(imgNumber));
        return byteStringM3829f;
    }

    private void resetAndRefreshEndpoint(Context context, ClientInfo clientInfo) {
        LogFilter.m8460i("RpcObserverBase", "@resetAndRefreshEndpoint");
        SCSConfiguration.getInstance().resetEndPointSharedPrefs(context);
        new Thread(new RunnableC0127e(this, context, clientInfo, 5)).start();
    }

    private <T> void resetChunkState(Map<Integer, Map<Integer, T>> map) {
        LogFilter.m8460i("RpcObserverBase", "@resetChunkState");
        if (map != null) {
            map.clear();
        }
    }

    private void verifyConsecutiveFailure(Context context, boolean UseFailOverConsecutiveFailure, ClientInfo clientInfo) {
        if (!UseFailOverConsecutiveFailure) {
            LogFilter.m8460i("RpcObserverBase", "fail-over for consecutive failure is not enabled");
            return;
        }
        LogFilter.m8460i("RpcObserverBase", "@verifyConsecutiveFailure, increase failure cnt");
        SCSConfiguration.getInstance().increaseFailureCounter();
        if (SCSConfiguration.getInstance().isOverFailureCountLimit()) {
            LogFilter.m8460i("RpcObserverBase", "@verifyConsecutiveFailure, over thr and refresh the endpoint");
            SCSConfiguration.getInstance().resetFailureCounter();
            resetAndRefreshEndpoint(context, clientInfo);
        }
    }

    public abstract void cancel();

    public void chunkBase64(Map<Integer, Map<Integer, String>> imgChunkMaps, DataResponse dataResponse, ArrayList<ImageResponse> resultResponses) {
        Image imageM10011S;
        Image imageM10012T = dataResponse.m10012T();
        if (dataResponse.m10015W()) {
            LogFilter.m8460i("RpcObserverBase", "@chunkBase64, has patching mask image");
            imageM10011S = dataResponse.m10011S();
        } else {
            imageM10011S = null;
        }
        Image image = imageM10011S;
        chunkBase64(imgChunkMaps, imageM10012T.m10018S(), dataResponse.f18785s, imageM10012T.f18793s, imageM10012T.f18788H, image, resultResponses);
    }

    public void chunkByteString(Map<Integer, Map<Integer, ByteString>> imgChunkMaps, DataResponse dataResponse, ArrayList<ImageResponse> resultResponses) {
        Image imageM10011S;
        Image imageM10012T = dataResponse.m10012T();
        if (dataResponse.m10015W()) {
            LogFilter.m8460i("RpcObserverBase", "@chunkByteString, has patching mask image");
            imageM10011S = dataResponse.m10011S();
        } else {
            imageM10011S = null;
        }
        Image image = imageM10011S;
        chunkByteString(imgChunkMaps, imageM10012T.m10017R(), dataResponse.f18785s, imageM10012T.f18793s, imageM10012T.f18788H, image, resultResponses);
    }

    public boolean isCanceled() {
        return this.mIsCanceled;
    }

    public abstract void notify(NOTIFY notify);

    public void onCompleteDelegate(Runnable timeoutRunnable, AIDelegate.Callback callback, ManagedChannel channel, ArrayList<ImageResponse> resultResponses, Handler timeoutHandler, EditImageRequestContent content, boolean isCanceled, boolean serverResponseTimeout, Map<Integer, Map<Integer, String>> b64ChunkMap, Map<Integer, Map<Integer, ByteString>> byteStringChunksMap, long ms2, ResponseSender sender, SCSAccessServer.REQUEST_DATA_TYPE requestDataType) {
        LogFilter.m8460i("RpcObserverBase", "@onCompleteDelegate");
        if (timeoutRunnable != null) {
            LogFilter.m8460i("RpcObserverBase", "timeout runnable is removed");
            timeoutHandler.removeCallbacks(timeoutRunnable);
        }
        addServerLog(content, isCanceled);
        resetChunkState(b64ChunkMap);
        resetChunkState(byteStringChunksMap);
        SCSConfiguration.getInstance().resetFailureCounter();
        GrpcUtils.shutDown(channel);
        if (isCanceled) {
            LogFilter.m8460i("RpcObserverBase", "@onComplete, request canceled");
            callback.onResponse(AIDelegate.Callback.RESULT_CODE.CANCEL, null);
            return;
        }
        if (serverResponseTimeout) {
            LogFilter.m8460i("RpcObserverBase", "@onComplete, request timeout. already send callback");
            callback.onResponse(AIDelegate.Callback.RESULT_CODE.TIMEOUT, null);
            return;
        }
        if (requestDataType == SCSAccessServer.REQUEST_DATA_TYPE.BASE64) {
            if (resultResponses == null || resultResponses.isEmpty()) {
                Utils.sendErrorCallback("RpcObserverBase", callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "result b64 array is null or empty", "");
                return;
            }
            LogFilter.m8460i("RpcObserverBase", "@onCompleted, response img type " + content.responseImageType);
            if (sender == null) {
                Utils.sendErrorCallback("RpcObserverBase", callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "unknown or null response image type", "");
                return;
            } else {
                sender.sendBase64(resultResponses, callback, ms2);
                return;
            }
        }
        if (requestDataType == SCSAccessServer.REQUEST_DATA_TYPE.BYTE_STRING) {
            if (resultResponses == null || resultResponses.isEmpty()) {
                Utils.sendErrorCallback("RpcObserverBase", callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "result byte string array is null or empty", "");
                return;
            }
            LogFilter.m8460i("RpcObserverBase", "@onCompleted, response img type " + content.responseImageType);
            if (sender == null) {
                Utils.sendErrorCallback("RpcObserverBase", callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "unknown or null response image type", "");
            } else {
                sender.sendByteString(resultResponses, callback, ms2);
            }
        }
    }

    public void onErrorDelegate(Throwable t5, Context context, Runnable timeoutRunnable, AIDelegate.Callback callback, ManagedChannel ch2, Handler timeoutHandler, boolean isCanceled, boolean serverResponseTimeout, Map<Integer, Map<Integer, String>> b64ChunksMap, Map<Integer, Map<Integer, ByteString>> byteStringChunksMap, boolean useFailOver, ClientInfo clientInfo, EditImageRequestContent content) {
        LogFilter.m8461w("RpcObserverBase", "@onErrorDelegate");
        if (timeoutRunnable != null) {
            LogFilter.m8460i("RpcObserverBase", "timeout runnable is removed");
            timeoutHandler.removeCallbacks(timeoutRunnable);
        }
        addServerLog(content, isCanceled);
        resetChunkState(b64ChunksMap);
        resetChunkState(byteStringChunksMap);
        GrpcUtils.shutDown(ch2);
        if (isCanceled) {
            LogFilter.m8460i("RpcObserverBase", "@onErrorDelegate, request canceled. send cancel instead of error");
            callback.onResponse(AIDelegate.Callback.RESULT_CODE.CANCEL, null);
            return;
        }
        if (serverResponseTimeout) {
            if (isCanceled) {
                LogFilter.m8460i("RpcObserverBase", "@timeoutRunnable, timeout but already canceled");
                callback.onResponse(AIDelegate.Callback.RESULT_CODE.TIMEOUT, null);
                return;
            } else {
                verifyConsecutiveFailure(context, useFailOver, clientInfo);
                LogFilter.m8460i("RpcObserverBase", "@onError, request timeout");
                Utils.sendErrorCallback("RpcObserverBase", callback, AIDelegate.ERROR_TYPE.ERROR_TIMEOUT, "timeout", "");
                return;
            }
        }
        if (isUnknownHostException(t5)) {
            resetAndRefreshEndpoint(context, clientInfo);
            LogFilter.m8460i("RpcObserverBase", "updated edp is " + SCSConfiguration.getInstance().getServerTarget());
            Utils.sendErrorCallback("RpcObserverBase", callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "invalid endpoint " + t5.getMessage() + " " + SCSConfiguration.getInstance().getServerTarget(), "");
            return;
        }
        String errorCode = getErrorCode(t5);
        String errorMessage = getErrorMessage(t5);
        if (StringUtil.isNullOrEmpty(errorMessage)) {
            errorMessage = t5.getMessage();
        }
        AIDelegate.ERROR_TYPE error_typeLookup = ErrorLookup.lookup(errorCode);
        if (error_typeLookup.isFailureVerifiable()) {
            LogFilter.m8460i("RpcObserverBase", "@onError, verifiable error type " + error_typeLookup);
            verifyConsecutiveFailure(context, useFailOver, clientInfo);
        }
        Utils.sendErrorCallback("RpcObserverBase", callback, error_typeLookup, errorMessage, errorCode);
    }

    public void onNextDelegate(ScsVisionResponse value, Map<Integer, Map<Integer, String>> b64ChunksMap, Map<Integer, Map<Integer, ByteString>> byteStringChunksMap, ArrayList<ImageResponse> resultResponses, SCSAccessServer.REQUEST_DATA_TYPE requestDataType, EditImageRequestContent mutableContent) {
        LogFilter.m8460i("RpcObserverBase", "@onNextDelegate");
        DataResponse dataResponseM10032R = value.m10032R();
        Logger.getInstance().put(mutableContent.logId, new LogServerLog().setParams((String) Optional.ofNullable(dataResponseM10032R).map(new C2824b(1)).orElse("")));
        if (dataResponseM10032R == null) {
            LogFilter.m8459e("RpcObserverBase", "@onNext, response is null");
            return;
        }
        Image imageM10012T = dataResponseM10032R.m10012T();
        if (imageM10012T == null) {
            LogFilter.m8459e("RpcObserverBase", "@onNext, response Image is null");
            return;
        }
        String strM10010R = dataResponseM10032R.m10010R();
        if (!StringUtil.isNullOrEmpty(strM10010R)) {
            LogFilter.m8460i("RpcObserverBase", "@onNext.debugLog, ".concat(strM10010R));
        }
        int i11 = imageM10012T.f18791e;
        LogFilter.m8460i("RpcObserverBase", "@onNext, has b64 / byteString? " + (i11 == 1) + " / " + (i11 == 4));
        if (requestDataType == SCSAccessServer.REQUEST_DATA_TYPE.BASE64) {
            if (StringUtil.isNullOrEmpty(imageM10012T.m10018S())) {
                LogFilter.m8459e("RpcObserverBase", "@onNext, response b64 is null");
                return;
            } else {
                chunkBase64(b64ChunksMap, dataResponseM10032R, resultResponses);
                return;
            }
        }
        if (requestDataType == SCSAccessServer.REQUEST_DATA_TYPE.BYTE_STRING) {
            if (StringUtil.isNullOrEmpty(imageM10012T.m10017R())) {
                LogFilter.m8459e("RpcObserverBase", "@onNext, response byteString is null");
            } else {
                chunkByteString(byteStringChunksMap, dataResponseM10032R, resultResponses);
            }
        }
    }

    public abstract void request(ScsVisionRequest request, Context context, Runnable timeoutRunnable, AIDelegate.Callback callback, ManagedChannel ch2, Handler timeoutHandler, ScsVisionGrpc$ScsVisionStub clientSide, long requestMs, EditImageRequestContent mutableContent, ClientInfo clientInfo, boolean useFailOver, ResponseSender sender, SCSAccessServer.REQUEST_DATA_TYPE requestDataType);

    public void chunkBase64(Map<Integer, Map<Integer, String>> imgChunkMaps, String b64Chunk, int imgNumber, int chunkIdx, int chunkTot, Image refinedMask, ArrayList<ImageResponse> resultResponses) {
        Locale locale = Locale.US;
        LogFilter.m8460i("RpcObserverBase", AbstractC6317a.m14167k("chunk ", " / ", " ", chunkIdx, chunkTot));
        if (StringUtil.isNullOrEmpty(b64Chunk)) {
            LogFilter.m8459e("RpcObserverBase", "@chunking, input chunk is null or empty");
            return;
        }
        imgChunkMaps.computeIfAbsent(Integer.valueOf(imgNumber), new C2824b(0)).put(Integer.valueOf(chunkIdx), b64Chunk);
        if (imgChunkMaps.get(Integer.valueOf(imgNumber)).size() == chunkTot) {
            LogFilter.m8460i("RpcObserverBase", "@chunking, try to make a full img");
            String strProcessCompleteImageBase64 = processCompleteImageBase64(imgChunkMaps, imgNumber, chunkTot);
            if (StringUtil.isNullOrEmpty(strProcessCompleteImageBase64)) {
                LogFilter.m8459e("RpcObserverBase", "@chunking, img " + imgNumber + "'s full image is null or empty");
                return;
            }
            LogFilter.m8460i("RpcObserverBase", "@chunking, full b64 is stored " + strProcessCompleteImageBase64.length());
            ImageResponse imageResponse = new ImageResponse();
            imageResponse.setBase(new ImageTypeBase64(strProcessCompleteImageBase64));
            if (refinedMask != null) {
                LogFilter.m8458d("RpcObserverBase", "@chunking, refined mask is added");
                imageResponse.setMask((ImageTypeAbs) ImageTypeBuilder.build(refinedMask, SCSAccessServer.REQUEST_DATA_TYPE.BASE64));
            }
            resultResponses.add(imageResponse);
        }
    }

    public void chunkByteString(Map<Integer, Map<Integer, ByteString>> imgChunkMaps, ByteString byteStringChunk, int imgNumber, int chunkIdx, int chunkTot, Image refinedMask, ArrayList<ImageResponse> resultResponses) {
        Locale locale = Locale.US;
        LogFilter.m8460i("RpcObserverBase", AbstractC6317a.m14167k("chunk ", " / ", " ", chunkIdx, chunkTot));
        if (StringUtil.isNullOrEmpty(byteStringChunk)) {
            LogFilter.m8459e("RpcObserverBase", "@chunking, input chunk is null or empty");
            return;
        }
        imgChunkMaps.computeIfAbsent(Integer.valueOf(imgNumber), new C2824b(2)).put(Integer.valueOf(chunkIdx), byteStringChunk);
        if (imgChunkMaps.get(Integer.valueOf(imgNumber)).size() == chunkTot) {
            LogFilter.m8460i("RpcObserverBase", "@chunking, try to make a full img");
            ByteString byteStringProcessCompleteImageByteString = processCompleteImageByteString(imgChunkMaps, imgNumber, chunkTot);
            if (StringUtil.isNullOrEmpty(byteStringProcessCompleteImageByteString)) {
                LogFilter.m8459e("RpcObserverBase", "@chunking, img " + imgNumber + "'s full image is null or empty");
                return;
            }
            LogFilter.m8460i("RpcObserverBase", "@chunking, full byte string is stored " + byteStringProcessCompleteImageByteString.size());
            ImageResponse imageResponse = new ImageResponse();
            imageResponse.setBase(new ImageTypeByteString(byteStringProcessCompleteImageByteString));
            if (refinedMask != null) {
                LogFilter.m8458d("RpcObserverBase", "@chunking, refined mask is added");
                imageResponse.setMask((ImageTypeAbs) ImageTypeBuilder.build(refinedMask, SCSAccessServer.REQUEST_DATA_TYPE.BYTE_STRING));
            }
            resultResponses.add(imageResponse);
        }
    }
}
