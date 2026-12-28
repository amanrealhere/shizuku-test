package com.samsung.android.sivs.p073ai.sdkcommon.tts;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface ISynthesisCallback extends IInterface {
    public static final String DESCRIPTOR = "com.samsung.android.sivs.ai.sdkcommon.tts.ISynthesisCallback";

    public static class Default implements ISynthesisCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
        public void onDone(String str) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
        public void onError(String str, int i11) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
        public void onProgress(String str, byte[] bArr, int i11, int i12) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
        public void onRangeStart(String str, int i11, int i12, int i13) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
        public void onStart(String str, int i11, int i12, int i13) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ISynthesisCallback {
        static final int TRANSACTION_onDone = 2;
        static final int TRANSACTION_onError = 3;
        static final int TRANSACTION_onProgress = 5;
        static final int TRANSACTION_onRangeStart = 4;
        static final int TRANSACTION_onStart = 1;

        public static class Proxy implements ISynthesisCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISynthesisCallback.DESCRIPTOR;
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
            public void onDone(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISynthesisCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
            public void onError(String str, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISynthesisCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
            public void onProgress(String str, byte[] bArr, int i11, int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISynthesisCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
            public void onRangeStart(String str, int i11, int i12, int i13) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISynthesisCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    parcelObtain.writeInt(i13);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ISynthesisCallback
            public void onStart(String str, int i11, int i12, int i13) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISynthesisCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    parcelObtain.writeInt(i13);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISynthesisCallback.DESCRIPTOR);
        }

        public static ISynthesisCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISynthesisCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISynthesisCallback)) ? new Proxy(iBinder) : (ISynthesisCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(ISynthesisCallback.DESCRIPTOR);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(ISynthesisCallback.DESCRIPTOR);
                return true;
            }
            if (i11 == 1) {
                onStart(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
            } else if (i11 == 2) {
                onDone(parcel.readString());
                parcel2.writeNoException();
            } else if (i11 == 3) {
                onError(parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
            } else if (i11 == 4) {
                onRangeStart(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i11 != 5) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                onProgress(parcel.readString(), parcel.createByteArray(), parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void onDone(String str) throws RemoteException;

    void onError(String str, int i11) throws RemoteException;

    void onProgress(String str, byte[] bArr, int i11, int i12) throws RemoteException;

    void onRangeStart(String str, int i11, int i12, int i13) throws RemoteException;

    void onStart(String str, int i11, int i12, int i13) throws RemoteException;
}
