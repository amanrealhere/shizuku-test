package com.samsung.android.sdk.scs.p071ai.asr.tasks;

import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.BuildConfig;
import com.samsung.android.sdk.scs.p071ai.asr.ASRLog;
import com.samsung.android.sdk.scs.p071ai.asr.RecognitionConfig;
import com.samsung.android.sdk.scs.p071ai.asr.SpeechRecognitionListener;
import com.samsung.android.sdk.scs.p071ai.asr.p072io.NullOutputStream;
import com.samsung.android.sdk.scs.p071ai.asr.safety.WatchDog;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.DialogInfo;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.IRecognitionListener;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.ISpeechRecognizer;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.SpeechRecognitionConst;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class SttRecognitionTask extends RecognitionTask<String> {
    private static final long TIMEOUT_WRITE = TimeUnit.SECONDS.toMillis(30);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final SpeechRecognitionListener ignoreResult = new SpeechRecognitionListener() { // from class: com.samsung.android.sdk.scs.ai.asr.tasks.SttRecognitionTask.1
        @Override // com.samsung.android.sdk.scs.p071ai.asr.SpeechRecognitionListener
        public void onError(int i11, String str, Bundle bundle) {
        }

        @Override // com.samsung.android.sdk.scs.p071ai.asr.SpeechRecognitionListener
        public void onPartialResults(String str, Bundle bundle) {
        }

        @Override // com.samsung.android.sdk.scs.p071ai.asr.SpeechRecognitionListener
        public void onResults(String str, Bundle bundle) {
        }
    };
    private final String callerPackage;
    private final RecognitionConfig config;
    private final AtomicReference<OutputStream> dest;
    private InputStream inputStream;
    private ListenerWrapper listener;
    private ISpeechRecognizer mRecognizer;

    public static class ListenerWrapper extends IRecognitionListener.Stub {
        private final String TAG;
        private final Consumer<String> complete;
        private SpeechRecognitionListener root;

        public ListenerWrapper(String str, SpeechRecognitionListener speechRecognitionListener, Consumer<String> consumer) {
            this.TAG = str;
            this.root = speechRecognitionListener;
            this.complete = consumer;
        }

        /* JADX WARN: Code duplicated, block: B:41:0x009b  */
        /* JADX WARN: Code duplicated, block: B:44:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        private Bundle checkFileUriResult(Bundle bundle) throws Throwable {
            final Bundle bundle2;
            Exception e2;
            Throwable th2;
            loadClassesBeforeAccess(bundle);
            if (!bundle.containsKey(SpeechRecognitionConst.Key.LARGE_RESULT_PFD)) {
                return bundle;
            }
            try {
                try {
                    ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundle.getParcelable(SpeechRecognitionConst.Key.LARGE_RESULT_PFD, ParcelFileDescriptor.class);
                    try {
                        try {
                            ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
                            try {
                                int iAvailable = autoCloseInputStream.available();
                                ASRLog.m8691i(this.TAG, "checkFileUriResult", Integer.valueOf(iAvailable));
                                byte[] bArr = new byte[iAvailable];
                                autoCloseInputStream.read(bArr, 0, iAvailable);
                                Parcel parcelObtain = Parcel.obtain();
                                parcelObtain.unmarshall(bArr, 0, iAvailable);
                                parcelObtain.setDataPosition(0);
                                bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain);
                                try {
                                    loadClassesBeforeAccess(bundle2);
                                    parcelObtain.recycle();
                                    if (ASRLog.isDevelop) {
                                        bundle2.keySet().forEach(new Consumer() { // from class: com.samsung.android.sdk.scs.ai.asr.tasks.e
                                            @Override // java.util.function.Consumer
                                            public final void accept(Object obj) {
                                                this.f18322a.lambda$checkFileUriResult$0(bundle2, (String) obj);
                                            }
                                        });
                                    }
                                    autoCloseInputStream.close();
                                    if (parcelFileDescriptor == null) {
                                        return bundle2;
                                    }
                                    parcelFileDescriptor.close();
                                    return bundle2;
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    try {
                                        autoCloseInputStream.close();
                                    } catch (Throwable th4) {
                                        th2.addSuppressed(th4);
                                    }
                                    throw th2;
                                }
                            } catch (Throwable th5) {
                                bundle2 = bundle;
                                th2 = th5;
                            }
                        } catch (Throwable th6) {
                            bundle2 = bundle;
                            th = th6;
                            if (parcelFileDescriptor != null) {
                                try {
                                    parcelFileDescriptor.close();
                                } catch (Throwable th7) {
                                    th.addSuppressed(th7);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        if (parcelFileDescriptor != null) {
                            parcelFileDescriptor.close();
                        }
                        throw th;
                    }
                } catch (Exception e11) {
                    e2 = e11;
                    ASRLog.m8690e(this.TAG, "failed to check FileUriResult", e2.getMessage());
                    if (ASRLog.isDevelop) {
                        e2.printStackTrace();
                    }
                    return bundle2;
                }
            } catch (Exception e12) {
                bundle2 = bundle;
                e2 = e12;
                ASRLog.m8690e(this.TAG, "failed to check FileUriResult", e2.getMessage());
                if (ASRLog.isDevelop) {
                    e2.printStackTrace();
                }
                return bundle2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$checkFileUriResult$0(Bundle bundle, String str) {
            ASRLog.m8691i(this.TAG, "FileUriResult", str, bundle.get(str));
        }

        private void loadClassesBeforeAccess(Bundle bundle) {
            bundle.setClassLoader(DialogInfo.class.getClassLoader());
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.asr.IRecognitionListener
        public void onError(Bundle bundle) {
            String string = bundle.getString("error_message");
            int i11 = bundle.getInt("error_code");
            ASRLog.secure(this.TAG, "onError", this.root, bundle);
            this.root.onError(i11, string, new Bundle());
            this.complete.accept(string);
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.asr.IRecognitionListener
        public void onPartialResults(Bundle bundle) throws Throwable {
            loadClassesBeforeAccess(bundle);
            Bundle bundleCheckFileUriResult = checkFileUriResult(bundle);
            if (bundleCheckFileUriResult.containsKey(SpeechRecognitionConst.Key.RET_PROGRESS)) {
                int i11 = bundleCheckFileUriResult.getInt(SpeechRecognitionConst.Key.RET_PROGRESS);
                Bundle bundle2 = bundleCheckFileUriResult.getBundle(SpeechRecognitionConst.Key.RET_PROGRESS_EXTRA);
                ASRLog.secure(this.TAG, "onProgressUpdate", this.root, bundleCheckFileUriResult);
                this.root.onProgressUpdate(i11, bundle2);
                return;
            }
            Bundle bundle3 = bundleCheckFileUriResult.getBundle(SpeechRecognitionConst.Key.EXTRA_RESULT);
            if (bundle3 != null && bundle3.containsKey(SpeechRecognitionConst.Key.RET_LOCALE_CHANGED)) {
                Locale locale = (Locale) bundle3.getSerializable(SpeechRecognitionConst.Key.RET_LOCALE_CHANGED, Locale.class);
                ASRLog.secure(this.TAG, "onLocaleChanged", this.root, bundleCheckFileUriResult);
                this.root.onLocaleChanged(locale, bundle3);
                return;
            }
            try {
                ASRLog.secure(this.TAG, "onPartialResults", this.root, bundleCheckFileUriResult);
                this.root.onPartialResults(bundleCheckFileUriResult.getString("result"), bundleCheckFileUriResult);
            } catch (Exception e2) {
                ASRLog.m8690e(this.TAG, "Failed to handle result", e2.getMessage());
                if (ASRLog.isDevelop) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.samsung.android.sivs.p073ai.sdkcommon.asr.IRecognitionListener
        public void onResults(Bundle bundle) throws Throwable {
            loadClassesBeforeAccess(bundle);
            Bundle bundleCheckFileUriResult = checkFileUriResult(bundle);
            String string = bundleCheckFileUriResult.getString("result");
            try {
                ASRLog.secure(this.TAG, "onResults", this.root, bundleCheckFileUriResult);
                this.root.onResults(string, bundleCheckFileUriResult);
                this.complete.accept("done:" + Optional.ofNullable(string).map(new C2963b(2)).orElse(0));
            } catch (Exception e2) {
                ASRLog.m8690e(this.TAG, "Failed to handle result", e2.getMessage());
                e2.printStackTrace();
            }
        }

        public void release() {
            ASRLog.m8691i(this.TAG, "release listener!!", this.root);
            this.root = SttRecognitionTask.ignoreResult;
        }
    }

    public class SafeCloser<T extends AutoCloseable> implements AutoCloseable {
        private final T closable;

        public /* synthetic */ SafeCloser(SttRecognitionTask sttRecognitionTask, ParcelFileDescriptor parcelFileDescriptor) {
            this(parcelFileDescriptor);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public T get() {
            return this.closable;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            T t5 = this.closable;
            if (t5 != null) {
                try {
                    AbstractC0073a.m174z(t5);
                } catch (Exception e2) {
                    ASRLog.m8691i(SttRecognitionTask.this.TAG, "close error but ignored", this.closable, e2.getMessage());
                }
            }
        }

        private SafeCloser(T t5) {
            this.closable = t5;
        }
    }

    public SttRecognitionTask(RecognitionConfig recognitionConfig, InputStream inputStream, String str, SpeechRecognitionListener speechRecognitionListener) {
        super("SttTask");
        this.dest = new AtomicReference<>(new NullOutputStream());
        this.config = recognitionConfig;
        this.callerPackage = str;
        this.inputStream = inputStream;
        this.listener = new ListenerWrapper(this.TAG, speechRecognitionListener, new C2962a(0, this));
        Log.m9293i(this.TAG, "create task");
    }

    private Bundle configToBundle(RecognitionConfig recognitionConfig) {
        Bundle bundle = new Bundle();
        if (recognitionConfig.hasExtras()) {
            bundle.putAll(recognitionConfig.getExtras());
        }
        bundle.putSerializable("locale", recognitionConfig.getLocale());
        bundle.putInt("connection_type", recognitionConfig.getConnectionType().getTypeInt());
        bundle.putBoolean("enabled_partial", recognitionConfig.enabledPartialResult());
        bundle.putBoolean("enabled_audio_compression", recognitionConfig.isEnabledAudioCompression());
        bundle.putBoolean("enabled_censor", recognitionConfig.isCensored());
        bundle.putBoolean(SpeechRecognitionConst.Key.ENABLE_PROGRESS, recognitionConfig.needProgress());
        bundle.putInt("server_type", recognitionConfig.getServerType());
        bundle.putParcelable("app_server_type", recognitionConfig.getServerInfo());
        bundle.putBoolean("enable_speaker_diarisation", recognitionConfig.isSpeakerDiarisation());
        bundle.putInt(SpeechRecognitionConst.Key.SD_NOTIFY_INTERVAL_TIME, recognitionConfig.getSdNotifyIntervalTime());
        bundle.putInt(SpeechRecognitionConst.Key.SD_RECORDING_TYPE, recognitionConfig.getSdRecordingType().getTypeInt());
        bundle.putIntegerArrayList("dict_type", new ArrayList<>((Collection) recognitionConfig.getDictationTypes().stream().map(new C2963b(0)).collect(Collectors.toList())));
        bundle.putSerializable(SpeechRecognitionConst.Key.TARGET_LOCALE, recognitionConfig.getTargetLocale());
        bundle.putLong(SpeechRecognitionConst.Key.VOICE_FILTER_ID, recognitionConfig.getVoiceFilterId());
        bundle.putBoolean(SpeechRecognitionConst.Key.ENABLED_DETAILED_SEGMENT, recognitionConfig.isEnabledDetailedSegment());
        bundle.putBoolean(SpeechRecognitionConst.Key.ENABLED_OVERLAPPED_SPEAKER_DIARISATION, recognitionConfig.getEnableOverlappedSpeakerDiarisation());
        bundle.putLong(SpeechRecognitionConst.Key.AUDIO_DURATION_MILLIS, recognitionConfig.getAudioInfo().getDurationMillis());
        ASRLog.secure(this.TAG, "configToBundle", bundle);
        return bundle;
    }

    private void handleInternalError(Exception exc) {
        ListenerWrapper listenerWrapper;
        boolean zIsCancelled = isCancelled();
        ASRLog.m8690e(this.TAG, AbstractC10177l0.m19440f(exc, "handleInternalError :: "), Boolean.valueOf(zIsCancelled));
        setError(exc);
        if (zIsCancelled || (listenerWrapper = this.listener) == null) {
            return;
        }
        listenerWrapper.onError(parseError(4, exc.getMessage()));
    }

    private void internalRelease() {
        Optional optionalOfNullable;
        C2964c c2964c;
        try {
            ISpeechRecognizer iSpeechRecognizer = this.mRecognizer;
            if (iSpeechRecognizer != null) {
                iSpeechRecognizer.release();
                Log.m9293i(this.TAG, "release completed");
            }
            this.mRecognizer = null;
            optionalOfNullable = Optional.ofNullable(this.listener);
            c2964c = new C2964c();
        } catch (Exception e2) {
            ASRLog.m8692w(this.TAG, "some error on internalRelease", e2.getMessage());
            this.mRecognizer = null;
            optionalOfNullable = Optional.ofNullable(this.listener);
            c2964c = new C2964c();
        } finally {
            this.mRecognizer = null;
            Optional.ofNullable(this.listener).ifPresent(new C2964c());
            this.listener = null;
        }
        optionalOfNullable.ifPresent(c2964c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$writeToPipe$0(OutputStream outputStream) {
        if (!ASRLog.isDevelop) {
            ASRLog.m8692w(this.TAG, "watch dog occurs but ignored. ", Long.valueOf(TIMEOUT_WRITE));
            return;
        }
        ASRLog.m8690e(this.TAG, "close pipe by watchDog ", Long.valueOf(TIMEOUT_WRITE));
        try {
            outputStream.close();
        } catch (IOException unused) {
        }
    }

    private Bundle parseError(int i11, String str, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt("error_code", i11);
        bundle2.putString("error_message", str);
        return bundle2;
    }

    private boolean prepare() {
        try {
            if (this.listener == null) {
                Log.m9294w(this.TAG, "listener is not valid");
                return false;
            }
            Bundle bundle = new Bundle();
            bundle.putString(SpeechRecognitionConst.Key.INFO_SDK_VERSION, BuildConfig.VERSION_NAME);
            bundle.putString(SpeechRecognitionConst.Key.INFO_SDK_TYPE, "release");
            bundle.putString("caller_package", this.callerPackage);
            bundle.putString(SpeechRecognitionConst.Key.INFO_CREATE_CALL_TIMESTRING, LocalDateTime.now().format(formatter));
            bundle.putLong(SpeechRecognitionConst.Key.INFO_CREATE_CALL_TIMESTAMP, System.currentTimeMillis());
            bundle.putInt(SpeechRecognitionConst.Key.INFO_API_LEVEL, SpeechRecognitionConst.VERSION.intValue());
            this.mRecognizer = this.mService.create(bundle);
            Log.m9293i(this.TAG, "prepared started");
            boolean zPrepare = this.mRecognizer.prepare(configToBundle(this.config));
            Log.m9293i(this.TAG, "prepared : " + zPrepare);
            return zPrepare;
        } catch (Exception e2) {
            handleInternalError(e2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void taskCompleted(String str) {
        try {
            if (isComplete()) {
                Log.m9294w(this.TAG, "task already completed");
            } else {
                try {
                    Log.m9293i(this.TAG, "taskCompleted : " + str);
                    complete(str);
                } catch (Exception e2) {
                    handleInternalError(e2);
                }
            }
            internalRelease();
        } catch (Throwable th2) {
            internalRelease();
            throw th2;
        }
    }

    private void writeToPipe(ParcelFileDescriptor parcelFileDescriptor, InputStream inputStream) {
        AtomicReference<OutputStream> atomicReference;
        NullOutputStream nullOutputStream;
        int i11;
        ASRLog.m8691i(this.TAG, "writeToPipe started ", Optional.ofNullable(inputStream).map(new C2963b(1)).orElse(-1));
        long j11 = 0;
        try {
            try {
                try {
                    final ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptor);
                    try {
                        WatchDog watchDogCreate = WatchDog.create();
                        try {
                            byte[] bArr = new byte[320];
                            this.dest.set(autoCloseOutputStream);
                            loop0: while (true) {
                                long j12 = j11;
                                while (true) {
                                    if (isCancelled() || (i11 = inputStream.read(bArr)) == -1) {
                                        break loop0;
                                    }
                                    if (i11 == 0) {
                                        Thread.sleep(10L);
                                    } else {
                                        Closeable closeableWrapBlocking = watchDogCreate.wrapBlocking(new Runnable() { // from class: com.samsung.android.sdk.scs.ai.asr.tasks.d
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                this.f18320a.lambda$writeToPipe$0(autoCloseOutputStream);
                                            }
                                        }, TIMEOUT_WRITE);
                                        try {
                                            autoCloseOutputStream.write(bArr, 0, i11);
                                            if (closeableWrapBlocking != null) {
                                                closeableWrapBlocking.close();
                                            }
                                            j11 += (long) i11;
                                            if (j11 - j12 > 10000) {
                                                break;
                                            }
                                        } catch (Throwable th2) {
                                            if (closeableWrapBlocking != null) {
                                                try {
                                                    closeableWrapBlocking.close();
                                                } catch (Throwable th3) {
                                                    th2.addSuppressed(th3);
                                                }
                                            }
                                            throw th2;
                                        }
                                    }
                                    try {
                                        autoCloseOutputStream.close();
                                    } catch (Throwable th4) {
                                        th.addSuppressed(th4);
                                    }
                                    throw th;
                                }
                                Log.m9293i(this.TAG, "writeToPipe written " + j11);
                            }
                            this.mRecognizer.prepare(configToBundle(this.config));
                            Thread.sleep(200L);
                            if (watchDogCreate != null) {
                                watchDogCreate.close();
                            }
                            autoCloseOutputStream.close();
                            Log.m9293i(this.TAG, "writeToPipe done " + j11);
                            atomicReference = this.dest;
                            nullOutputStream = new NullOutputStream();
                            atomicReference.set(nullOutputStream);
                        } catch (Throwable th5) {
                            if (watchDogCreate != null) {
                                try {
                                    watchDogCreate.close();
                                } catch (Throwable th6) {
                                    th5.addSuppressed(th6);
                                }
                            }
                            throw th5;
                        }
                    } catch (Throwable th7) {
                        autoCloseOutputStream.close();
                        throw th7;
                    }
                } catch (IOException | InterruptedException e2) {
                    handleInternalError(e2);
                    Log.m9293i(this.TAG, "writeToPipe done 0");
                    atomicReference = this.dest;
                    nullOutputStream = new NullOutputStream();
                }
            } catch (RemoteException e11) {
                throw new RuntimeException(e11);
            }
        } catch (Throwable th8) {
            Log.m9293i(this.TAG, "writeToPipe done 0");
            this.dest.set(new NullOutputStream());
            throw th8;
        }
    }

    @Override // com.samsung.android.sdk.scs.p071ai.asr.tasks.RecognitionTask
    public void cancel() {
        Log.m9293i(this.TAG, Contract.COMMAND_ID_CANCEL);
        super.cancel();
        ISpeechRecognizer iSpeechRecognizer = this.mRecognizer;
        if (iSpeechRecognizer != null) {
            try {
                iSpeechRecognizer.cancel();
            } catch (RemoteException e2) {
                handleInternalError(e2);
            }
        }
        InputStream inputStream = this.inputStream;
        if (inputStream != null) {
            try {
                try {
                    inputStream.close();
                } catch (Exception e11) {
                    handleInternalError(e11);
                }
                Log.m9293i(this.TAG, "input stream closed");
            } catch (Throwable th2) {
                Log.m9293i(this.TAG, "input stream closed");
                throw th2;
            }
        }
        try {
            try {
                this.dest.get().close();
            } catch (Exception e12) {
                Log.m9294w(this.TAG, "close dest stream has error but ignored. " + e12.getMessage());
            }
            Log.m9293i(this.TAG, "dest stream closed");
            release();
        } catch (Throwable th3) {
            Log.m9293i(this.TAG, "dest stream closed");
            throw th3;
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        try {
            try {
                if (!prepare()) {
                    setError(new Exception("Prepare Failed!!"));
                    ListenerWrapper listenerWrapper = this.listener;
                    if (listenerWrapper != null) {
                        listenerWrapper.onError(new Bundle());
                    }
                    this.inputStream = null;
                    return;
                }
                Log.m9293i(this.TAG, "execute");
                if (this.mRecognizer == null) {
                    throw new Exception("Recognizer is not ready.");
                }
                ParcelFileDescriptor[] parcelFileDescriptorArrCreateReliablePipe = ParcelFileDescriptor.createReliablePipe();
                SafeCloser safeCloser = new SafeCloser(this, parcelFileDescriptorArrCreateReliablePipe[0]);
                try {
                    ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorArrCreateReliablePipe[1];
                    try {
                        if (!this.mRecognizer.write((ParcelFileDescriptor) safeCloser.get(), this.listener)) {
                            parcelFileDescriptor.closeWithError("Start Error");
                            parcelFileDescriptor.close();
                            safeCloser.close();
                            this.inputStream = null;
                            return;
                        }
                        writeToPipe(parcelFileDescriptor, this.inputStream);
                        if (parcelFileDescriptor != null) {
                            parcelFileDescriptor.close();
                        }
                        safeCloser.close();
                        this.inputStream = null;
                    } catch (Throwable th2) {
                        if (parcelFileDescriptor != null) {
                            try {
                                parcelFileDescriptor.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        safeCloser.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (Exception e2) {
                handleInternalError(e2);
                this.inputStream = null;
            }
        } catch (Throwable th6) {
            this.inputStream = null;
            throw th6;
        }
    }

    public void release() {
        taskCompleted("release");
    }

    @Override // com.samsung.android.sdk.scs.p071ai.asr.tasks.RecognitionTask
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{caller='");
        return AbstractC0073a.m167s(sb2, this.callerPackage, "'}");
    }

    private Bundle parseError(int i11, String str) {
        return parseError(i11, str, new Bundle());
    }
}
