package com.samsung.android.sivs.p073ai.sdkcommon.language;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes2.dex */
public interface ISmartCaptureService extends IInterface {
    public static final String DESCRIPTOR = "com.samsung.android.sivs.ai.sdkcommon.language.ISmartCaptureService";

    public static class Default implements ISmartCaptureService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ISmartCaptureService
        public void capture(String str, ILlmServiceObserver iLlmServiceObserver) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ISmartCaptureService
        public void captureWithHeader(Map<String, String> map, String str, ILlmServiceObserver iLlmServiceObserver) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ISmartCaptureService {
        static final int TRANSACTION_capture = 1;
        static final int TRANSACTION_captureWithHeader = 2;

        public static class Proxy implements ISmartCaptureService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$captureWithHeader$0(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ISmartCaptureService
            public void capture(String str, ILlmServiceObserver iLlmServiceObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISmartCaptureService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iLlmServiceObserver);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ISmartCaptureService
            public void captureWithHeader(Map<String, String> map, String str, ILlmServiceObserver iLlmServiceObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISmartCaptureService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3154d(parcelObtain, 15));
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iLlmServiceObserver);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ISmartCaptureService.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, ISmartCaptureService.DESCRIPTOR);
        }

        public static ISmartCaptureService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISmartCaptureService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISmartCaptureService)) ? new Proxy(iBinder) : (ISmartCaptureService) iInterfaceQueryLocalInterface;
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
                parcel.enforceInterface(ISmartCaptureService.DESCRIPTOR);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(ISmartCaptureService.DESCRIPTOR);
                return true;
            }
            if (i11 == 1) {
                capture(parcel.readString(), ILlmServiceObserver.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i11 != 2) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            int i13 = parcel.readInt();
            HashMap map = i13 < 0 ? null : new HashMap();
            IntStream.range(0, i13).forEach(new C3153c(parcel, map, 15));
            captureWithHeader(map, parcel.readString(), ILlmServiceObserver.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }
    }

    void capture(String str, ILlmServiceObserver iLlmServiceObserver) throws RemoteException;

    void captureWithHeader(Map<String, String> map, String str, ILlmServiceObserver iLlmServiceObserver) throws RemoteException;
}
