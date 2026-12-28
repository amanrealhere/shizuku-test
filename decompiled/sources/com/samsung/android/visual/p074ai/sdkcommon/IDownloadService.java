package com.samsung.android.visual.p074ai.sdkcommon;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IDownloadService extends IInterface {
    public static final String DESCRIPTOR = "com.samsung.android.visual.ai.sdkcommon.IDownloadService";

    public static class Default implements IDownloadService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IDownloadService
        public boolean cancel(String str) throws RemoteException {
            return false;
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IDownloadService
        public int checkAndDownload(String str, boolean z9, boolean z11) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IDownloadService
        public void download(String str, String str2, IDownloadCallback iDownloadCallback) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IDownloadService {
        static final int TRANSACTION_cancel = 2;
        static final int TRANSACTION_checkAndDownload = 3;
        static final int TRANSACTION_download = 1;

        public static class Proxy implements IDownloadService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IDownloadService
            public boolean cancel(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDownloadService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IDownloadService
            public int checkAndDownload(String str, boolean z9, boolean z11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDownloadService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z9 ? 1 : 0);
                    parcelObtain.writeInt(z11 ? 1 : 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IDownloadService
            public void download(String str, String str2, IDownloadCallback iDownloadCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDownloadService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongInterface(iDownloadCallback);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IDownloadService.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, IDownloadService.DESCRIPTOR);
        }

        public static IDownloadService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IDownloadService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDownloadService)) ? new Proxy(iBinder) : (IDownloadService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(IDownloadService.DESCRIPTOR);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(IDownloadService.DESCRIPTOR);
                return true;
            }
            if (i11 == 1) {
                download(parcel.readString(), parcel.readString(), IDownloadCallback.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            } else if (i11 == 2) {
                boolean zCancel = cancel(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zCancel ? 1 : 0);
            } else {
                if (i11 != 3) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                int iCheckAndDownload = checkAndDownload(parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0);
                parcel2.writeNoException();
                parcel2.writeInt(iCheckAndDownload);
            }
            return true;
        }
    }

    boolean cancel(String str) throws RemoteException;

    int checkAndDownload(String str, boolean z9, boolean z11) throws RemoteException;

    void download(String str, String str2, IDownloadCallback iDownloadCallback) throws RemoteException;
}
