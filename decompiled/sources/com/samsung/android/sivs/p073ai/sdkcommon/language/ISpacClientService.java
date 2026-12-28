package com.samsung.android.sivs.p073ai.sdkcommon.language;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes2.dex */
public interface ISpacClientService extends IInterface {
    public static final String DESCRIPTOR = "com.samsung.android.sivs.ai.sdkcommon.language.ISpacClientService";

    public static class Default implements ISpacClientService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ISpacClientService
        public int cancel(String str) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ISpacClientService
        public void requestWithAppInfo(Map<String, String> map, String str, Bundle bundle, ILlmServiceObserver2 iLlmServiceObserver2) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ISpacClientService {
        static final int TRANSACTION_cancel = 2;
        static final int TRANSACTION_requestWithAppInfo = 1;

        public static class Proxy implements ISpacClientService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$requestWithAppInfo$0(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ISpacClientService
            public int cancel(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISpacClientService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ISpacClientService.DESCRIPTOR;
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ISpacClientService
            public void requestWithAppInfo(Map<String, String> map, String str, Bundle bundle, ILlmServiceObserver2 iLlmServiceObserver2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISpacClientService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3154d(parcelObtain, 27));
                    }
                    parcelObtain.writeString(str);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    parcelObtain.writeStrongInterface(iLlmServiceObserver2);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISpacClientService.DESCRIPTOR);
        }

        public static ISpacClientService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISpacClientService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISpacClientService)) ? new Proxy(iBinder) : (ISpacClientService) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$0(Parcel parcel, Map map, int i11) {
            map.put(parcel.readString(), parcel.readString());
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(ISpacClientService.DESCRIPTOR);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(ISpacClientService.DESCRIPTOR);
                return true;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                int iCancel = cancel(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iCancel);
                return true;
            }
            int i13 = parcel.readInt();
            HashMap map = i13 < 0 ? null : new HashMap();
            IntStream.range(0, i13).forEach(new C3153c(parcel, map, 27));
            String string = parcel.readString();
            Parcelable.Creator creator = Bundle.CREATOR;
            requestWithAppInfo(map, string, (Bundle) _Parcel.m9615a(parcel), ILlmServiceObserver2.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }
    }

    public static class _Parcel {
        /* JADX INFO: renamed from: a */
        public static /* bridge */ /* synthetic */ Object m9615a(Parcel parcel) {
            return readTypedObject(parcel, Bundle.CREATOR);
        }

        private static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t5, int i11) {
            if (t5 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t5.writeToParcel(parcel, i11);
            }
        }
    }

    int cancel(String str) throws RemoteException;

    void requestWithAppInfo(Map<String, String> map, String str, Bundle bundle, ILlmServiceObserver2 iLlmServiceObserver2) throws RemoteException;
}
