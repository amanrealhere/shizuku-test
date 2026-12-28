package com.samsung.android.sdk.scs.p071ai.suggestion;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.suggestion.SuggestionConst;
import com.samsung.android.sdk.scs.base.ResultException;
import com.samsung.android.sdk.scs.base.StatusCodes;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.ArrayList;
import java.util.List;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class KeywordSuggestionRunnable extends TaskRunnable<List<Keyword>> {
    private static final String TAG = "ScsApi@KeywordSuggestionRunnable";
    private Context mContext;
    private int mCount;
    private boolean mIsLocationGranted;
    private KeywordSuggestionType mSuggestionType;

    public KeywordSuggestionRunnable(Context context, KeywordSuggestionType keywordSuggestionType, int i11, boolean z9) {
        this.mContext = context;
        this.mSuggestionType = keywordSuggestionType;
        this.mCount = i11;
        this.mIsLocationGranted = z9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Log.m9289d(TAG, "run");
        Bundle bundle = new Bundle();
        bundle.putInt(SuggestionConst.KEY_PARAM_COUNT, this.mCount);
        bundle.putBoolean(SuggestionConst.KEY_PARAM_LOCATION_ACCESS, this.mIsLocationGranted);
        bundle.putString(SuggestionConst.KEY_PARAM_CLIENT, this.mSuggestionType.getType());
        try {
            Bundle bundleCall = this.mContext.getContentResolver().call(Uri.parse(SuggestionConst.URI_STRING), SuggestionConst.METHOD_SUGGEST, (String) null, bundle);
            if (bundleCall == null) {
                Log.m9291e(TAG, "returnBundle is null");
                AbstractC2834b.m8505v(5, "returnBundle is null", this.mSource);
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
            ArrayList<String> stringArrayList = bundleCall.getStringArrayList(SuggestionConst.KEY_QUERY_STRING_LIST);
            ArrayList<String> stringArrayList2 = bundleCall.getStringArrayList(SuggestionConst.KEY_TAG_TYPE_LIST);
            if (stringArrayList == null || stringArrayList2 == null) {
                Log.m9291e(TAG, "null!! queryStringList: " + stringArrayList + ", tagTypeList: " + stringArrayList2);
                AbstractC2834b.m8505v(StatusCodes.ERROR, "bundle content is null", this.mSource);
                return;
            }
            int size = stringArrayList.size();
            if (size != stringArrayList2.size()) {
                StringBuilder sbM19444j = AbstractC10177l0.m19444j(size, "unexpected size!!! : ", " vs ");
                sbM19444j.append(stringArrayList2.size());
                Log.m9291e(TAG, sbM19444j.toString());
                AbstractC2834b.m8505v(StatusCodes.ERROR, "list size mismatched", this.mSource);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i12 = 0; i12 < size; i12++) {
                arrayList.add(new Keyword(stringArrayList.get(i12), stringArrayList2.get(i12)));
            }
            this.mSource.setResult((TResult) arrayList);
        } catch (IllegalArgumentException e2) {
            Log.m9291e(TAG, e2.toString() + ", Cannot call suggestion provider");
            this.mSource.setException(e2);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_SUGGESTION_SUGGEST_KEYWORD";
    }
}
