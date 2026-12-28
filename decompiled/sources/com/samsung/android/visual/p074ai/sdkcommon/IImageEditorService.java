package com.samsung.android.visual.p074ai.sdkcommon;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IImageEditorService extends IInterface {
    public static final String DESCRIPTOR = "com.samsung.android.visual.ai.sdkcommon.IImageEditorService";

    public static class Default implements IImageEditorService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IImageEditorService
        public Bundle cancel(int i11, Bundle bundle) throws RemoteException {
            return null;
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IImageEditorService
        public Bundle generate(int i11, Bundle bundle) throws RemoteException {
            return null;
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IImageEditorService
        public void prepare(int i11) throws RemoteException {
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IImageEditorService
        public void release(int i11) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IImageEditorService {
        static final int TRANSACTION_cancel = 3;
        static final int TRANSACTION_generate = 2;
        static final int TRANSACTION_prepare = 1;
        static final int TRANSACTION_release = 4;

        public static class Proxy implements IImageEditorService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IImageEditorService
            public Bundle cancel(int i11, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IImageEditorService.DESCRIPTOR);
                    parcelObtain.writeInt(i11);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    return (Bundle) _Parcel.m9986a(parcelObtain2);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IImageEditorService
            public Bundle generate(int i11, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IImageEditorService.DESCRIPTOR);
                    parcelObtain.writeInt(i11);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    return (Bundle) _Parcel.m9986a(parcelObtain2);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IImageEditorService.DESCRIPTOR;
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IImageEditorService
            public void prepare(int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IImageEditorService.DESCRIPTOR);
                    parcelObtain.writeInt(i11);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IImageEditorService
            public void release(int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IImageEditorService.DESCRIPTOR);
                    parcelObtain.writeInt(i11);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IImageEditorService.DESCRIPTOR);
        }

        public static IImageEditorService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IImageEditorService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IImageEditorService)) ? new Proxy(iBinder) : (IImageEditorService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(IImageEditorService.DESCRIPTOR);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(IImageEditorService.DESCRIPTOR);
                return true;
            }
            if (i11 == 1) {
                prepare(parcel.readInt());
                parcel2.writeNoException();
                return true;
            }
            if (i11 == 2) {
                int i13 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                Bundle bundleGenerate = generate(i13, (Bundle) _Parcel.m9986a(parcel));
                parcel2.writeNoException();
                _Parcel.writeTypedObject(parcel2, bundleGenerate, 1);
                return true;
            }
            if (i11 != 3) {
                if (i11 != 4) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                release(parcel.readInt());
                parcel2.writeNoException();
                return true;
            }
            int i14 = parcel.readInt();
            Parcelable.Creator creator2 = Bundle.CREATOR;
            Bundle bundleCancel = cancel(i14, (Bundle) _Parcel.m9986a(parcel));
            parcel2.writeNoException();
            _Parcel.writeTypedObject(parcel2, bundleCancel, 1);
            return true;
        }
    }

    public static class _Parcel {
        /* JADX INFO: renamed from: a */
        public static /* bridge */ /* synthetic */ Object m9986a(Parcel parcel) {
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

    Bundle cancel(int i11, Bundle bundle) throws RemoteException;

    Bundle generate(int i11, Bundle bundle) throws RemoteException;

    void prepare(int i11) throws RemoteException;

    void release(int i11) throws RemoteException;
}
