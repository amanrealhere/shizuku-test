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
public class CategoryClassifyRunnable extends TaskRunnable<List<DocumentCategory>> {
    private static final String TAG = "ScsApi@CategoryClassifyRunnable";
    private DocumentCategoryClassifier.ClassifyOptions mOptions;
    private TextServiceExecutor mServiceExecutor;
    private ArrayList<String> mTextList;

    public CategoryClassifyRunnable(TextServiceExecutor textServiceExecutor) {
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
        bundle.putStringArrayList(TextConst.KEY_PARAM_STRING, this.mTextList);
        Bundle bundleCall = textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_CATEGORY_CLASSIFY, (String) null, bundle);
        if (bundleCall == null) {
            Log.m9291e(TAG, "DocumentCategoryClassifier.classify(). ContentResolver result is null!!");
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
        long[] longArray = bundleCall.getLongArray(TextConst.KEY_DOCUMENT_CATEGORY_ID_ARRAY);
        ArrayList<String> stringArrayList = bundleCall.getStringArrayList(TextConst.KEY_DOCUMENT_CATEGORY_NAME_LIST);
        double[] doubleArray = bundleCall.getDoubleArray(TextConst.KEY_DOCUMENT_CATEGORY_SCORE_ARRAY);
        if (longArray == null || stringArrayList == null || doubleArray == null) {
            Log.m9291e(TAG, "null!! categoryIdArray: " + Arrays.toString(longArray) + ", categoryNameList: " + stringArrayList + ", categoryScoreArray: " + Arrays.toString(doubleArray));
            AbstractC2834b.m8505v(StatusCodes.ERROR, "bundle content is null", this.mSource);
            return;
        }
        int length = longArray.length;
        if (length != stringArrayList.size() || length != doubleArray.length) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(length, "unexpected size!!! : ", " vs ");
            sbM19444j.append(stringArrayList.size());
            sbM19444j.append(" vs ");
            sbM19444j.append(doubleArray.length);
            Log.m9291e(TAG, sbM19444j.toString());
            AbstractC2834b.m8505v(StatusCodes.ERROR, "list size mismatched", this.mSource);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < length; i12++) {
            DocumentCategory documentCategory = new DocumentCategory();
            documentCategory.setId(Long.valueOf(longArray[i12]));
            documentCategory.setName(stringArrayList.get(i12));
            documentCategory.setScore(doubleArray[i12]);
            arrayList.add(documentCategory);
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

    public void setTextList(ArrayList<String> arrayList) {
        this.mTextList = arrayList;
    }
}
