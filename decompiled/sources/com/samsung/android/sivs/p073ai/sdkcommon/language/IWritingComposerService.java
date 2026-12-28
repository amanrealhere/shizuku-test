package com.samsung.android.sivs.p073ai.sdkcommon.language;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes2.dex */
public interface IWritingComposerService extends IInterface {
    public static final String DESCRIPTOR = "com.samsung.android.sivs.ai.sdkcommon.language.IWritingComposerService";

    public static class Default implements IWritingComposerService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IWritingComposerService
        public void compose(Map<String, String> map, String str, String str2, ParcelFileDescriptor parcelFileDescriptor, String str3, String str4, int i11, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IWritingComposerService
        public void compose2(Map<String, String> map, String str, List<String> list, List<ParcelFileDescriptor> list2, String str2, String str3, int i11, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IWritingComposerService
        public void composeDynamicStyle(Map<String, String> map, String str, String str2, ParcelFileDescriptor parcelFileDescriptor, String str3, String str4, int i11, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IWritingComposerService
        public void unLoadModel() throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IWritingComposerService {
        static final int TRANSACTION_compose = 1;
        static final int TRANSACTION_compose2 = 4;
        static final int TRANSACTION_composeDynamicStyle = 3;
        static final int TRANSACTION_unLoadModel = 2;

        public static class Proxy implements IWritingComposerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$compose$0(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$compose$1(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$compose2$4(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$compose2$5(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$composeDynamicStyle$2(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$composeDynamicStyle$3(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IWritingComposerService
            public void compose(Map<String, String> map, String str, String str2, ParcelFileDescriptor parcelFileDescriptor, String str3, String str4, int i11, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWritingComposerService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3158h(parcelObtain, 7));
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    _Parcel.writeTypedObject(parcelObtain, parcelFileDescriptor, 0);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeStrongInterface(iLlmServiceObserver2);
                    if (map2 == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map2.size());
                        map2.forEach(new C3158h(parcelObtain, 8));
                    }
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IWritingComposerService
            public void compose2(Map<String, String> map, String str, List<String> list, List<ParcelFileDescriptor> list2, String str2, String str3, int i11, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWritingComposerService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3158h(parcelObtain, 9));
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeStringList(list);
                    _Parcel.writeTypedList(parcelObtain, list2, 0);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeStrongInterface(iLlmServiceObserver2);
                    if (map2 == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map2.size());
                        map2.forEach(new C3158h(parcelObtain, 10));
                    }
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IWritingComposerService
            public void composeDynamicStyle(Map<String, String> map, String str, String str2, ParcelFileDescriptor parcelFileDescriptor, String str3, String str4, int i11, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWritingComposerService.DESCRIPTOR);
                    if (map == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map.size());
                        map.forEach(new C3158h(parcelObtain, 5));
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    _Parcel.writeTypedObject(parcelObtain, parcelFileDescriptor, 0);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeStrongInterface(iLlmServiceObserver2);
                    if (map2 == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(map2.size());
                        map2.forEach(new C3158h(parcelObtain, 6));
                    }
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IWritingComposerService.DESCRIPTOR;
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.language.IWritingComposerService
            public void unLoadModel() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWritingComposerService.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IWritingComposerService.DESCRIPTOR);
        }

        public static IWritingComposerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IWritingComposerService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IWritingComposerService)) ? new Proxy(iBinder) : (IWritingComposerService) iInterfaceQueryLocalInterface;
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

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            HashMap map;
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(IWritingComposerService.DESCRIPTOR);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(IWritingComposerService.DESCRIPTOR);
                return true;
            }
            if (i11 == 1) {
                int i13 = parcel.readInt();
                HashMap map2 = i13 < 0 ? null : new HashMap();
                IntStream.range(0, i13).forEach(new C3157g(parcel, map2, 5));
                String string = parcel.readString();
                String string2 = parcel.readString();
                Parcelable.Creator creator = ParcelFileDescriptor.CREATOR;
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) _Parcel.m9705a(parcel);
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                int i14 = parcel.readInt();
                ILlmServiceObserver2 iLlmServiceObserver2AsInterface = ILlmServiceObserver2.Stub.asInterface(parcel.readStrongBinder());
                int i15 = parcel.readInt();
                map = i15 >= 0 ? new HashMap() : null;
                IntStream.range(0, i15).forEach(new C3157g(parcel, map, 6));
                compose(map2, string, string2, parcelFileDescriptor, string3, string4, i14, iLlmServiceObserver2AsInterface, map);
                parcel2.writeNoException();
                return true;
            }
            if (i11 == 2) {
                unLoadModel();
                return true;
            }
            if (i11 == 3) {
                int i16 = parcel.readInt();
                HashMap map3 = i16 < 0 ? null : new HashMap();
                IntStream.range(0, i16).forEach(new C3157g(parcel, map3, 7));
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                Parcelable.Creator creator2 = ParcelFileDescriptor.CREATOR;
                ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) _Parcel.m9705a(parcel);
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                int i17 = parcel.readInt();
                ILlmServiceObserver2 iLlmServiceObserver2AsInterface2 = ILlmServiceObserver2.Stub.asInterface(parcel.readStrongBinder());
                int i18 = parcel.readInt();
                map = i18 >= 0 ? new HashMap() : null;
                IntStream.range(0, i18).forEach(new C3157g(parcel, map, 8));
                composeDynamicStyle(map3, string5, string6, parcelFileDescriptor2, string7, string8, i17, iLlmServiceObserver2AsInterface2, map);
                parcel2.writeNoException();
                return true;
            }
            if (i11 != 4) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            int i19 = parcel.readInt();
            HashMap map4 = i19 < 0 ? null : new HashMap();
            IntStream.range(0, i19).forEach(new C3157g(parcel, map4, 9));
            String string9 = parcel.readString();
            List<String> listCreateStringArrayList = parcel.createStringArrayList();
            List<ParcelFileDescriptor> listCreateTypedArrayList = parcel.createTypedArrayList(ParcelFileDescriptor.CREATOR);
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            int i21 = parcel.readInt();
            ILlmServiceObserver2 iLlmServiceObserver2AsInterface3 = ILlmServiceObserver2.Stub.asInterface(parcel.readStrongBinder());
            int i22 = parcel.readInt();
            HashMap map5 = i22 >= 0 ? new HashMap() : null;
            IntStream.range(0, i22).forEach(new C3157g(parcel, map5, 10));
            compose2(map4, string9, listCreateStringArrayList, listCreateTypedArrayList, string10, string11, i21, iLlmServiceObserver2AsInterface3, map5);
            parcel2.writeNoException();
            return true;
        }
    }

    public static class _Parcel {
        /* JADX INFO: renamed from: a */
        public static /* bridge */ /* synthetic */ Object m9705a(Parcel parcel) {
            return readTypedObject(parcel, ParcelFileDescriptor.CREATOR);
        }

        private static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedList(Parcel parcel, List<T> list, int i11) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i12 = 0; i12 < size; i12++) {
                writeTypedObject(parcel, list.get(i12), i11);
            }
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

    void compose(Map<String, String> map, String str, String str2, ParcelFileDescriptor parcelFileDescriptor, String str3, String str4, int i11, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException;

    void compose2(Map<String, String> map, String str, List<String> list, List<ParcelFileDescriptor> list2, String str2, String str3, int i11, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException;

    void composeDynamicStyle(Map<String, String> map, String str, String str2, ParcelFileDescriptor parcelFileDescriptor, String str3, String str4, int i11, ILlmServiceObserver2 iLlmServiceObserver2, Map<String, String> map2) throws RemoteException;

    void unLoadModel() throws RemoteException;
}
