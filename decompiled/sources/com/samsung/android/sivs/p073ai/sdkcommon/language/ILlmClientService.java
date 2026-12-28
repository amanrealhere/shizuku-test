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
public interface ILlmClientService extends IInterface {
    public static final String DESCRIPTOR = "com.samsung.android.sivs.ai.sdkcommon.language.ILlmClientService";

    public static class Default implements ILlmClientService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmClientService
        public void requestWithParams(Map<String, String> map, Bundle bundle, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmClientService
        public void unLoadModel() throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ILlmClientService {
        static final int TRANSACTION_requestWithParams = 2;
        static final int TRANSACTION_unLoadModel = 1;

        public static class Proxy implements ILlmClientService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$requestWithParams$0(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$requestWithParams$1(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ILlmClientService.DESCRIPTOR;
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmClientService
            public void requestWithParams(Map<String, String> map, Bundle bundle, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ILlmClientService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3154d(parcelObtain, 8));
                    }
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    parcelObtain.writeStrongInterface(iLlmServiceObserver2);
                    if (map2 == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map2.size());
                        map2.forEach(new C3154d(parcelObtain, 9));
                    }
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ILlmClientService
            public void unLoadModel() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ILlmClientService.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ILlmClientService.DESCRIPTOR);
        }

        public static ILlmClientService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ILlmClientService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ILlmClientService)) ? new Proxy(iBinder) : (ILlmClientService) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$0(Parcel parcel, Map map, int i11) {
            map.put(parcel.readString(), parcel.readString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$1(Parcel parcel, Map map, int i11) {
            map.put(parcel.readString(), parcel.readString());
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(ILlmClientService.DESCRIPTOR);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(ILlmClientService.DESCRIPTOR);
                return true;
            }
            if (i11 == 1) {
                unLoadModel();
                return true;
            }
            if (i11 != 2) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            int i13 = parcel.readInt();
            HashMap map = i13 < 0 ? null : new HashMap();
            IntStream.range(0, i13).forEach(new C3153c(parcel, map, 8));
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) _Parcel.m9572a(parcel);
            ILlmServiceObserver2 iLlmServiceObserver2AsInterface = ILlmServiceObserver2.Stub.asInterface(parcel.readStrongBinder());
            int i14 = parcel.readInt();
            HashMap map2 = i14 >= 0 ? new HashMap() : null;
            IntStream.range(0, i14).forEach(new C3153c(parcel, map2, 9));
            requestWithParams(map, bundle, iLlmServiceObserver2AsInterface, map2);
            parcel2.writeNoException();
            return true;
        }
    }

    public static class _Parcel {
        /* JADX INFO: renamed from: a */
        public static /* bridge */ /* synthetic */ Object m9572a(Parcel parcel) {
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

    void requestWithParams(Map<String, String> map, Bundle bundle, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException;

    void unLoadModel() throws RemoteException;
}
