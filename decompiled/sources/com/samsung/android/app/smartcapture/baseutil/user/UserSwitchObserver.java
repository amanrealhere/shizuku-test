package com.samsung.android.app.smartcapture.baseutil.user;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes.dex */
public class UserSwitchObserver extends Binder implements IInterface, InvocationHandler {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f13444i = 0;

    /* JADX INFO: renamed from: g */
    public UserSwitchObserverCallback f13445g;

    /* JADX INFO: renamed from: h */
    public final Handler f13446h = new Handler(Looper.getMainLooper()) { // from class: com.samsung.android.app.smartcapture.baseutil.user.UserSwitchObserver.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            synchronized (UserSwitchObserver.this) {
                try {
                    if (message.what == 4 && UserSwitchObserver.this.f13445g != null) {
                        int i11 = ((Bundle) message.obj).getInt("newProfileId");
                        Log.m6504d("UserSwitchObserver", "handleMessage : newProfileId =" + i11);
                        UserSwitchObserver.this.f13445g.mo6713b(i11);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            super.handleMessage(message);
        }
    };

    public interface UserSwitchObserverCallback {
        /* JADX INFO: renamed from: b */
        void mo6713b(int i11);
    }

    public UserSwitchObserver(UserSwitchObserverCallback userSwitchObserverCallback) {
        attachInterface(this, "android.app.IUserSwitchObserver");
        this.f13445g = userSwitchObserverCallback;
    }

    /* JADX INFO: renamed from: m */
    public static Object m6712m(UserSwitchObserverCallback userSwitchObserverCallback) {
        Class<?> cls;
        try {
            cls = Class.forName("android.app.IUserSwitchObserver$Stub");
        } catch (ClassNotFoundException e2) {
            Log.m6502b("UserSwitchObserver", e2.toString());
            cls = null;
        }
        if (cls != null) {
            return Proxy.newProxyInstance(cls.getClassLoader(), cls.getInterfaces(), new UserSwitchObserver(userSwitchObserverCallback));
        }
        return null;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        Log.m6501a("UserSwitchObserver", "asBinder");
        return this;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        Log.m6504d("UserSwitchObserver", "invoke : method=" + name);
        if (!name.equals("asBinder")) {
            return null;
        }
        asBinder();
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        Log.m6504d("UserSwitchObserver", "invoke = onTransact, code = " + i11);
        if (i11 != 4) {
            if (i11 != 1598968902) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            parcel2.writeString("android.app.IUserSwitchObserver");
            return true;
        }
        parcel.enforceInterface("android.app.IUserSwitchObserver");
        int i13 = parcel.readInt();
        Log.m6504d("UserSwitchObserver", "onTransact : newProfileId = " + i13);
        Bundle bundle = new Bundle();
        bundle.putInt("newProfileId", i13);
        synchronized (this) {
            try {
                if (this.f13445g != null) {
                    Message.obtain(this.f13446h, 4, bundle).sendToTarget();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
