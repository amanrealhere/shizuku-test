package com.samsung.android.sdk.scs.base.connection;

import android.app.ondeviceintelligence.GatewaySession;
import android.app.ondeviceintelligence.GatewaySessionCallback;
import android.app.ondeviceintelligence.OnDeviceIntelligenceManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class GatewayConnectionManager {
    private static final String TAG = "ScsApi@GatewayConnectionManager";
    private boolean mConnecting;
    private boolean mDisconnectRequested;
    private final Object mLock = new Object();
    private GatewaySession mSession;

    public final class SessionCallback implements GatewaySessionCallback {
        private final ComponentName mBackend;
        private final InternalServiceConnectionListener mListener;

        public SessionCallback(ComponentName componentName, InternalServiceConnectionListener internalServiceConnectionListener) {
            this.mBackend = componentName;
            this.mListener = internalServiceConnectionListener;
        }

        public void onSessionClosed() {
            Log.m9289d(GatewayConnectionManager.TAG, "onSessionClosed");
            synchronized (GatewayConnectionManager.this.mLock) {
                GatewayConnectionManager.this.mSession = null;
                GatewayConnectionManager.this.mConnecting = false;
            }
            this.mListener.onDisconnected(this.mBackend);
        }

        public void onSessionConnected(GatewaySession gatewaySession) {
            boolean z9;
            synchronized (GatewayConnectionManager.this.mLock) {
                GatewayConnectionManager.this.mConnecting = false;
                z9 = GatewayConnectionManager.this.mDisconnectRequested;
                GatewayConnectionManager.this.mDisconnectRequested = false;
                GatewayConnectionManager.this.mSession = z9 ? null : gatewaySession;
            }
            if (z9) {
                Log.m9289d(GatewayConnectionManager.TAG, "onSessionConnected(). disconnect was requested; closing");
                gatewaySession.close();
            } else {
                Log.m9289d(GatewayConnectionManager.TAG, "onSessionConnected: " + this.mBackend.flattenToShortString());
                this.mListener.onConnected(this.mBackend, gatewaySession.getServiceBinder());
            }
        }

        public void onSessionError(int i11, String str) {
            boolean z9;
            Log.m9291e(GatewayConnectionManager.TAG, "onSessionError: " + i11 + " : " + str);
            synchronized (GatewayConnectionManager.this.mLock) {
                z9 = GatewayConnectionManager.this.mSession != null;
                GatewayConnectionManager.this.mSession = null;
                GatewayConnectionManager.this.mConnecting = false;
                GatewayConnectionManager.this.mDisconnectRequested = false;
            }
            if (z9) {
                this.mListener.onDisconnected(this.mBackend);
            } else {
                this.mListener.onError();
            }
        }
    }

    private static ComponentName findBackend(OnDeviceIntelligenceManager onDeviceIntelligenceManager, String str) {
        List<ComponentName> availableAiGatewayBackends = onDeviceIntelligenceManager.getAvailableAiGatewayBackends();
        if (availableAiGatewayBackends == null || availableAiGatewayBackends.isEmpty()) {
            return null;
        }
        if (str != null) {
            for (ComponentName componentName : availableAiGatewayBackends) {
                if (str.equals(componentName.getPackageName())) {
                    return componentName;
                }
            }
        }
        return (ComponentName) availableAiGatewayBackends.get(0);
    }

    public boolean connect(Context context, Intent intent, InternalServiceConnectionListener internalServiceConnectionListener) {
        if (context == null || intent == null || internalServiceConnectionListener == null) {
            Log.m9291e(TAG, "connect(). invalid arguments");
            return false;
        }
        synchronized (this.mLock) {
            if (this.mSession == null && !this.mConnecting) {
                this.mConnecting = true;
                this.mDisconnectRequested = false;
                try {
                    OnDeviceIntelligenceManager onDeviceIntelligenceManager = (OnDeviceIntelligenceManager) context.getSystemService(OnDeviceIntelligenceManager.class);
                    ComponentName componentNameFindBackend = onDeviceIntelligenceManager == null ? null : findBackend(onDeviceIntelligenceManager, intent.getPackage());
                    if (componentNameFindBackend == null) {
                        Log.m9291e(TAG, "connect(). no AI Gateway backend available");
                        synchronized (this.mLock) {
                            this.mConnecting = false;
                        }
                        return false;
                    }
                    Log.m9289d(TAG, "connect(). backend: " + componentNameFindBackend.flattenToShortString());
                    onDeviceIntelligenceManager.createGatewaySession(componentNameFindBackend, context.getMainExecutor(), new SessionCallback(componentNameFindBackend, internalServiceConnectionListener));
                    return true;
                } catch (RuntimeException e2) {
                    synchronized (this.mLock) {
                        this.mConnecting = false;
                        throw e2;
                    }
                }
            }
            Log.m9289d(TAG, "connect(). session already ".concat(this.mConnecting ? "connecting" : "connected"));
            return true;
        }
    }

    public void disconnect() {
        synchronized (this.mLock) {
            try {
                if (this.mConnecting) {
                    Log.m9289d(TAG, "disconnect(). connecting; will close on connect");
                    this.mDisconnectRequested = true;
                    return;
                }
                GatewaySession gatewaySession = this.mSession;
                this.mSession = null;
                if (gatewaySession != null) {
                    Log.m9289d(TAG, "disconnect(). closing gateway session");
                    gatewaySession.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean isServiceConnected() {
        boolean z9;
        synchronized (this.mLock) {
            z9 = this.mSession != null;
        }
        return z9;
    }
}
