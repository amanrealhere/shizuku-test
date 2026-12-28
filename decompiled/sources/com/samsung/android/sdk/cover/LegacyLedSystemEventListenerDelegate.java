package com.samsung.android.sdk.cover;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.samsung.android.cover.INfcLedCoverTouchListenerCallback;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
class LegacyLedSystemEventListenerDelegate extends INfcLedCoverTouchListenerCallback.Stub {
    private static final int MSG_SYSTEM_COVER_EVENT = 0;
    private static final String SYSTEM_EVENT_LED_OFF_COMMAND = "led_off_command";
    private static final String TAG = "LegacyLedSystemEventListenerDelegate";
    private ListenerDelegateHandler mHandler;
    private Object mListener;

    public static class ListenerDelegateHandler extends Handler {
        private final Object mListener;

        public ListenerDelegateHandler(Looper looper, Object obj) {
            super(looper);
            this.mListener = obj;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Method method;
            Object obj = this.mListener;
            if (obj == null || message.what != 0) {
                return;
            }
            int[] iArr = (int[]) message.obj;
            try {
                method = obj.getClass().getMethod("onSystemCoverEvent", Integer.TYPE, Bundle.class);
            } catch (NoSuchMethodException e2) {
                Log.e(LegacyLedSystemEventListenerDelegate.TAG, "Error getting onSystemCoverEvent method", e2);
                method = null;
            } catch (SecurityException e11) {
                Log.e(LegacyLedSystemEventListenerDelegate.TAG, "Error getting onSystemCoverEvent method", e11);
                method = null;
            }
            if (method != null) {
                if (iArr != null) {
                    try {
                        if (iArr.length < 1) {
                            Log.e(LegacyLedSystemEventListenerDelegate.TAG, "Error: system event args empty: " + iArr);
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putInt(LegacyLedSystemEventListenerDelegate.SYSTEM_EVENT_LED_OFF_COMMAND, iArr[0]);
                            method.invoke(this.mListener, Integer.valueOf(message.arg1), bundle);
                        }
                    } catch (IllegalAccessException e12) {
                        Log.e(LegacyLedSystemEventListenerDelegate.TAG, "Error invoking " + method.getName(), e12);
                    } catch (IllegalArgumentException e13) {
                        Log.e(LegacyLedSystemEventListenerDelegate.TAG, "Error invoking " + method.getName(), e13);
                    } catch (InvocationTargetException e14) {
                        Log.e(LegacyLedSystemEventListenerDelegate.TAG, "Error invoking " + method.getName(), e14);
                    }
                } else {
                    Log.e(LegacyLedSystemEventListenerDelegate.TAG, "Error: system event args empty: " + iArr);
                }
            }
        }
    }

    public LegacyLedSystemEventListenerDelegate(Object obj, Handler handler, Context context) {
        this.mListener = obj;
        this.mHandler = new ListenerDelegateHandler(handler == null ? context.getMainLooper() : handler.getLooper(), this.mListener);
    }

    public Object getListener() {
        return this.mListener;
    }

    public void onCoverTouchAccept() throws RemoteException {
    }

    public void onCoverTouchReject() throws RemoteException {
    }

    public void onSystemCoverEvent(int i11, int[] iArr) throws RemoteException {
        Message messageObtainMessage = this.mHandler.obtainMessage(0);
        messageObtainMessage.arg1 = i11;
        messageObtainMessage.obj = iArr;
        messageObtainMessage.sendToTarget();
    }
}
