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
public interface ICorrectionService extends IInterface {
    public static final String DESCRIPTOR = "com.samsung.android.sivs.ai.sdkcommon.language.ICorrectionService";

    public static class Default implements ICorrectionService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ICorrectionService
        public void correct(String str, ILlmServiceObserver iLlmServiceObserver) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ICorrectionService
        public void correctWithHeader(Map<String, String> map, String str, String str2, ILlmServiceObserver iLlmServiceObserver) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ICorrectionService
        public void correctWithHeader2(Map<String, String> map, String str, String str2, ILlmServiceObserver2 iLlmServiceObserver2) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ICorrectionService
        public void correctWithHeader3(Map<String, String> map, String str, String str2, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ICorrectionService
        public void unLoadModel() throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ICorrectionService {
        static final int TRANSACTION_correct = 1;
        static final int TRANSACTION_correctWithHeader = 2;
        static final int TRANSACTION_correctWithHeader2 = 3;
        static final int TRANSACTION_correctWithHeader3 = 4;
        static final int TRANSACTION_unLoadModel = 5;

        public static class Proxy implements ICorrectionService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$correctWithHeader$0(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$correctWithHeader2$1(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$correctWithHeader3$2(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$correctWithHeader3$3(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ICorrectionService
            public void correct(String str, ILlmServiceObserver iLlmServiceObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICorrectionService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iLlmServiceObserver);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ICorrectionService
            public void correctWithHeader(Map<String, String> map, String str, String str2, ILlmServiceObserver iLlmServiceObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICorrectionService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3152b(parcelObtain, 15));
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongInterface(iLlmServiceObserver);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ICorrectionService
            public void correctWithHeader2(Map<String, String> map, String str, String str2, ILlmServiceObserver2 iLlmServiceObserver2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICorrectionService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3152b(parcelObtain, 14));
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongInterface(iLlmServiceObserver2);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ICorrectionService
            public void correctWithHeader3(Map<String, String> map, String str, String str2, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICorrectionService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3152b(parcelObtain, 16));
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongInterface(iLlmServiceObserver2);
                    if (map2 == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map2.size());
                        map2.forEach(new C3152b(parcelObtain, 17));
                    }
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ICorrectionService.DESCRIPTOR;
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.ICorrectionService
            public void unLoadModel() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ICorrectionService.DESCRIPTOR);
                    this.mRemote.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ICorrectionService.DESCRIPTOR);
        }

        public static ICorrectionService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ICorrectionService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ICorrectionService)) ? new Proxy(iBinder) : (ICorrectionService) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$0(Parcel parcel, Map map, int i11) {
            map.put(parcel.readString(), parcel.readString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$1(Parcel parcel, Map map, int i11) {
            map.put(parcel.readString(), parcel.readString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$2(Parcel parcel, Map map, int i11) {
            map.put(parcel.readString(), parcel.readString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$3(Parcel parcel, Map map, int i11) {
            map.put(parcel.readString(), parcel.readString());
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            HashMap map;
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(ICorrectionService.DESCRIPTOR);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(ICorrectionService.DESCRIPTOR);
                return true;
            }
            if (i11 == 1) {
                correct(parcel.readString(), ILlmServiceObserver.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i11 == 2) {
                int i13 = parcel.readInt();
                map = i13 >= 0 ? new HashMap() : null;
                IntStream.range(0, i13).forEach(new C3151a(parcel, map, 14));
                correctWithHeader(map, parcel.readString(), parcel.readString(), ILlmServiceObserver.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i11 == 3) {
                int i14 = parcel.readInt();
                map = i14 >= 0 ? new HashMap() : null;
                IntStream.range(0, i14).forEach(new C3151a(parcel, map, 15));
                correctWithHeader2(map, parcel.readString(), parcel.readString(), ILlmServiceObserver2.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i11 != 4) {
                if (i11 != 5) {
                    return super.onTransact(i11, parcel, parcel2, i12);
                }
                unLoadModel();
                return true;
            }
            int i15 = parcel.readInt();
            HashMap map2 = i15 < 0 ? null : new HashMap();
            IntStream.range(0, i15).forEach(new C3151a(parcel, map2, 16));
            String string = parcel.readString();
            String string2 = parcel.readString();
            ILlmServiceObserver2 iLlmServiceObserver2AsInterface = ILlmServiceObserver2.Stub.asInterface(parcel.readStrongBinder());
            int i16 = parcel.readInt();
            HashMap map3 = i16 >= 0 ? new HashMap() : null;
            IntStream.range(0, i16).forEach(new C3151a(parcel, map3, 17));
            correctWithHeader3(map2, string, string2, iLlmServiceObserver2AsInterface, map3);
            parcel2.writeNoException();
            return true;
        }
    }

    void correct(String str, ILlmServiceObserver iLlmServiceObserver) throws RemoteException;

    void correctWithHeader(Map<String, String> map, String str, String str2, ILlmServiceObserver iLlmServiceObserver) throws RemoteException;

    void correctWithHeader2(Map<String, String> map, String str, String str2, ILlmServiceObserver2 iLlmServiceObserver2) throws RemoteException;

    void correctWithHeader3(Map<String, String> map, String str, String str2, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException;

    void unLoadModel() throws RemoteException;
}
