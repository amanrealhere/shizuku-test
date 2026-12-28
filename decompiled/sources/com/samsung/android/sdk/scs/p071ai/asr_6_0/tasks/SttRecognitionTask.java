package com.samsung.android.sdk.scs.p071ai.asr_6_0.tasks;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.scs.p069ai.sdkcommon.asr.DialogInfo;
import com.samsung.android.scs.p069ai.sdkcommon.asr.IRecognitionListener;
import com.samsung.android.scs.p069ai.sdkcommon.asr.ISpeechRecognizer;
import com.samsung.android.sdk.scs.p071ai.asr.ASRLog;
import com.samsung.android.sdk.scs.p071ai.asr.p072io.NullOutputStream;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.C2962a;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.C2963b;
import com.samsung.android.sdk.scs.p071ai.asr_6_0.RecognitionConfig;
import com.samsung.android.sdk.scs.p071ai.asr_6_0.SpeechRecognitionListener;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class SttRecognitionTask extends RecognitionTask<String> {
    private static final SpeechRecognitionListener ignoreResult = new SpeechRecognitionListener() { // from class: com.samsung.android.sdk.scs.ai.asr_6_0.tasks.SttRecognitionTask.1
        @Override // com.samsung.android.sdk.scs.p071ai.asr_6_0.SpeechRecognitionListener
        public void onError(int i11, String str, Bundle bundle) {
        }

        @Override // com.samsung.android.sdk.scs.p071ai.asr_6_0.SpeechRecognitionListener
        public void onPartialResults(String str, Bundle bundle) {
        }

        @Override // com.samsung.android.sdk.scs.p071ai.asr_6_0.SpeechRecognitionListener
        public void onResults(String str, Bundle bundle) {
        }
    };
    private final String TAG;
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

        @Override // com.samsung.android.scs.p069ai.sdkcommon.asr.IRecognitionListener
        public void onError(Bundle bundle) {
            String string = bundle.getString("error_message");
            int i11 = bundle.getInt("error_code");
            ASRLog.secure(this.TAG, "onError", this.root, bundle);
            this.root.onError(i11, string, new Bundle());
            this.complete.accept(string);
        }

        @Override // com.samsung.android.scs.p069ai.sdkcommon.asr.IRecognitionListener
        public void onPartialResults(Bundle bundle) {
            bundle.setClassLoader(DialogInfo.class.getClassLoader());
            ASRLog.secure(this.TAG, "onPartialResults", this.root, bundle);
            this.root.onPartialResults(bundle.getString("result"), bundle);
        }

        @Override // com.samsung.android.scs.p069ai.sdkcommon.asr.IRecognitionListener
        public void onResults(Bundle bundle) {
            bundle.setClassLoader(DialogInfo.class.getClassLoader());
            String string = bundle.getString("result");
            ASRLog.secure(this.TAG, "onResults", this.root, bundle);
            this.root.onResults(string, bundle);
            this.complete.accept("done:" + Optional.ofNullable(string).map(new C2963b(2)).orElse(0));
        }

        public void release() {
            ASRLog.m8691i(this.TAG, "release listener", this.root);
            this.root = SttRecognitionTask.ignoreResult;
        }
    }

    public SttRecognitionTask(RecognitionConfig recognitionConfig, InputStream inputStream, SpeechRecognitionListener speechRecognitionListener) {
        String str = "SttTask6.0@" + hashCode();
        this.TAG = str;
        this.dest = new AtomicReference<>(new NullOutputStream());
        Log.e(str, "create task");
        this.config = recognitionConfig;
        this.inputStream = inputStream;
        this.listener = new ListenerWrapper(str, speechRecognitionListener, new C2962a(1, this));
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

    private Bundle parseError(int i11, String str, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt("error_code", i11);
        bundle2.putString("error_message", str);
        return bundle2;
    }

    private boolean prepare() {
        try {
            if (this.listener == null) {
                Log.e(this.TAG, "listener is not valid");
                return false;
            }
            this.mRecognizer = this.mService.create(new Bundle());
            Bundle bundle = new Bundle();
            bundle.putSerializable("locale", this.config.getLocale());
            bundle.putInt("connection_type", this.config.getConnectionType().getTypeInt());
            bundle.putBoolean("enabled_partial", this.config.enabledPartialResult());
            bundle.putBoolean("enabled_audio_compression", this.config.isEnabledAudioCompression());
            bundle.putBoolean("enabled_censor", this.config.isCensored());
            bundle.putInt("server_type", this.config.getServerType());
            bundle.putParcelable("app_server_type", this.config.getServerInfo());
            bundle.putBoolean("enable_speaker_diarisation", this.config.isSpeakerDiarisation());
            bundle.putIntegerArrayList("dict_type", new ArrayList<>((Collection) this.config.getDictationTypes().stream().map(new C2976a()).collect(Collectors.toList())));
            Log.i(this.TAG, "prepared started");
            boolean zPrepare = this.mRecognizer.prepare(bundle);
            Log.i(this.TAG, "prepared : " + zPrepare);
            return zPrepare;
        } catch (RemoteException e2) {
            handleInternalError(e2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void taskCompleted(String str) {
        Optional optionalOfNullable;
        C2977b c2977b;
        if (isComplete()) {
            Log.w(this.TAG, "task already completed");
            return;
        }
        try {
            Log.e(this.TAG, "taskCompleted : " + str);
            complete(str);
            ISpeechRecognizer iSpeechRecognizer = this.mRecognizer;
            if (iSpeechRecognizer != null) {
                iSpeechRecognizer.release();
            }
            this.mRecognizer = null;
            optionalOfNullable = Optional.ofNullable(this.listener);
            c2977b = new C2977b();
        } catch (Exception e2) {
            handleInternalError(e2);
            this.mRecognizer = null;
            optionalOfNullable = Optional.ofNullable(this.listener);
            c2977b = new C2977b();
        } finally {
            this.mRecognizer = null;
            Optional.ofNullable(this.listener).ifPresent(new C2977b());
            this.listener = null;
        }
        optionalOfNullable.ifPresent(c2977b);
    }

    private void writeToPipe(ParcelFileDescriptor parcelFileDescriptor, InputStream inputStream) {
        AtomicReference<OutputStream> atomicReference;
        NullOutputStream nullOutputStream;
        int i11;
        ASRLog.m8691i(this.TAG, "writeToPipe started ", Optional.ofNullable(inputStream).map(new C2963b(1)).orElse(-1));
        long j11 = 0;
        try {
            try {
                ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptor);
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
                                autoCloseOutputStream.write(bArr, 0, i11);
                                j11 += (long) i11;
                                if (j11 - j12 > 10000) {
                                    break;
                                }
                            }
                        }
                        Log.i(this.TAG, "writeToPipe written " + j11);
                    }
                    autoCloseOutputStream.close();
                    Log.i(this.TAG, "writeToPipe done " + j11);
                    atomicReference = this.dest;
                    nullOutputStream = new NullOutputStream();
                    atomicReference.set(nullOutputStream);
                } catch (Throwable th2) {
                    try {
                        autoCloseOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException | InterruptedException e2) {
                handleInternalError(e2);
                Log.i(this.TAG, "writeToPipe done 0");
                atomicReference = this.dest;
                nullOutputStream = new NullOutputStream();
            }
        } catch (Throwable th4) {
            Log.i(this.TAG, "writeToPipe done 0");
            this.dest.set(new NullOutputStream());
            throw th4;
        }
    }

    @Override // com.samsung.android.sdk.scs.p071ai.asr_6_0.tasks.RecognitionTask
    public void cancel() {
        Log.e(this.TAG, Contract.COMMAND_ID_CANCEL);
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
                Log.i(this.TAG, "input stream closed");
            } catch (Throwable th2) {
                Log.i(this.TAG, "input stream closed");
                throw th2;
            }
        }
        try {
            try {
                this.dest.get().close();
            } catch (Exception e12) {
                Log.w(this.TAG, "close dest stream has error but ignored. " + e12.getMessage());
            }
        } finally {
            Log.i(this.TAG, "dest stream closed");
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
                Log.e(this.TAG, "execute");
                ParcelFileDescriptor[] parcelFileDescriptorArrCreateReliablePipe = ParcelFileDescriptor.createReliablePipe();
                ISpeechRecognizer iSpeechRecognizer = this.mRecognizer;
                if (iSpeechRecognizer == null) {
                    throw new Exception("Recognizer is not ready.");
                }
                if (!iSpeechRecognizer.write(parcelFileDescriptorArrCreateReliablePipe[0], this.listener)) {
                    parcelFileDescriptorArrCreateReliablePipe[1].closeWithError("Start Error");
                }
                writeToPipe(parcelFileDescriptorArrCreateReliablePipe[1], this.inputStream);
                this.inputStream = null;
            } catch (Exception e2) {
                handleInternalError(e2);
                this.inputStream = null;
            }
        } catch (Throwable th2) {
            this.inputStream = null;
            throw th2;
        }
    }

    public void release() {
        taskCompleted("release");
    }

    private Bundle parseError(int i11, String str) {
        return parseError(i11, str, new Bundle());
    }
}
