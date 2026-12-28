package com.samsung.android.lvmmanager.p065ai.direct;

import android.content.Context;
import android.os.Handler;
import com.google.protobuf.ByteString;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.p065ai.response.ResponseSender;
import com.samsung.android.lvmmanager.p065ai.type.ClientInfo;
import com.samsung.android.lvmmanager.p065ai.type.EditImageRequestContent;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.Utils;
import com.samsung.scs.vision.ScsVisionGrpc$ScsVisionStub;
import com.samsung.scs.vision.ScsVisionRequest;
import com.samsung.scs.vision.ScsVisionResponse;
import io.grpc.ManagedChannel;
import io.grpc.stub.StreamObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p084d5.C3929c;
import p263kd.C6359a;
import p291ln.AbstractC6787x;
import p291ln.C6752b0;
import p316n5.C7480a;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p403qr.EnumC8623e1;
import p560xr.AbstractC12084g;
import p578y9.AbstractC12754za;

/* JADX INFO: loaded from: classes.dex */
public class GrpcObserver extends RpcObserverBase {
    private static final String TAG = "GrpcObserver";

    @Override // com.samsung.android.lvmmanager.p065ai.direct.RpcObserverBase
    public void cancel() {
        synchronized (this.mLock) {
            LogFilter.m8460i(TAG, "@cancel");
            this.mIsCanceled = true;
            try {
                StreamObserver streamObserver = this.mObserver;
                C6752b0 c6752b0Mo3883d = ScsVisionRequest.f18795s.mo3883d();
                c6752b0Mo3883d.f29384s = 3;
                c6752b0Mo3883d.f29376H = Boolean.TRUE;
                c6752b0Mo3883d.m4634Z();
                streamObserver.onNext(c6752b0Mo3883d.mo3874z());
            } catch (Exception e2) {
                LogFilter.m8459e(TAG, "@cancel, " + e2.getMessage());
            }
        }
    }

    @Override // com.samsung.android.lvmmanager.p065ai.direct.RpcObserverBase
    public void notify(RpcObserverBase.NOTIFY notify) {
        synchronized (this.mLock) {
            try {
                LogFilter.m8460i(TAG, "@notify, " + notify);
                if (notify == RpcObserverBase.NOTIFY.TIMEOUT) {
                    this.mServerResponseTimeout = true;
                    StreamObserver streamObserver = this.mObserver;
                    if (streamObserver != null) {
                        streamObserver.onError(new Throwable("timeout"));
                    } else {
                        LogFilter.m8460i(TAG, "@notify, observer is null");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.samsung.android.lvmmanager.p065ai.direct.RpcObserverBase
    public void request(ScsVisionRequest request, final Context context, final Runnable timeoutRunnable, final AIDelegate.Callback callback, final ManagedChannel ch2, final Handler timeoutHandler, ScsVisionGrpc$ScsVisionStub clientSide, final long requestMs, final EditImageRequestContent mutableContent, final ClientInfo clientInfo, final boolean useFailOver, final ResponseSender sender, final SCSAccessServer.REQUEST_DATA_TYPE requestDataType) {
        LogFilter.m8460i(TAG, "@request");
        if (ch2 == null) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "message channel is null", "");
            return;
        }
        if (clientSide == null) {
            Utils.sendErrorCallback(TAG, callback, AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE, "stub is null", "");
            return;
        }
        final ArrayList arrayList = new ArrayList();
        StreamObserver streamObserver = new StreamObserver() { // from class: com.samsung.android.lvmmanager.ai.direct.GrpcObserver.1
            final Map<Integer, Map<Integer, String>> b64ChunksMap = new HashMap();
            final Map<Integer, Map<Integer, ByteString>> byteStringChunksMap = new HashMap();
            volatile boolean isTimedOut = false;

            @Override // io.grpc.stub.StreamObserver
            public void onCompleted() {
                synchronized (GrpcObserver.this.mLock) {
                    LogFilter.m8460i(GrpcObserver.TAG, "@onCompleted");
                    GrpcObserver grpcObserver = GrpcObserver.this;
                    grpcObserver.onCompleteDelegate(timeoutRunnable, callback, ch2, arrayList, timeoutHandler, mutableContent, grpcObserver.mIsCanceled, this.isTimedOut, this.b64ChunksMap, this.byteStringChunksMap, requestMs, sender, requestDataType);
                }
            }

            @Override // io.grpc.stub.StreamObserver
            public void onError(Throwable t5) {
                synchronized (GrpcObserver.this.mLock) {
                    LogFilter.m8459e(GrpcObserver.TAG, "@onError " + t5.getMessage());
                    this.isTimedOut = GrpcObserver.this.mServerResponseTimeout;
                    GrpcObserver grpcObserver = GrpcObserver.this;
                    grpcObserver.onErrorDelegate(t5, context, timeoutRunnable, callback, ch2, timeoutHandler, grpcObserver.mIsCanceled, this.isTimedOut, this.b64ChunksMap, this.byteStringChunksMap, useFailOver, clientInfo, mutableContent);
                }
            }

            @Override // io.grpc.stub.StreamObserver
            public void onNext(ScsVisionResponse value) {
                synchronized (GrpcObserver.this.mLock) {
                    LogFilter.m8460i(GrpcObserver.TAG, "@onNext");
                    GrpcObserver.this.onNextDelegate(value, this.b64ChunksMap, this.byteStringChunksMap, arrayList, requestDataType, mutableContent);
                }
            }
        };
        AbstractC8618d abstractC8618d = (AbstractC8618d) clientSide.f19914b;
        C7480a c7480aM11360b = AbstractC6787x.f29515a;
        if (c7480aM11360b == null) {
            synchronized (AbstractC6787x.class) {
                try {
                    c7480aM11360b = AbstractC6787x.f29515a;
                    if (c7480aM11360b == null) {
                        C3929c c3929cM16005b = C7480a.m16005b();
                        c3929cM16005b.f20522d = EnumC8623e1.BIDI_STREAMING;
                        c3929cM16005b.f20523e = C7480a.m16004a("scs.vision.ScsVision", "ScsVisionStream");
                        c3929cM16005b.f20519a = true;
                        c3929cM16005b.f20520b = AbstractC12754za.m22255a(ScsVisionRequest.f18795s);
                        c3929cM16005b.f20521c = AbstractC12754za.m22255a(ScsVisionResponse.f18800s);
                        c3929cM16005b.f20524f = new C6359a(10);
                        c7480aM11360b = c3929cM16005b.m11360b();
                        AbstractC6787x.f29515a = c7480aM11360b;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.mObserver = AbstractC12084g.m21519a(abstractC8618d.mo15618w(c7480aM11360b, (C8610b) clientSide.f19915c), streamObserver);
        LogFilter.m8460i(TAG, "@request, send to start stream");
        this.mObserver.onNext(request);
    }
}
