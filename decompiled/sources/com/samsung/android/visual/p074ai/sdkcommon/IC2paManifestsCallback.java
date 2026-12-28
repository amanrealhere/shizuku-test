package com.samsung.android.visual.p074ai.sdkcommon;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IC2paManifestsCallback extends IInterface {
    public static final String DESCRIPTOR = "com.samsung.android.visual.ai.sdkcommon.IC2paManifestsCallback";

    public static class Default implements IC2paManifestsCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paManifestsCallback
        public void onError(String str) throws RemoteException {
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paManifestsCallback
        public void onPfdCreation(ParcelFileDescriptor parcelFileDescriptor, boolean z9) throws RemoteException {
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paManifestsCallback
        public void onResult(String str, boolean z9, boolean z11) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IC2paManifestsCallback {
        static final int TRANSACTION_onError = 2;
        static final int TRANSACTION_onPfdCreation = 3;
        static final int TRANSACTION_onResult = 1;

        public static class Proxy implements IC2paManifestsCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IC2paManifestsCallback.DESCRIPTOR;
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paManifestsCallback
            public void onError(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IC2paManifestsCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paManifestsCallback
            public void onPfdCreation(ParcelFileDescriptor parcelFileDescriptor, boolean z9) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IC2paManifestsCallback.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, parcelFileDescriptor, 0);
                    parcelObtain.writeInt(z9 ? 1 : 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paManifestsCallback
            public void onResult(String str, boolean z9, boolean z11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IC2paManifestsCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z9 ? 1 : 0);
                    parcelObtain.writeInt(z11 ? 1 : 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IC2paManifestsCallback.DESCRIPTOR);
        }

        public static IC2paManifestsCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IC2paManifestsCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IC2paManifestsCallback)) ? new Proxy(iBinder) : (IC2paManifestsCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(IC2paManifestsCallback.DESCRIPTOR);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(IC2paManifestsCallback.DESCRIPTOR);
                return true;
            }
            if (i11 == 1) {
                onResult(parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            }
            if (i11 == 2) {
                onError(parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i11 != 3) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            Parcelable.Creator creator = ParcelFileDescriptor.CREATOR;
            onPfdCreation((ParcelFileDescriptor) _Parcel.m9982a(parcel), parcel.readInt() != 0);
            parcel2.writeNoException();
            return true;
        }
    }

    public static class _Parcel {
        /* JADX INFO: renamed from: a */
        public static /* bridge */ /* synthetic */ Object m9982a(Parcel parcel) {
            return readTypedObject(parcel, ParcelFileDescriptor.CREATOR);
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

    void onError(String str) throws RemoteException;

    void onPfdCreation(ParcelFileDescriptor parcelFileDescriptor, boolean z9) throws RemoteException;

    void onResult(String str, boolean z9, boolean z11) throws RemoteException;
}
