package com.samsung.android.sdk.scs.p071ai.text.category;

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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class SimilarityRunnable extends TaskRunnable<List<DocumentSimilarity>> {
    private static final String TAG = "ScsApi@SimilarityRunnable";
    private DocumentCategoryClassifier.ClassifyOptions mOptions;
    private TextServiceExecutor mServiceExecutor;
    private String mSourceText;
    private ArrayList<String> mTargetTextList;

    public SimilarityRunnable(TextServiceExecutor textServiceExecutor) {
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
        bundle.putString(TextConst.KEY_PARAM_COUNTRY, this.mOptions.getCountry());
        bundle.putString(TextConst.KEY_PARAM_SOURCE_STRING, this.mSourceText);
        bundle.putStringArrayList(TextConst.KEY_PARAM_TARGET_STRING_LIST, this.mTargetTextList);
        Bundle bundleCall = textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_CATEGORY_SIMILARITY, (String) null, bundle);
        if (bundleCall == null) {
            Log.m9291e(TAG, "DocumentCategoryClassifier.isSimilar(). ContentResolver result is null!!");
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
        boolean[] booleanArray = bundleCall.getBooleanArray(TextConst.KEY_DOCUMENT_SIMILARITY_ARRAY);
        double[] doubleArray = bundleCall.getDoubleArray(TextConst.KEY_DOCUMENT_SIMILARITY_SCORE_ARRAY);
        if (booleanArray == null || doubleArray == null) {
            Log.m9291e(TAG, "null!! similarityList: " + Arrays.toString(booleanArray) + ", similarityScoreList: " + Arrays.toString(doubleArray));
            AbstractC2834b.m8505v(StatusCodes.ERROR, "bundle content is null", this.mSource);
            return;
        }
        int length = booleanArray.length;
        if (length != doubleArray.length) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(length, "unexpected size!!! : ", " vs ");
            sbM19444j.append(doubleArray.length);
            Log.m9291e(TAG, sbM19444j.toString());
            AbstractC2834b.m8505v(StatusCodes.ERROR, "list size mismatched", this.mSource);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < length; i12++) {
            DocumentSimilarity documentSimilarity = new DocumentSimilarity();
            documentSimilarity.setSimilarity(booleanArray[i12]);
            documentSimilarity.setScore(doubleArray[i12]);
            arrayList.add(documentSimilarity);
        }
        this.mSource.setResult((TResult) arrayList);
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_TEXT_GET_DOCUMENT_CATEGORY";
    }

    public void setOptions(DocumentCategoryClassifier.ClassifyOptions classifyOptions) {
        this.mOptions = classifyOptions;
        if (classifyOptions.getLanguage() == null) {
            classifyOptions.setLanguage(Locale.getDefault().getLanguage());
        }
    }

    public void setSourceText(String str) {
        this.mSourceText = str;
    }

    public void setTargetTextList(ArrayList<String> arrayList) {
        this.mTargetTextList = arrayList;
    }
}
