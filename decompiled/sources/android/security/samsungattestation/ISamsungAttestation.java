package android.security.samsungattestation;

import android.hardware.security.keymint.Certificate;
import android.hardware.security.keymint.KeyParameter;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.system.keystore2.KeyDescriptor;

/* JADX INFO: loaded from: classes.dex */
public interface ISamsungAttestation extends IInterface {
    public static final String DESCRIPTOR = "android.security.samsungattestation.ISamsungAttestation";

    public static class Default implements ISamsungAttestation {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.security.samsungattestation.ISamsungAttestation
        public Certificate[] attestKey(KeyDescriptor keyDescriptor, KeyParameter[] keyParameterArr) throws RemoteException {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ISamsungAttestation {
        static final int TRANSACTION_attestKey = 1;

        public static class Proxy implements ISamsungAttestation {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // android.security.samsungattestation.ISamsungAttestation
            public Certificate[] attestKey(KeyDescriptor keyDescriptor, KeyParameter[] keyParameterArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISamsungAttestation.DESCRIPTOR);
                    parcelObtain.writeTypedObject(keyDescriptor, 0);
                    parcelObtain.writeTypedArray(keyParameterArr, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Certificate[]) parcelObtain2.createTypedArray(Certificate.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ISamsungAttestation.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, ISamsungAttestation.DESCRIPTOR);
        }

        public static ISamsungAttestation asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISamsungAttestation.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISamsungAttestation)) ? new Proxy(iBinder) : (ISamsungAttestation) iInterfaceQueryLocalInterface;
        }

        public static String getDefaultTransactionName(int i11) {
            if (i11 != 1) {
                return null;
            }
            return "attestKey";
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public int getMaxTransactionId() {
            return 0;
        }

        public String getTransactionName(int i11) {
            return getDefaultTransactionName(i11);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(ISamsungAttestation.DESCRIPTOR);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(ISamsungAttestation.DESCRIPTOR);
                return true;
            }
            if (i11 != 1) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            KeyDescriptor keyDescriptor = (KeyDescriptor) parcel.readTypedObject(KeyDescriptor.CREATOR);
            KeyParameter[] keyParameterArr = (KeyParameter[]) parcel.createTypedArray(KeyParameter.CREATOR);
            parcel.enforceNoDataAvail();
            Certificate[] certificateArrAttestKey = attestKey(keyDescriptor, keyParameterArr);
            parcel2.writeNoException();
            parcel2.writeTypedArray(certificateArrAttestKey, 1);
            return true;
        }
    }

    Certificate[] attestKey(KeyDescriptor keyDescriptor, KeyParameter[] keyParameterArr) throws RemoteException;
}
