package com.samsung.android.app.smartcapture.baseutil.process;

import android.content.ContextWrapper;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.lib.episode.EternalContract;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes.dex */
public class ProcessObserverHandler extends Binder implements IInterface, InvocationHandler {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f13323i = 0;

    /* JADX INFO: renamed from: g */
    public ContextWrapper f13324g;

    /* JADX INFO: renamed from: h */
    public final Handler f13325h = new Handler(Looper.getMainLooper()) { // from class: com.samsung.android.app.smartcapture.baseutil.process.ProcessObserverHandler.1
        /* JADX WARN: Type inference failed for: r1v7, types: [android.content.ContextWrapper, com.samsung.android.app.smartcapture.baseutil.process.ProcessObserverHandler$ProcessObserverCallback] */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            synchronized (ProcessObserverHandler.this) {
                try {
                    if (message.what == 2 && ProcessObserverHandler.this.f13324g != null) {
                        Bundle bundle = (Bundle) message.obj;
                        int i11 = bundle.getInt("pid");
                        int i12 = bundle.getInt(EternalContract.EXTRA_UID);
                        if (bundle.getBoolean("importance")) {
                            ProcessObserverHandler.this.f13324g.mo6564a(i11, i12);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            super.handleMessage(message);
        }
    };

    public interface ProcessObserverCallback {
        /* JADX INFO: renamed from: a */
        void mo6564a(int i11, int i12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProcessObserverHandler(ProcessObserverCallback processObserverCallback) {
        attachInterface(this, "android.app.IProcessObserver");
        this.f13324g = (ContextWrapper) processObserverCallback;
    }

    /* JADX INFO: renamed from: m */
    public static Object m6563m(ProcessObserverCallback processObserverCallback) {
        Class<?> cls;
        try {
            cls = Class.forName("android.app.IProcessObserver$Stub");
        } catch (ClassNotFoundException e2) {
            Log.m6502b("ProcessObserverHandler", e2.toString());
            cls = null;
        }
        if (cls != null) {
            return Proxy.newProxyInstance(cls.getClassLoader(), cls.getInterfaces(), new ProcessObserverHandler(processObserverCallback));
        }
        return null;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        Log.m6501a("ProcessObserverHandler", "asBinder");
        return this;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        Log.m6501a("ProcessObserverHandler", "invoke : method=" + name);
        if (!name.equals("asBinder")) {
            return null;
        }
        asBinder();
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        Log.m6501a("ProcessObserverHandler", "invoke = onTransact, code=" + i11);
        if (i11 != 2) {
            if (i11 != 1598968902) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            parcel2.writeString("android.app.IProcessObserver");
            return true;
        }
        parcel.enforceInterface("android.app.IProcessObserver");
        int i13 = parcel.readInt();
        int i14 = parcel.readInt();
        boolean z9 = parcel.readInt() != 0;
        Bundle bundle = new Bundle();
        bundle.putInt("pid", i13);
        bundle.putInt(EternalContract.EXTRA_UID, i14);
        bundle.putBoolean("importance", z9);
        synchronized (this) {
            try {
                if (this.f13324g != null) {
                    Message.obtain(this.f13325h, 2, bundle).sendToTarget();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
