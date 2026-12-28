package com.samsung.android.spen.pen.recogengine;

import af.C0254l;
import android.content.Context;
import android.content.pm.PackageManager;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterTypeConst;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.handwriting.Recognizer;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 &2\u00020\u0001:\u0005\"#$%&B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fJ\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aJ\u000e\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u0010J\u0006\u0010 \u001a\u00020\u0010J\u0006\u0010!\u001a\u00020\u0010R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006'"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/SpenTextRecognizer;", "", "context", "Landroid/content/Context;", "createPluginObject", "", "<init>", "(Landroid/content/Context;Z)V", "coreImpl", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenTextRecognizer;", "supportedLanguages", "", "", "getSupportedLanguages", "()[Ljava/lang/String;", "setLanguage", "", "language", "setRecognitionType", "type", "Lcom/samsung/android/spen/pen/recogengine/SpenTextRecognizer$RecognitionType;", "setRecognitionMode", "mode", "Lcom/samsung/android/spen/pen/recogengine/SpenTextRecognizer$RecognitionMode;", "addStroke", "x", "", "y", "requestRecognition", "listener", "Lcom/samsung/android/spen/pen/recogengine/SpenTextRecognizer$RecognitionListener;", "clearStrokes", Contract.COMMAND_ID_CANCEL, ExtensionConst.VALUE_SCS_OP_CLOSE, "RecognitionMode", "RecognitionType", "RecognitionListener", "Result", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenTextRecognizer {
    public static final int STATUS_SUCCESS = 0;
    private final ICoreSpenTextRecognizer coreImpl;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/SpenTextRecognizer$RecognitionListener;", "", "onResult", "", IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS, "", "result", "Lcom/samsung/android/spen/pen/recogengine/SpenTextRecognizer$Result;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface RecognitionListener {
        void onResult(int status, Result result);
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/SpenTextRecognizer$RecognitionMode;", "", "<init>", "(Ljava/lang/String;I)V", "OVERLAY", "CHARACTER", "MULTI_LINE", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum RecognitionMode {
        OVERLAY,
        CHARACTER,
        MULTI_LINE;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/SpenTextRecognizer$RecognitionType;", "", "<init>", "(Ljava/lang/String;I)V", "TEXT_PLAIN", ParameterTypeConst.TYPE_NUMBER, "PHONE", "EMAIL", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum RecognitionType {
        TEXT_PLAIN,
        NUMBER,
        PHONE,
        EMAIL;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\r\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/SpenTextRecognizer$Result;", "", "candidates", "", "", "<init>", "([Ljava/lang/CharSequence;)V", "getCandidates", "()[Ljava/lang/CharSequence;", "[Ljava/lang/CharSequence;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Result {
        private final CharSequence[] candidates;

        public Result(CharSequence[] candidates) {
            AbstractC6405j.m14278f(candidates, "candidates");
            this.candidates = candidates;
        }

        public final CharSequence[] getCandidates() {
            return this.candidates;
        }
    }

    public SpenTextRecognizer(Context context, boolean z9) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        AbstractC6405j.m14278f(context, "context");
        SpenLoader spenLoader = SpenLoader.INSTANCE;
        spenLoader.ensureCoreRuntime(context);
        Recognizer.initialize(context);
        ICoreSpenTextRecognizer iCoreSpenTextRecognizerCreateSpenTextRecognizer = spenLoader.createSpenTextRecognizer(context, z9);
        if (iCoreSpenTextRecognizerCreateSpenTextRecognizer == null) {
            throw new IllegalStateException("Text recognizer core is not available");
        }
        this.coreImpl = iCoreSpenTextRecognizerCreateSpenTextRecognizer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestRecognition$lambda$2(RecognitionListener recognitionListener, int i11, ICoreSpenTextRecognizer.ICoreRecognitionResult iCoreRecognitionResult) {
        recognitionListener.onResult(i11, iCoreRecognitionResult != null ? new Result(iCoreRecognitionResult.getCandidates()) : null);
    }

    public final void addStroke(float[] x2, float[] y6) {
        AbstractC6405j.m14278f(x2, "x");
        AbstractC6405j.m14278f(y6, "y");
        this.coreImpl.addStroke(x2, y6);
    }

    public final void cancel() {
        this.coreImpl.cancel();
    }

    public final void clearStrokes() {
        this.coreImpl.clearStrokes();
    }

    public final void close() {
        this.coreImpl.close();
    }

    public final String[] getSupportedLanguages() {
        return this.coreImpl.getSupportedLanguages();
    }

    public final void requestRecognition(RecognitionListener listener) throws SpenIncorrectUsageException {
        AbstractC6405j.m14278f(listener, "listener");
        try {
            this.coreImpl.requestRecognition(new C0254l(21, listener));
        } catch (SpenIncorrectUsageException e2) {
            throw e2;
        } catch (IllegalArgumentException e11) {
            throw new SpenIncorrectUsageException(e11.getMessage(), e11);
        } catch (IllegalStateException e12) {
            throw new SpenIncorrectUsageException(e12.getMessage(), e12);
        }
    }

    public final void setLanguage(String language) {
        AbstractC6405j.m14278f(language, "language");
        this.coreImpl.setLanguage(language);
    }

    public final void setRecognitionMode(RecognitionMode mode) {
        AbstractC6405j.m14278f(mode, "mode");
        this.coreImpl.setRecognitionMode(ICoreSpenTextRecognizer.RecognitionMode.valueOf(mode.name()));
    }

    public final void setRecognitionType(RecognitionType type) {
        AbstractC6405j.m14278f(type, "type");
        this.coreImpl.setRecognitionType(ICoreSpenTextRecognizer.RecognitionType.valueOf(type.name()));
    }
}
