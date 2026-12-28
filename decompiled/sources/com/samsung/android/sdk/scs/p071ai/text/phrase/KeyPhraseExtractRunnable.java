package com.samsung.android.sdk.scs.p071ai.text.phrase;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.scs.base.ResultException;
import com.samsung.android.sdk.scs.base.StatusCodes;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.text.TextServiceExecutor;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPhraseExtractRunnable extends TaskRunnable<List<KeyPhrase>> {
    private static final String TAG = "ScsApi@KeyPhraseExtractRunnable";
    private KeyPhraseExtractor.ExtractOptions mOptions;
    private String mRequestType;
    private TextServiceExecutor mServiceExecutor;
    private String mText;

    public KeyPhraseExtractRunnable(TextServiceExecutor textServiceExecutor, String str) {
        this.mRequestType = str;
        this.mServiceExecutor = textServiceExecutor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
        Bundle bundle = new Bundle();
        bundle.putString("language", this.mOptions.getLanguage());
        bundle.putString(TextConst.KEY_PARAM_REQUEST_TYPE, this.mOptions.getRequestType());
        bundle.putString("actionType", this.mOptions.getActionType());
        bundle.putSerializable(TextConst.KEY_PARAM_USER_TAGS, (Serializable) this.mOptions.getUserTags());
        bundle.putSerializable(TextConst.KEY_PARAM_EXTRA_INFO, (Serializable) this.mOptions.getExtraInfo());
        bundle.putInt(TextConst.KEY_PARAM_TOP_K, this.mOptions.getTopK());
        bundle.putString(TextConst.KEY_PARAM_STRING, this.mText);
        Bundle bundleCall = textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_KEY_PHRASE, (String) null, bundle);
        if (bundleCall == null) {
            Log.m9291e(TAG, "KeyPhraseExtractor.extract(). ContentResolver result is null!!");
            AbstractC2834b.m8505v(5, "ContentResolver result is null", this.mSource);
            return;
        }
        int i11 = bundleCall.getInt("resultCode");
        if (i11 != 1) {
            AbstractC2834b.m8506w(i11, "unexpected resultCode!!! resultCode: ", TAG);
            if (i11 == 500) {
                AbstractC2834b.m8504u(500, this.mSource);
                return;
            } else {
                this.mSource.setException(new ResultException(StatusCodes.ERROR, Integer.toString(i11)));
                return;
            }
        }
        ArrayList<String> stringArrayList = bundleCall.getStringArrayList(TextConst.KEY_PHRASE_TEXT_LIST);
        double[] doubleArray = bundleCall.getDoubleArray(TextConst.KEY_PHRASE_SCORE_ARRAY);
        if (stringArrayList == null || doubleArray == null) {
            Log.m9291e(TAG, "null!! keyPhraseTextList: " + stringArrayList + ", keyPhraseScoreArray: " + Arrays.toString(doubleArray));
            AbstractC2834b.m8505v(StatusCodes.ERROR, "bundle content is null", this.mSource);
            return;
        }
        int size = stringArrayList.size();
        if (size != doubleArray.length) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(size, "unexpected size!!! : ", " vs ");
            sbM19444j.append(doubleArray.length);
            Log.m9291e(TAG, sbM19444j.toString());
            AbstractC2834b.m8505v(StatusCodes.ERROR, "list size mismatched", this.mSource);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < size; i12++) {
            KeyPhrase keyPhrase = new KeyPhrase();
            keyPhrase.setString(stringArrayList.get(i12));
            keyPhrase.setScore(doubleArray[i12]);
            arrayList.add(keyPhrase);
        }
        this.mSource.setResult((TResult) arrayList);
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return KeyPhraseExtractor.RequestType.EVENT_TITLE.name().equals(this.mRequestType) ? "FEATURE_TEXT_GET_KEY_PHRASE_EVENT_TITLE" : "FEATURE_TEXT_GET_KEY_PHRASE";
    }

    public void setOptions(KeyPhraseExtractor.ExtractOptions extractOptions) {
        this.mOptions = extractOptions;
        if (extractOptions.getLanguage() == null) {
            extractOptions.setLanguage(Locale.getDefault().getLanguage());
        }
    }

    public void setText(String str) {
        this.mText = str;
    }
}
