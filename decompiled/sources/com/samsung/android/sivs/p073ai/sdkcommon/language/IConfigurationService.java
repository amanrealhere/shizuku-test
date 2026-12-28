package com.samsung.android.sivs.p073ai.sdkcommon.language;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes2.dex */
public interface IConfigurationService extends IInterface {
    public static final String DESCRIPTOR = "com.samsung.android.sivs.ai.sdkcommon.language.IConfigurationService";

    public static class Default implements IConfigurationService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService
        public void getCloudSafetyCheck(Map<String, String> map, String str, String str2, ParcelFileDescriptor parcelFileDescriptor, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService
        public void getConfig(Map<String, String> map, ILlmServiceObserver iLlmServiceObserver) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService
        public void getLlmSupportLanguage(Map<String, String> map, ILlmServiceObserver iLlmServiceObserver) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService
        public void getModelInfo(Map<String, String> map, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService
        public void getOndeviceSafetyCheck(Map<String, String> map, String str, ILlmServiceObserver2 iLlmServiceObserver2) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService
        public void getTranslateSupportLanguage(Map<String, String> map, ILlmServiceObserver iLlmServiceObserver) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService
        public void prewarmLlm(Map<String, String> map, String str, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IConfigurationService {
        static final int TRANSACTION_getCloudSafetyCheck = 7;
        static final int TRANSACTION_getConfig = 2;
        static final int TRANSACTION_getLlmSupportLanguage = 3;
        static final int TRANSACTION_getModelInfo = 5;
        static final int TRANSACTION_getOndeviceSafetyCheck = 4;
        static final int TRANSACTION_getTranslateSupportLanguage = 1;
        static final int TRANSACTION_prewarmLlm = 6;

        public static class Proxy implements IConfigurationService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$getCloudSafetyCheck$8(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$getCloudSafetyCheck$9(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$getConfig$1(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$getLlmSupportLanguage$2(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$getModelInfo$4(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$getModelInfo$5(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$getOndeviceSafetyCheck$3(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$getTranslateSupportLanguage$0(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$prewarmLlm$6(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$prewarmLlm$7(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService
            public void getCloudSafetyCheck(Map<String, String> map, String str, String str2, ParcelFileDescriptor parcelFileDescriptor, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IConfigurationService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3152b(parcelObtain, 4));
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    _Parcel.writeTypedObject(parcelObtain, parcelFileDescriptor, 0);
                    parcelObtain.writeStrongInterface(iLlmServiceObserver2);
                    if (map2 == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map2.size());
                        map2.forEach(new C3152b(parcelObtain, 5));
                    }
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService
            public void getConfig(Map<String, String> map, ILlmServiceObserver iLlmServiceObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IConfigurationService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3152b(parcelObtain, 11));
                    }
                    parcelObtain.writeStrongInterface(iLlmServiceObserver);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IConfigurationService.DESCRIPTOR;
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService
            public void getLlmSupportLanguage(Map<String, String> map, ILlmServiceObserver iLlmServiceObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IConfigurationService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3152b(parcelObtain, 9));
                    }
                    parcelObtain.writeStrongInterface(iLlmServiceObserver);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService
            public void getModelInfo(Map<String, String> map, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IConfigurationService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3152b(parcelObtain, 7));
                    }
                    parcelObtain.writeStrongInterface(iLlmServiceObserver2);
                    if (map2 == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map2.size());
                        map2.forEach(new C3152b(parcelObtain, 8));
                    }
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService
            public void getOndeviceSafetyCheck(Map<String, String> map, String str, ILlmServiceObserver2 iLlmServiceObserver2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IConfigurationService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3152b(parcelObtain, 6));
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iLlmServiceObserver2);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService
            public void getTranslateSupportLanguage(Map<String, String> map, ILlmServiceObserver iLlmServiceObserver) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IConfigurationService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3152b(parcelObtain, 10));
                    }
                    parcelObtain.writeStrongInterface(iLlmServiceObserver);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IConfigurationService
            public void prewarmLlm(Map<String, String> map, String str, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IConfigurationService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3152b(parcelObtain, 12));
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iLlmServiceObserver2);
                    if (map2 == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map2.size());
                        map2.forEach(new C3152b(parcelObtain, 13));
                    }
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IConfigurationService.DESCRIPTOR);
        }

        public static IConfigurationService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IConfigurationService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IConfigurationService)) ? new Proxy(iBinder) : (IConfigurationService) iInterfaceQueryLocalInterface;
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

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$4(Parcel parcel, Map map, int i11) {
            map.put(parcel.readString(), parcel.readString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$5(Parcel parcel, Map map, int i11) {
            map.put(parcel.readString(), parcel.readString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$6(Parcel parcel, Map map, int i11) {
            map.put(parcel.readString(), parcel.readString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$7(Parcel parcel, Map map, int i11) {
            map.put(parcel.readString(), parcel.readString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$8(Parcel parcel, Map map, int i11) {
            map.put(parcel.readString(), parcel.readString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$9(Parcel parcel, Map map, int i11) {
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
                parcel.enforceInterface(IConfigurationService.DESCRIPTOR);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(IConfigurationService.DESCRIPTOR);
                return true;
            }
            switch (i11) {
                case 1:
                    int i13 = parcel.readInt();
                    map = i13 >= 0 ? new HashMap() : null;
                    IntStream.range(0, i13).forEach(new C3151a(parcel, map, 4));
                    getTranslateSupportLanguage(map, ILlmServiceObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    int i14 = parcel.readInt();
                    map = i14 >= 0 ? new HashMap() : null;
                    IntStream.range(0, i14).forEach(new C3151a(parcel, map, 5));
                    getConfig(map, ILlmServiceObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 3:
                    int i15 = parcel.readInt();
                    map = i15 >= 0 ? new HashMap() : null;
                    IntStream.range(0, i15).forEach(new C3151a(parcel, map, 6));
                    getLlmSupportLanguage(map, ILlmServiceObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    int i16 = parcel.readInt();
                    map = i16 >= 0 ? new HashMap() : null;
                    IntStream.range(0, i16).forEach(new C3151a(parcel, map, 7));
                    getOndeviceSafetyCheck(map, parcel.readString(), ILlmServiceObserver2.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    int i17 = parcel.readInt();
                    HashMap map2 = i17 < 0 ? null : new HashMap();
                    IntStream.range(0, i17).forEach(new C3151a(parcel, map2, 8));
                    ILlmServiceObserver2 iLlmServiceObserver2AsInterface = ILlmServiceObserver2.Stub.asInterface(parcel.readStrongBinder());
                    int i18 = parcel.readInt();
                    map = i18 >= 0 ? new HashMap() : null;
                    IntStream.range(0, i18).forEach(new C3151a(parcel, map, 9));
                    getModelInfo(map2, iLlmServiceObserver2AsInterface, map);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    int i19 = parcel.readInt();
                    HashMap map3 = i19 < 0 ? null : new HashMap();
                    IntStream.range(0, i19).forEach(new C3151a(parcel, map3, 10));
                    String string = parcel.readString();
                    ILlmServiceObserver2 iLlmServiceObserver2AsInterface2 = ILlmServiceObserver2.Stub.asInterface(parcel.readStrongBinder());
                    int i21 = parcel.readInt();
                    map = i21 >= 0 ? new HashMap() : null;
                    IntStream.range(0, i21).forEach(new C3151a(parcel, map, 11));
                    prewarmLlm(map3, string, iLlmServiceObserver2AsInterface2, map);
                    parcel2.writeNoException();
                    return true;
                case 7:
                    int i22 = parcel.readInt();
                    HashMap map4 = i22 < 0 ? null : new HashMap();
                    IntStream.range(0, i22).forEach(new C3151a(parcel, map4, 12));
                    String string2 = parcel.readString();
                    String string3 = parcel.readString();
                    Parcelable.Creator creator = ParcelFileDescriptor.CREATOR;
                    ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) _Parcel.m9515a(parcel);
                    ILlmServiceObserver2 iLlmServiceObserver2AsInterface3 = ILlmServiceObserver2.Stub.asInterface(parcel.readStrongBinder());
                    int i23 = parcel.readInt();
                    HashMap map5 = i23 >= 0 ? new HashMap() : null;
                    IntStream.range(0, i23).forEach(new C3151a(parcel, map5, 13));
                    getCloudSafetyCheck(map4, string2, string3, parcelFileDescriptor, iLlmServiceObserver2AsInterface3, map5);
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i11, parcel, parcel2, i12);
            }
        }
    }

    public static class _Parcel {
        /* JADX INFO: renamed from: a */
        public static /* bridge */ /* synthetic */ Object m9515a(Parcel parcel) {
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

    void getCloudSafetyCheck(Map<String, String> map, String str, String str2, ParcelFileDescriptor parcelFileDescriptor, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException;

    void getConfig(Map<String, String> map, ILlmServiceObserver iLlmServiceObserver) throws RemoteException;

    void getLlmSupportLanguage(Map<String, String> map, ILlmServiceObserver iLlmServiceObserver) throws RemoteException;

    void getModelInfo(Map<String, String> map, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException;

    void getOndeviceSafetyCheck(Map<String, String> map, String str, ILlmServiceObserver2 iLlmServiceObserver2) throws RemoteException;

    void getTranslateSupportLanguage(Map<String, String> map, ILlmServiceObserver iLlmServiceObserver) throws RemoteException;

    void prewarmLlm(Map<String, String> map, String str, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException;
}
