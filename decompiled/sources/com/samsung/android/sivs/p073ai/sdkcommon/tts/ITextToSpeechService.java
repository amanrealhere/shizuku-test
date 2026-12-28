package com.samsung.android.sivs.p073ai.sdkcommon.tts;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface ITextToSpeechService extends IInterface {
    public static final String DESCRIPTOR = "com.samsung.android.sivs.ai.sdkcommon.tts.ITextToSpeechService";

    public static class Default implements ITextToSpeechService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int changePlaybackSpeed(String str, int i11, float f11) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int createCloudSynthesizer(String str, int i11, ISynthesizerInitCallback iSynthesizerInitCallback) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int createCustomVoiceSynthesizer(String str, int i11, ISynthesizerInitCallback iSynthesizerInitCallback) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int createPrivateCloudSynthesizer(String str, int i11, ISynthesizerInitCallback iSynthesizerInitCallback) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int createSynthesizer(String str, int i11, ISynthesizerInitCallback iSynthesizerInitCallback) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int createSystemSynthesizer(String str, int i11, ISynthesizerInitCallback iSynthesizerInitCallback) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public List<String> getAvailableCustomVoiceLocales(String str, int i11) throws RemoteException {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public List<String> getAvailableLocales(String str, int i11) throws RemoteException {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int getAvailableSynthesizerCount(String str, int i11) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public String getCustomVoicePackageName(String str, int i11, String str2) throws RemoteException {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public List<String> getSupportCustomVoiceLocales(String str, int i11) throws RemoteException {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public List<String> getSupportLocales(String str, int i11) throws RemoteException {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public Voice getVoice(String str, int i11, String str2, String str3, String str4) throws RemoteException {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public List<Voice> getVoices(String str, int i11) throws RemoteException {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public List<Voice> getVoicesWithLocale(String str, int i11, String str2) throws RemoteException {
            return null;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int isLanguageAvailable(String str, int i11, String str2, String str3, String str4) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int releaseSynthesizer(String str, int i11) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int removeCustomVoice(String str, int i11, Voice voice) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int renameCustomVoice(String str, int i11, Voice voice, String str2) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int setVoice(String str, int i11, Voice voice) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int speak(String str, int i11, Voice voice, CharSequence charSequence, int i12, Bundle bundle, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int speakWithSpeechConfig(String str, int i11, Voice voice, CharSequence charSequence, int i12, SpeechConfig speechConfig, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int stop(String str, int i11) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int synthesize(String str, int i11, Voice voice, CharSequence charSequence, Bundle bundle, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int synthesizeToFile(String str, int i11, Voice voice, CharSequence charSequence, ParcelFileDescriptor parcelFileDescriptor, Bundle bundle, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int synthesizeToFileWithSpeechConfig(String str, int i11, Voice voice, CharSequence charSequence, ParcelFileDescriptor parcelFileDescriptor, SpeechConfig speechConfig, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException {
            return 0;
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
        public int synthesizeWithSpeechConfig(String str, int i11, Voice voice, CharSequence charSequence, SpeechConfig speechConfig, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements ITextToSpeechService {
        static final int TRANSACTION_changePlaybackSpeed = 26;
        static final int TRANSACTION_createCloudSynthesizer = 25;
        static final int TRANSACTION_createCustomVoiceSynthesizer = 15;
        static final int TRANSACTION_createPrivateCloudSynthesizer = 27;
        static final int TRANSACTION_createSynthesizer = 7;
        static final int TRANSACTION_createSystemSynthesizer = 24;
        static final int TRANSACTION_getAvailableCustomVoiceLocales = 16;
        static final int TRANSACTION_getAvailableLocales = 2;
        static final int TRANSACTION_getAvailableSynthesizerCount = 14;
        static final int TRANSACTION_getCustomVoicePackageName = 20;
        static final int TRANSACTION_getSupportCustomVoiceLocales = 17;
        static final int TRANSACTION_getSupportLocales = 1;
        static final int TRANSACTION_getVoice = 5;
        static final int TRANSACTION_getVoices = 3;
        static final int TRANSACTION_getVoicesWithLocale = 4;
        static final int TRANSACTION_isLanguageAvailable = 6;
        static final int TRANSACTION_releaseSynthesizer = 8;
        static final int TRANSACTION_removeCustomVoice = 18;
        static final int TRANSACTION_renameCustomVoice = 19;
        static final int TRANSACTION_setVoice = 9;
        static final int TRANSACTION_speak = 10;
        static final int TRANSACTION_speakWithSpeechConfig = 21;
        static final int TRANSACTION_stop = 13;
        static final int TRANSACTION_synthesize = 11;
        static final int TRANSACTION_synthesizeToFile = 12;
        static final int TRANSACTION_synthesizeToFileWithSpeechConfig = 23;
        static final int TRANSACTION_synthesizeWithSpeechConfig = 22;

        public static class Proxy implements ITextToSpeechService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int changePlaybackSpeed(String str, int i11, float f11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeFloat(f11);
                    this.mRemote.transact(26, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int createCloudSynthesizer(String str, int i11, ISynthesizerInitCallback iSynthesizerInitCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeStrongInterface(iSynthesizerInitCallback);
                    this.mRemote.transact(25, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int createCustomVoiceSynthesizer(String str, int i11, ISynthesizerInitCallback iSynthesizerInitCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeStrongInterface(iSynthesizerInitCallback);
                    this.mRemote.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int createPrivateCloudSynthesizer(String str, int i11, ISynthesizerInitCallback iSynthesizerInitCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeStrongInterface(iSynthesizerInitCallback);
                    this.mRemote.transact(27, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int createSynthesizer(String str, int i11, ISynthesizerInitCallback iSynthesizerInitCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeStrongInterface(iSynthesizerInitCallback);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int createSystemSynthesizer(String str, int i11, ISynthesizerInitCallback iSynthesizerInitCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeStrongInterface(iSynthesizerInitCallback);
                    this.mRemote.transact(24, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public List<String> getAvailableCustomVoiceLocales(String str, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public List<String> getAvailableLocales(String str, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int getAvailableSynthesizerCount(String str, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public String getCustomVoicePackageName(String str, int i11, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ITextToSpeechService.DESCRIPTOR;
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public List<String> getSupportCustomVoiceLocales(String str, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    this.mRemote.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public List<String> getSupportLocales(String str, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public Voice getVoice(String str, int i11, String str2, String str3, String str4) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Voice) _Parcel.readTypedObject(parcelObtain2, Voice.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public List<Voice> getVoices(String str, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(Voice.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public List<Voice> getVoicesWithLocale(String str, int i11, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(Voice.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int isLanguageAvailable(String str, int i11, String str2, String str3, String str4) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int releaseSynthesizer(String str, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int removeCustomVoice(String str, int i11, Voice voice) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    _Parcel.writeTypedObject(parcelObtain, voice, 0);
                    this.mRemote.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int renameCustomVoice(String str, int i11, Voice voice, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    _Parcel.writeTypedObject(parcelObtain, voice, 0);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int setVoice(String str, int i11, Voice voice) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    _Parcel.writeTypedObject(parcelObtain, voice, 0);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int speak(String str, int i11, Voice voice, CharSequence charSequence, int i12, Bundle bundle, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    _Parcel.writeTypedObject(parcelObtain, voice, 0);
                    if (charSequence != null) {
                        parcelObtain.writeInt(1);
                        TextUtils.writeToParcel(charSequence, parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i12);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongInterface(iSynthesisCallback);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int speakWithSpeechConfig(String str, int i11, Voice voice, CharSequence charSequence, int i12, SpeechConfig speechConfig, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    _Parcel.writeTypedObject(parcelObtain, voice, 0);
                    if (charSequence != null) {
                        parcelObtain.writeInt(1);
                        TextUtils.writeToParcel(charSequence, parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i12);
                    _Parcel.writeTypedObject(parcelObtain, speechConfig, 0);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongInterface(iSynthesisCallback);
                    this.mRemote.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int stop(String str, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int synthesize(String str, int i11, Voice voice, CharSequence charSequence, Bundle bundle, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    _Parcel.writeTypedObject(parcelObtain, voice, 0);
                    if (charSequence != null) {
                        parcelObtain.writeInt(1);
                        TextUtils.writeToParcel(charSequence, parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongInterface(iSynthesisCallback);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int synthesizeToFile(String str, int i11, Voice voice, CharSequence charSequence, ParcelFileDescriptor parcelFileDescriptor, Bundle bundle, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    _Parcel.writeTypedObject(parcelObtain, voice, 0);
                    if (charSequence != null) {
                        parcelObtain.writeInt(1);
                        TextUtils.writeToParcel(charSequence, parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    _Parcel.writeTypedObject(parcelObtain, parcelFileDescriptor, 0);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongInterface(iSynthesisCallback);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int synthesizeToFileWithSpeechConfig(String str, int i11, Voice voice, CharSequence charSequence, ParcelFileDescriptor parcelFileDescriptor, SpeechConfig speechConfig, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    _Parcel.writeTypedObject(parcelObtain, voice, 0);
                    if (charSequence != null) {
                        parcelObtain.writeInt(1);
                        TextUtils.writeToParcel(charSequence, parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    _Parcel.writeTypedObject(parcelObtain, parcelFileDescriptor, 0);
                    _Parcel.writeTypedObject(parcelObtain, speechConfig, 0);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongInterface(iSynthesisCallback);
                    this.mRemote.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.samsung.android.sivs.p073ai.sdkcommon.tts.ITextToSpeechService
            public int synthesizeWithSpeechConfig(String str, int i11, Voice voice, CharSequence charSequence, SpeechConfig speechConfig, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITextToSpeechService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    _Parcel.writeTypedObject(parcelObtain, voice, 0);
                    if (charSequence != null) {
                        parcelObtain.writeInt(1);
                        TextUtils.writeToParcel(charSequence, parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    _Parcel.writeTypedObject(parcelObtain, speechConfig, 0);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStrongInterface(iSynthesisCallback);
                    this.mRemote.transact(22, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ITextToSpeechService.DESCRIPTOR);
        }

        public static ITextToSpeechService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ITextToSpeechService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ITextToSpeechService)) ? new Proxy(iBinder) : (ITextToSpeechService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(ITextToSpeechService.DESCRIPTOR);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(ITextToSpeechService.DESCRIPTOR);
                return true;
            }
            switch (i11) {
                case 1:
                    List<String> supportLocales = getSupportLocales(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStringList(supportLocales);
                    return true;
                case 2:
                    List<String> availableLocales = getAvailableLocales(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStringList(availableLocales);
                    return true;
                case 3:
                    List<Voice> voices = getVoices(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, voices, 1);
                    return true;
                case 4:
                    List<Voice> voicesWithLocale = getVoicesWithLocale(parcel.readString(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.writeTypedList(parcel2, voicesWithLocale, 1);
                    return true;
                case 5:
                    Voice voice = getVoice(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, voice, 1);
                    return true;
                case 6:
                    int iIsLanguageAvailable = isLanguageAvailable(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iIsLanguageAvailable);
                    return true;
                case 7:
                    int iCreateSynthesizer = createSynthesizer(parcel.readString(), parcel.readInt(), ISynthesizerInitCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iCreateSynthesizer);
                    return true;
                case 8:
                    int iReleaseSynthesizer = releaseSynthesizer(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iReleaseSynthesizer);
                    return true;
                case 9:
                    int voice2 = setVoice(parcel.readString(), parcel.readInt(), (Voice) _Parcel.readTypedObject(parcel, Voice.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(voice2);
                    return true;
                case 10:
                    int iSpeak = speak(parcel.readString(), parcel.readInt(), (Voice) _Parcel.readTypedObject(parcel, Voice.CREATOR), (CharSequence) _Parcel.readTypedObject(parcel, TextUtils.CHAR_SEQUENCE_CREATOR), parcel.readInt(), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR), parcel.readString(), ISynthesisCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iSpeak);
                    return true;
                case 11:
                    int iSynthesize = synthesize(parcel.readString(), parcel.readInt(), (Voice) _Parcel.readTypedObject(parcel, Voice.CREATOR), (CharSequence) _Parcel.readTypedObject(parcel, TextUtils.CHAR_SEQUENCE_CREATOR), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR), parcel.readString(), ISynthesisCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iSynthesize);
                    return true;
                case 12:
                    int iSynthesizeToFile = synthesizeToFile(parcel.readString(), parcel.readInt(), (Voice) _Parcel.readTypedObject(parcel, Voice.CREATOR), (CharSequence) _Parcel.readTypedObject(parcel, TextUtils.CHAR_SEQUENCE_CREATOR), (ParcelFileDescriptor) _Parcel.readTypedObject(parcel, ParcelFileDescriptor.CREATOR), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR), parcel.readString(), ISynthesisCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iSynthesizeToFile);
                    return true;
                case 13:
                    int iStop = stop(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStop);
                    return true;
                case 14:
                    int availableSynthesizerCount = getAvailableSynthesizerCount(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(availableSynthesizerCount);
                    return true;
                case 15:
                    int iCreateCustomVoiceSynthesizer = createCustomVoiceSynthesizer(parcel.readString(), parcel.readInt(), ISynthesizerInitCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iCreateCustomVoiceSynthesizer);
                    return true;
                case 16:
                    List<String> availableCustomVoiceLocales = getAvailableCustomVoiceLocales(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStringList(availableCustomVoiceLocales);
                    return true;
                case 17:
                    List<String> supportCustomVoiceLocales = getSupportCustomVoiceLocales(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeStringList(supportCustomVoiceLocales);
                    return true;
                case 18:
                    int iRemoveCustomVoice = removeCustomVoice(parcel.readString(), parcel.readInt(), (Voice) _Parcel.readTypedObject(parcel, Voice.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(iRemoveCustomVoice);
                    return true;
                case 19:
                    int iRenameCustomVoice = renameCustomVoice(parcel.readString(), parcel.readInt(), (Voice) _Parcel.readTypedObject(parcel, Voice.CREATOR), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iRenameCustomVoice);
                    return true;
                case 20:
                    String customVoicePackageName = getCustomVoicePackageName(parcel.readString(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(customVoicePackageName);
                    return true;
                case 21:
                    int iSpeakWithSpeechConfig = speakWithSpeechConfig(parcel.readString(), parcel.readInt(), (Voice) _Parcel.readTypedObject(parcel, Voice.CREATOR), (CharSequence) _Parcel.readTypedObject(parcel, TextUtils.CHAR_SEQUENCE_CREATOR), parcel.readInt(), (SpeechConfig) _Parcel.readTypedObject(parcel, SpeechConfig.CREATOR), parcel.readString(), ISynthesisCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iSpeakWithSpeechConfig);
                    return true;
                case 22:
                    int iSynthesizeWithSpeechConfig = synthesizeWithSpeechConfig(parcel.readString(), parcel.readInt(), (Voice) _Parcel.readTypedObject(parcel, Voice.CREATOR), (CharSequence) _Parcel.readTypedObject(parcel, TextUtils.CHAR_SEQUENCE_CREATOR), (SpeechConfig) _Parcel.readTypedObject(parcel, SpeechConfig.CREATOR), parcel.readString(), ISynthesisCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iSynthesizeWithSpeechConfig);
                    return true;
                case 23:
                    int iSynthesizeToFileWithSpeechConfig = synthesizeToFileWithSpeechConfig(parcel.readString(), parcel.readInt(), (Voice) _Parcel.readTypedObject(parcel, Voice.CREATOR), (CharSequence) _Parcel.readTypedObject(parcel, TextUtils.CHAR_SEQUENCE_CREATOR), (ParcelFileDescriptor) _Parcel.readTypedObject(parcel, ParcelFileDescriptor.CREATOR), (SpeechConfig) _Parcel.readTypedObject(parcel, SpeechConfig.CREATOR), parcel.readString(), ISynthesisCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iSynthesizeToFileWithSpeechConfig);
                    return true;
                case 24:
                    int iCreateSystemSynthesizer = createSystemSynthesizer(parcel.readString(), parcel.readInt(), ISynthesizerInitCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iCreateSystemSynthesizer);
                    return true;
                case 25:
                    int iCreateCloudSynthesizer = createCloudSynthesizer(parcel.readString(), parcel.readInt(), ISynthesizerInitCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iCreateCloudSynthesizer);
                    return true;
                case 26:
                    int iChangePlaybackSpeed = changePlaybackSpeed(parcel.readString(), parcel.readInt(), parcel.readFloat());
                    parcel2.writeNoException();
                    parcel2.writeInt(iChangePlaybackSpeed);
                    return true;
                case 27:
                    int iCreatePrivateCloudSynthesizer = createPrivateCloudSynthesizer(parcel.readString(), parcel.readInt(), ISynthesizerInitCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iCreatePrivateCloudSynthesizer);
                    return true;
                default:
                    return super.onTransact(i11, parcel, parcel2, i12);
            }
        }
    }

    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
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

    int changePlaybackSpeed(String str, int i11, float f11) throws RemoteException;

    int createCloudSynthesizer(String str, int i11, ISynthesizerInitCallback iSynthesizerInitCallback) throws RemoteException;

    int createCustomVoiceSynthesizer(String str, int i11, ISynthesizerInitCallback iSynthesizerInitCallback) throws RemoteException;

    int createPrivateCloudSynthesizer(String str, int i11, ISynthesizerInitCallback iSynthesizerInitCallback) throws RemoteException;

    int createSynthesizer(String str, int i11, ISynthesizerInitCallback iSynthesizerInitCallback) throws RemoteException;

    int createSystemSynthesizer(String str, int i11, ISynthesizerInitCallback iSynthesizerInitCallback) throws RemoteException;

    List<String> getAvailableCustomVoiceLocales(String str, int i11) throws RemoteException;

    List<String> getAvailableLocales(String str, int i11) throws RemoteException;

    int getAvailableSynthesizerCount(String str, int i11) throws RemoteException;

    String getCustomVoicePackageName(String str, int i11, String str2) throws RemoteException;

    List<String> getSupportCustomVoiceLocales(String str, int i11) throws RemoteException;

    List<String> getSupportLocales(String str, int i11) throws RemoteException;

    Voice getVoice(String str, int i11, String str2, String str3, String str4) throws RemoteException;

    List<Voice> getVoices(String str, int i11) throws RemoteException;

    List<Voice> getVoicesWithLocale(String str, int i11, String str2) throws RemoteException;

    int isLanguageAvailable(String str, int i11, String str2, String str3, String str4) throws RemoteException;

    int releaseSynthesizer(String str, int i11) throws RemoteException;

    int removeCustomVoice(String str, int i11, Voice voice) throws RemoteException;

    int renameCustomVoice(String str, int i11, Voice voice, String str2) throws RemoteException;

    int setVoice(String str, int i11, Voice voice) throws RemoteException;

    int speak(String str, int i11, Voice voice, CharSequence charSequence, int i12, Bundle bundle, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException;

    int speakWithSpeechConfig(String str, int i11, Voice voice, CharSequence charSequence, int i12, SpeechConfig speechConfig, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException;

    int stop(String str, int i11) throws RemoteException;

    int synthesize(String str, int i11, Voice voice, CharSequence charSequence, Bundle bundle, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException;

    int synthesizeToFile(String str, int i11, Voice voice, CharSequence charSequence, ParcelFileDescriptor parcelFileDescriptor, Bundle bundle, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException;

    int synthesizeToFileWithSpeechConfig(String str, int i11, Voice voice, CharSequence charSequence, ParcelFileDescriptor parcelFileDescriptor, SpeechConfig speechConfig, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException;

    int synthesizeWithSpeechConfig(String str, int i11, Voice voice, CharSequence charSequence, SpeechConfig speechConfig, String str2, ISynthesisCallback iSynthesisCallback) throws RemoteException;
}
