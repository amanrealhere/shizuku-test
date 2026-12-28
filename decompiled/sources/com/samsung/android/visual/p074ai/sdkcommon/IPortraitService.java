package com.samsung.android.visual.p074ai.sdkcommon;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IPortraitService extends IInterface {
    public static final String DESCRIPTOR = "com.samsung.android.visual.ai.sdkcommon.IPortraitService";

    public static class Default implements IPortraitService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IPortraitService
        public Bundle cancel(Bundle bundle) throws RemoteException {
            return null;
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IPortraitService
        public Bundle generate(Bundle bundle) throws RemoteException {
            return null;
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IPortraitService
        public void prepare() throws RemoteException {
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IPortraitService
        public void release() throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IPortraitService {
        static final int TRANSACTION_cancel = 3;
        static final int TRANSACTION_generate = 2;
        static final int TRANSACTION_prepare = 1;
        static final int TRANSACTION_release = 4;

        public static class Proxy implements IPortraitService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IPortraitService
            public Bundle cancel(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPortraitService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    return (Bundle) _Parcel.m9988a(parcelObtain2);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IPortraitService
            public Bundle generate(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPortraitService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    return (Bundle) _Parcel.m9988a(parcelObtain2);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IPortraitService.DESCRIPTOR;
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IPortraitService
            public void prepare() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPortraitService.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IPortraitService
            public void release() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPortraitService.DESCRIPTOR);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IPortraitService.DESCRIPTOR);
        }

        public static IPortraitService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IPortraitService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPortraitService)) ? new Proxy(iBinder) : (IPortraitService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(IPortraitService.DESCRIPTOR);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(IPortraitService.DESCRIPTOR);
                return true;
            }
            if (i11 == 1) {
                prepare();
                parcel2.writeNoException();
                return true;
            }
            if (i11 == 2) {
                Parcelable.Creator creator = Bundle.CREATOR;
                Bundle bundleGenerate = generate((Bundle) _Parcel.m9988a(parcel));
                parcel2.writeNoException();
                _Parcel.writeTypedObject(parcel2, bundleGenerate, 1);
                return true;
            }
            if (i11 != 3) {
                if (i11 != 4) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                release();
                parcel2.writeNoException();
                return true;
            }
            Parcelable.Creator creator2 = Bundle.CREATOR;
            Bundle bundleCancel = cancel((Bundle) _Parcel.m9988a(parcel));
            parcel2.writeNoException();
            _Parcel.writeTypedObject(parcel2, bundleCancel, 1);
            return true;
        }
    }

    public static class _Parcel {
        /* JADX INFO: renamed from: a */
        public static /* bridge */ /* synthetic */ Object m9988a(Parcel parcel) {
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

    Bundle cancel(Bundle bundle) throws RemoteException;

    Bundle generate(Bundle bundle) throws RemoteException;

    void prepare() throws RemoteException;

    void release() throws RemoteException;
}
