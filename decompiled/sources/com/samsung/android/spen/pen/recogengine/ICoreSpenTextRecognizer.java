package com.samsung.android.spen.pen.recogengine;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterTypeConst;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001:\u0004\u001a\u001b\u001c\u001dJ\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H&J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\bH&J\b\u0010\u0018\u001a\u00020\bH&J\b\u0010\u0019\u001a\u00020\bH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/ICoreSpenTextRecognizer;", "", "supportedLanguages", "", "", "getSupportedLanguages", "()[Ljava/lang/String;", "setLanguage", "", "language", "setRecognitionType", "type", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenTextRecognizer$RecognitionType;", "setRecognitionMode", "mode", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenTextRecognizer$RecognitionMode;", "addStroke", "x", "", "y", "requestRecognition", "listener", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenTextRecognizer$ICoreRecognitionListener;", "clearStrokes", Contract.COMMAND_ID_CANCEL, ExtensionConst.VALUE_SCS_OP_CLOSE, "RecognitionMode", "RecognitionType", "ICoreRecognitionListener", "ICoreRecognitionResult", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenTextRecognizer {

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/ICoreSpenTextRecognizer$ICoreRecognitionListener;", "", "onResult", "", IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS, "", "result", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenTextRecognizer$ICoreRecognitionResult;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface ICoreRecognitionListener {
        void onResult(int status, ICoreRecognitionResult result);
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\r\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/ICoreSpenTextRecognizer$ICoreRecognitionResult;", "", "candidates", "", "", "<init>", "([Ljava/lang/CharSequence;)V", "getCandidates", "()[Ljava/lang/CharSequence;", "[Ljava/lang/CharSequence;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class ICoreRecognitionResult {
        private final CharSequence[] candidates;

        public ICoreRecognitionResult(CharSequence[] candidates) {
            AbstractC6405j.m14278f(candidates, "candidates");
            this.candidates = candidates;
        }

        public final CharSequence[] getCandidates() {
            return this.candidates;
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/ICoreSpenTextRecognizer$RecognitionMode;", "", "<init>", "(Ljava/lang/String;I)V", "OVERLAY", "CHARACTER", "MULTI_LINE", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum RecognitionMode {
        OVERLAY,
        CHARACTER,
        MULTI_LINE;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/ICoreSpenTextRecognizer$RecognitionType;", "", "<init>", "(Ljava/lang/String;I)V", "TEXT_PLAIN", ParameterTypeConst.TYPE_NUMBER, "PHONE", "EMAIL", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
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

    void addStroke(float[] x2, float[] y6);

    void cancel();

    void clearStrokes();

    void close();

    String[] getSupportedLanguages();

    void requestRecognition(ICoreRecognitionListener listener) throws SpenIncorrectUsageException;

    void setLanguage(String language);

    void setRecognitionMode(RecognitionMode mode);

    void setRecognitionType(RecognitionType type);
}
