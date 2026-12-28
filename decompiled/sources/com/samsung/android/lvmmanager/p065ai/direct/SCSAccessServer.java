package com.samsung.android.lvmmanager.p065ai.direct;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.protobuf.C1859i9;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.p065ai.connector.ConnectorSourceBase;
import com.samsung.android.lvmmanager.p065ai.direct.scs.EditDataRequestMaker;
import com.samsung.android.lvmmanager.p065ai.direct.scs.SketchGuidedEditingRequestMaker;
import com.samsung.android.lvmmanager.p065ai.rdu.RduToken;
import com.samsung.android.lvmmanager.p065ai.rdu.RduTokenDatabase;
import com.samsung.android.lvmmanager.p065ai.rdu.RduTokenRequester;
import com.samsung.android.lvmmanager.p065ai.type.AIDrawingRequestContent;
import com.samsung.android.lvmmanager.p065ai.type.ClientInfo;
import com.samsung.android.lvmmanager.p065ai.type.EditImageRequestContent;
import com.samsung.android.lvmmanager.p065ai.type.SketchGuidedEditingRequestContent;
import com.samsung.android.lvmmanager.utils.DeviceUtils;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.StringUtil;
import com.samsung.android.lvmmanager.utils.Utils;
import com.samsung.scs.vision.ScsVisionGrpc$ScsVisionStub;
import com.samsung.scs.vision.ScsVisionRequest;
import io.grpc.ManagedChannel;
import java.util.Arrays;
import java.util.Map;
import p291ln.C6752b0;
import p291ln.C6764h0;
import p291ln.C6765i;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p560xr.AbstractC12084g;
import p560xr.EnumC12082e;
import sr.C9492j;

/* JADX INFO: loaded from: classes.dex */
public class SCSAccessServer extends ConnectorSourceBase implements SCSCommonInterface {
    private static final int REQUEST_TIMEOUT_MS_DEFAULT = 35000;
    private static final String TAG = "SCSAccessServer";
    private static final boolean USE_FAIL_OVER_CONSECUTIVE_FAILURE = true;
    private RpcObserverBase mRpcObserver;
    private Runnable mTimeoutRunnable;
    private boolean mUseFailOverConsecutiveFailure = true;
    private int mTimeoutTimeMs = REQUEST_TIMEOUT_MS_DEFAULT;
    private final Handler mTimeoutHandler = new Handler(Looper.getMainLooper());
    private Map<String, String> mMetaDataHeader = null;
    private ClientInfo mClientInfo = null;
    private boolean mUseStreamGrpc = true;
    private REQUEST_DATA_TYPE mRequestDataType = REQUEST_DATA_TYPE.BYTE_STRING;

    public enum REQUEST_DATA_TYPE {
        BASE64,
        BYTE_STRING
    }

    private boolean checkRduToken(Context context, AIDelegate.Callback callback, String endpoint) {
        if (this.mClientInfo.getClientId() == null || this.mClientInfo.getClientId().isEmpty()) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_AUTH_FAILED, "ssp-app-id is empty", "");
            return false;
        }
        if (RduTokenDatabase.getInstance(context) == null) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_AUTH_FAILED, "rduTokenDatabase is null", "");
            return false;
        }
        RduToken rduToken = RduTokenDatabase.getInstance(context).getRduTokenDao().getRduToken(this.mClientInfo.getClientId());
        if (rduToken == null || System.currentTimeMillis() >= rduToken.validTime) {
            rduToken = RduTokenRequester.request(endpoint, this.mClientInfo);
            RduTokenDatabase.getInstance(context).getRduTokenDao().insertRduToken(rduToken);
            LogFilter.m8458d(TAG, "rduToken created. valid Time is " + rduToken.validTime);
        } else {
            LogFilter.m8460i(TAG, "rduToken already existed.");
        }
        this.mClientInfo.setSspServer(rduToken.serverUrl);
        this.mClientInfo.setSspToken(rduToken.accessToken);
        return true;
    }

    private void procScsVisionRequest(Context context, EditImageRequestContent mutableContent, AIDelegate.Callback callback, ScsVisionRequest scsVisionRequest) {
        LogFilter.m8460i(TAG, "@procScsVisionRequest, with server target");
        String serverTarget = SCSConfiguration.getInstance().getServerTarget();
        LogFilter.m8460i(TAG, "@procScsVisionRequest, edp " + serverTarget);
        procScsVisionRequest(context, mutableContent, callback, scsVisionRequest, serverTarget);
    }

    private void runImageToPrompt(Context context, AIDrawingRequestContent mutableContent, AIDelegate.Callback callback) {
        String strRunDescribeImage = new GcloudHttp().runDescribeImage(context, mutableContent.getImageToPromptRequestContent(), callback);
        AIDelegate.Callback.RESULT_CODE result_code = AIDelegate.Callback.RESULT_CODE.DONE;
        AIDelegate.ResponseResult responseResult = new AIDelegate.ResponseResult();
        responseResult.predictions = strRunDescribeImage;
        if (StringUtil.isNullOrEmpty(strRunDescribeImage)) {
            result_code = AIDelegate.Callback.RESULT_CODE.ERROR;
            responseResult.isError = true;
        }
        callback.onResponse(result_code, responseResult);
    }

    @Override // com.samsung.android.lvmmanager.p065ai.connector.ConnectorSource
    public void cancel() {
        LogFilter.m8460i(TAG, "@cancel");
        if (this.mRpcObserver == null) {
            LogFilter.m8460i(TAG, "@cancel, the observer is null");
        } else {
            LogFilter.m8460i(TAG, "@cancel, send cancel to the observer");
            this.mRpcObserver.cancel();
        }
    }

    @Override // com.samsung.android.lvmmanager.p065ai.connector.ConnectorSource
    public void request(Context context, AIDelegate.REQ_TYPE reqType, AIDelegate.RequestContent mutableContent, AIDelegate.Callback callback) {
        LogFilter.m8460i(TAG, "@request");
        if (this.mClientInfo == null) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_UNKNOWN, "client info shouldn't be null", "");
            return;
        }
        String serverTarget = SCSConfiguration.getInstance().getServerTarget();
        if (StringUtil.isNullOrEmpty(serverTarget)) {
            LogFilter.m8460i(TAG, "@request, try to get server target");
            if (!SCSConfiguration.getInstance().updateEndpoint(context, this.mClientInfo)) {
                Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "server target setting failed", "");
                return;
            }
            serverTarget = SCSConfiguration.getInstance().getServerTarget();
        }
        LogFilter.m8460i(TAG, "@request, endpoint is " + SCSConfiguration.getInstance().getServerTarget());
        if (DeviceUtils.isShopDemo(context) && !checkRduToken(context, callback, serverTarget)) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "rduToken check failed", "");
            return;
        }
        if (reqType == AIDelegate.REQ_TYPE.REQ_TYPE_EDIT_IMG) {
            runEditImage(context, (EditImageRequestContent) mutableContent, callback);
        } else {
            if (reqType == AIDelegate.REQ_TYPE.REQ_TYPE_AI_DRAWING) {
                runSketchGuidedEditing(context, (SketchGuidedEditingRequestContent) mutableContent, null, callback);
                return;
            }
            LogFilter.m8460i(TAG, "@request, not supported request type " + reqType);
        }
    }

    @Override // com.samsung.android.lvmmanager.p065ai.connector.ConnectorSourceBase
    public void runEditImage(Context context, EditImageRequestContent mutableContent, AIDelegate.Callback callback) {
        LogFilter.m8460i(TAG, "@runEditImage, use grpc? / req type. " + this.mUseStreamGrpc + " / " + this.mRequestDataType);
        C6765i c6765i = (C6765i) EditDataRequestMaker.make(this.mRequestDataType, mutableContent);
        if (c6765i == null) {
            LogFilter.m8459e(TAG, "@runEditImage, failed to make data request data");
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "failed to make data request data", "");
            return;
        }
        C6752b0 c6752b0M10031a0 = ScsVisionRequest.f18795s.mo3883d();
        C1859i9 c1859i9 = c6752b0M10031a0.f29377L;
        if (c1859i9 == null) {
            c6752b0M10031a0.f29376H = c6765i;
            c6752b0M10031a0.m4634Z();
        } else {
            c1859i9.m4142k(c6765i);
        }
        c6752b0M10031a0.f29384s = 1;
        procScsVisionRequest(context, mutableContent, callback, c6752b0M10031a0.mo3874z());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.samsung.android.lvmmanager.ai.direct.SCSConfiguration] */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.samsung.android.lvmmanager.ai.direct.SCSConfiguration] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.samsung.android.lvmmanager.ai.direct.SCSAccessServer] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.content.Context] */
    @Override // com.samsung.android.lvmmanager.p065ai.connector.ConnectorSourceBase
    public void runSketchGuidedEditing(Context context, SketchGuidedEditingRequestContent sketchGuidedEditingRequestContent, String str, AIDelegate.Callback callback) {
        Object obj;
        ?? devConfigEndpoint;
        Exception exc;
        ?? r5;
        Object obj2;
        ?? r11;
        ?? r12;
        LogFilter.m8460i(TAG, "@runSketchGuidedEditing, use grpc? / req type. " + this.mUseStreamGrpc + " / " + this.mRequestDataType);
        C6764h0 c6764h0 = (C6764h0) SketchGuidedEditingRequestMaker.make(this.mRequestDataType, sketchGuidedEditingRequestContent, str);
        if (c6764h0 == null) {
            LogFilter.m8459e(TAG, "@runAIDrawing, failed to make data request data");
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "failed to make data request data", "");
            return;
        }
        C6752b0 c6752b0M10031a0 = ScsVisionRequest.f18795s.mo3883d();
        C1859i9 c1859i9 = c6752b0M10031a0.f29383Z;
        if (c1859i9 == null) {
            c6752b0M10031a0.f29376H = c6764h0;
            c6752b0M10031a0.m4634Z();
        } else {
            c1859i9.m4142k(c6764h0);
        }
        c6752b0M10031a0.f29384s = 10;
        ScsVisionRequest scsVisionRequestM14880q0 = c6752b0M10031a0.mo3874z();
        if (sketchGuidedEditingRequestContent.useDev) {
            try {
                LogFilter.m8460i(TAG, "@runSketchGuidedEditing, check dev endpoint");
                String devEndpoint = SCSConfiguration.getInstance().getDevEndpoint();
                obj = c1859i9;
                if (StringUtil.isNullOrEmpty(devEndpoint)) {
                    try {
                        LogFilter.m8459e(TAG, "@runSketchGuidedEditing, dev endpoint is null. try to get from server");
                        ?? sCSConfiguration = SCSConfiguration.getInstance();
                        ClientInfo clientInfo = this.mClientInfo;
                        devConfigEndpoint = SCSConfiguration.getInstance().getDevConfigEndpoint();
                        SCSConfiguration.ConfigResponse configResponseUpdateServerTarget = sCSConfiguration.updateServerTarget(context, clientInfo, devConfigEndpoint, 443);
                        obj = clientInfo;
                        if (configResponseUpdateServerTarget != null) {
                            devEndpoint = configResponseUpdateServerTarget.endpoint;
                            obj = clientInfo;
                        }
                    } catch (Exception e2) {
                        exc = e2;
                        obj2 = this;
                        r5 = context;
                        LogFilter.m8459e(TAG, exc.getMessage());
                        r11 = obj2;
                        r12 = r5;
                    }
                }
                String str2 = devEndpoint;
                try {
                    if (!StringUtil.isNullOrEmpty(str2)) {
                        LogFilter.m8460i(TAG, "@runSketchGuidedEditing, request using dev");
                        procScsVisionRequest(context, sketchGuidedEditingRequestContent, callback, scsVisionRequestM14880q0, str2);
                        return;
                    } else {
                        r11 = this;
                        r12 = context;
                        sketchGuidedEditingRequestContent = sketchGuidedEditingRequestContent;
                        callback = callback;
                        LogFilter.m8460i(TAG, "@runSketchGuidedEditing, dev is null using default endpoint");
                    }
                } catch (Exception e11) {
                    e = e11;
                    exc = e;
                    obj2 = obj;
                    r5 = devConfigEndpoint;
                    LogFilter.m8459e(TAG, exc.getMessage());
                    r11 = obj2;
                    r12 = r5;
                }
            } catch (Exception e12) {
                e = e12;
                obj = this;
                devConfigEndpoint = context;
            }
            exc = e;
            obj2 = obj;
            r5 = devConfigEndpoint;
            LogFilter.m8459e(TAG, exc.getMessage());
            r11 = obj2;
            r12 = r5;
        } else {
            r11 = this;
            r12 = context;
            sketchGuidedEditingRequestContent = sketchGuidedEditingRequestContent;
            callback = callback;
        }
        if (sketchGuidedEditingRequestContent.useStg) {
            try {
                LogFilter.m8460i(TAG, "@runSketchGuidedEditing, check stg endpoint");
                String stgEndpoint = SCSConfiguration.getInstance().getStgEndpoint();
                if (StringUtil.isNullOrEmpty(stgEndpoint)) {
                    LogFilter.m8459e(TAG, "@runSketchGuidedEditing, stg endpoint is null. try to get from server");
                    SCSConfiguration.ConfigResponse configResponseUpdateServerTarget2 = SCSConfiguration.getInstance().updateServerTarget(r12, r11.mClientInfo, SCSConfiguration.getInstance().getStgConfigEndpoint(), 443);
                    if (configResponseUpdateServerTarget2 != null) {
                        stgEndpoint = configResponseUpdateServerTarget2.endpoint;
                    }
                }
                String str3 = stgEndpoint;
                if (!StringUtil.isNullOrEmpty(str3)) {
                    LogFilter.m8460i(TAG, "@runSketchGuidedEditing, request using stg");
                    r11.procScsVisionRequest(r12, sketchGuidedEditingRequestContent, callback, scsVisionRequestM14880q0, str3);
                    return;
                }
                LogFilter.m8460i(TAG, "@runSketchGuidedEditing, stg is null using default endpoint");
            } catch (Exception e13) {
                LogFilter.m8459e(TAG, e13.getMessage());
            }
        }
        LogFilter.m8460i(TAG, "@runSketchGuidedEditing, using stored endpoint  d:" + sketchGuidedEditingRequestContent.useDev + " s:" + sketchGuidedEditingRequestContent.useStg);
        r11.procScsVisionRequest(r12, sketchGuidedEditingRequestContent, callback, scsVisionRequestM14880q0);
    }

    @Override // com.samsung.android.lvmmanager.p065ai.direct.SCSCommonInterface
    public void setAdditionalMetaDataHeader(Map<String, String> metaDataHeader) {
        this.mMetaDataHeader = metaDataHeader;
    }

    public void setClientInfo(ClientInfo clientInfo) {
        this.mClientInfo = clientInfo;
    }

    public void setRequestDataType(REQUEST_DATA_TYPE dataType) {
        LogFilter.m8460i(TAG, "@setRequestDataType, " + dataType);
        this.mRequestDataType = dataType;
    }

    @Override // com.samsung.android.lvmmanager.p065ai.connector.ConnectorSource
    public void setTimeoutTime(int ms2) {
        LogFilter.m8460i(TAG, "@setTimeoutTime, " + ms2);
        this.mTimeoutTimeMs = ms2;
    }

    public void setUseFailOverConsecutiveFailure(boolean enabled) {
        this.mUseFailOverConsecutiveFailure = enabled;
        LogFilter.m8460i(TAG, "@setUseFailOverConsecutiveFailure, change to " + enabled);
    }

    public void setUsingGrpc(boolean useGrpc) {
        LogFilter.m8460i(TAG, "@setUsingGrpc, " + useGrpc);
        this.mUseStreamGrpc = useGrpc;
    }

    private void procScsVisionRequest(Context context, EditImageRequestContent mutableContent, AIDelegate.Callback callback, ScsVisionRequest scsVisionRequest, String endpoint) {
        LogFilter.m8460i(TAG, "@procScsVisionRequest");
        LogFilter.m8460i(TAG, "@procScsVisionRequest, edp " + endpoint);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C9492j c9492j = new C9492j(endpoint);
        c9492j.f38995s = 1000000;
        ManagedChannel managedChannelM18445O = c9492j.f38986j.m18445O();
        LogFilter.m8460i(TAG, "@procScsVisionRequest, try to create ch using okhttp + flow ctrl wind 1000000");
        ScsVisionGrpc$ScsVisionStub scsVisionGrpc$ScsVisionStub = new ScsVisionGrpc$ScsVisionStub(managedChannelM18445O, C8610b.f36304h.m17687e(AbstractC12084g.f45995c, EnumC12082e.ASYNC));
        ScsVisionGrpc$ScsVisionStub scsVisionGrpc$ScsVisionStub2 = (ScsVisionGrpc$ScsVisionStub) scsVisionGrpc$ScsVisionStub.mo2822d(AbstractC8618d.m17696s((AbstractC8618d) scsVisionGrpc$ScsVisionStub.f19914b, Arrays.asList(LvmClientInterceptor.getInterceptor(this.mMetaDataHeader, this.mClientInfo))), (C8610b) scsVisionGrpc$ScsVisionStub.f19915c);
        this.mTimeoutRunnable = new Runnable() { // from class: com.samsung.android.lvmmanager.ai.direct.SCSAccessServer.1
            @Override // java.lang.Runnable
            public void run() {
                if (SCSAccessServer.this.mRpcObserver == null) {
                    LogFilter.m8460i(SCSAccessServer.TAG, "@procScsVisionRequest.timeoutRunnable, observer is null");
                } else if (SCSAccessServer.this.mRpcObserver.isCanceled()) {
                    LogFilter.m8460i(SCSAccessServer.TAG, "@procScsVisionRequest.timeoutRunnable, timeout but already canceled");
                } else {
                    LogFilter.m8460i(SCSAccessServer.TAG, "@procScsVisionRequest.timeoutRunnable, timeout");
                    SCSAccessServer.this.mRpcObserver.notify(RpcObserverBase.NOTIFY.TIMEOUT);
                }
            }
        };
        if (this.mUseStreamGrpc) {
            LogFilter.m8460i(TAG, "@procScsVisionRequest, create grpc stream observer");
            this.mRpcObserver = new GrpcObserver();
        } else {
            LogFilter.m8460i(TAG, "@procScsVisionRequest, create unary rpc observer");
            this.mRpcObserver = new UnaryRpcObserver();
        }
        LogFilter.m8460i(TAG, "@procScsVisionRequest, register timeout " + this.mTimeoutTimeMs);
        this.mTimeoutHandler.postDelayed(this.mTimeoutRunnable, (long) this.mTimeoutTimeMs);
        if (this.mRpcObserver == null) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "rpc observer is null", "");
            return;
        }
        LogFilter.m8460i(TAG, "@procScsVisionRequest, request grpc? " + this.mUseStreamGrpc);
        this.mRpcObserver.request(scsVisionRequest, context, this.mTimeoutRunnable, callback, managedChannelM18445O, this.mTimeoutHandler, scsVisionGrpc$ScsVisionStub2, jCurrentTimeMillis, mutableContent, this.mClientInfo, this.mUseFailOverConsecutiveFailure, getResponseStrategy(mutableContent.responseImageType), this.mRequestDataType);
    }
}
