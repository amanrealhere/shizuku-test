package com.samsung.android.visual.p074ai.sdkcommon;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IPrerequisiteService extends IInterface {
    public static final String DESCRIPTOR = "com.samsung.android.visual.ai.sdkcommon.IPrerequisiteService";

    public static class Default implements IPrerequisiteService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IPrerequisiteService
        public boolean enableTermsAgreement(boolean z9) throws RemoteException {
            return false;
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IPrerequisiteService
        public Bundle isAvailable() throws RemoteException {
            return null;
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IPrerequisiteService
        public boolean loginSamsungAccount() throws RemoteException {
            return false;
        }
    }

    public static abstract class Stub extends Binder implements IPrerequisiteService {
        static final int TRANSACTION_enableTermsAgreement = 3;
        static final int TRANSACTION_isAvailable = 1;
        static final int TRANSACTION_loginSamsungAccount = 2;

        public static class Proxy implements IPrerequisiteService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IPrerequisiteService
            public boolean enableTermsAgreement(boolean z9) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPrerequisiteService.DESCRIPTOR);
                    parcelObtain.writeInt(z9 ? 1 : 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IPrerequisiteService.DESCRIPTOR;
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IPrerequisiteService
            public Bundle isAvailable() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPrerequisiteService.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    return (Bundle) _Parcel.m9990a(parcelObtain2);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.visual.p074ai.sdkcommon.IPrerequisiteService
            public boolean loginSamsungAccount() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPrerequisiteService.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IPrerequisiteService.DESCRIPTOR);
        }

        public static IPrerequisiteService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IPrerequisiteService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPrerequisiteService)) ? new Proxy(iBinder) : (IPrerequisiteService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(IPrerequisiteService.DESCRIPTOR);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(IPrerequisiteService.DESCRIPTOR);
                return true;
            }
            if (i11 == 1) {
                Bundle bundleIsAvailable = isAvailable();
                parcel2.writeNoException();
                _Parcel.writeTypedObject(parcel2, bundleIsAvailable, 1);
                return true;
            }
            if (i11 == 2) {
                boolean zLoginSamsungAccount = loginSamsungAccount();
                parcel2.writeNoException();
                parcel2.writeInt(zLoginSamsungAccount ? 1 : 0);
                return true;
            }
            if (i11 != 3) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            boolean zEnableTermsAgreement = enableTermsAgreement(parcel.readInt() != 0);
            parcel2.writeNoException();
            parcel2.writeInt(zEnableTermsAgreement ? 1 : 0);
            return true;
        }
    }

    public static class _Parcel {
        /* JADX INFO: renamed from: a */
        public static /* bridge */ /* synthetic */ Object m9990a(Parcel parcel) {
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

    boolean enableTermsAgreement(boolean z9) throws RemoteException;

    Bundle isAvailable() throws RemoteException;

    boolean loginSamsungAccount() throws RemoteException;
}
