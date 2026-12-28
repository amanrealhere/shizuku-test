package com.samsung.android.sdk.scs.p071ai.suggestion;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.suggestion.AppCategoryDetail;
import com.samsung.android.scs.p069ai.sdkcommon.suggestion.SuggestionConst;
import com.samsung.android.sdk.scs.base.ResultException;
import com.samsung.android.sdk.scs.base.StatusCodes;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AppCategoryDetailsRunnable extends TaskRunnable<List<AppCategoryResult>> {
    private static final String TAG = "AppCategoryDetailsRunnable";
    private List<AppCategoryResult> mAppCategoryResult;
    private Context mContext;
    private ArrayList<String> mPackageNames = new ArrayList<>();

    public AppCategoryDetailsRunnable(Context context) {
        this.mContext = context;
    }

    private void generateResult(List<AppCategoryDetail> list) {
        for (AppCategoryDetail appCategoryDetail : list) {
            AppCategoryResult appCategoryResultCreate = AppCategoryResult.create();
            appCategoryResultCreate.setPackageName(appCategoryDetail.getPackageName());
            appCategoryResultCreate.setCategoryString(appCategoryDetail.getCategoryString());
            appCategoryResultCreate.setCategoryId(appCategoryDetail.getCategoryId());
            this.mAppCategoryResult.add(appCategoryResultCreate);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        Log.m9293i(TAG, "execute() called");
        ContentResolver contentResolver = this.mContext.getContentResolver();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList(SuggestionConst.KEY_PACKAGE_NAMES, this.mPackageNames);
        Bundle bundleCall = contentResolver.call(Uri.parse(SuggestionConst.URI_STRING), SuggestionConst.METHOD_SUGGEST_APP_CATEGORY_DETAILS, (String) null, bundle);
        if (bundleCall == null) {
            Log.m9291e(TAG, "getAppCategories ContentResolver result is null!!");
            AbstractC2834b.m8505v(5, "ContentResolver is null", this.mSource);
            return;
        }
        bundleCall.setClassLoader(AppCategoryDetail.class.getClassLoader());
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
        ArrayList parcelableArrayList = bundleCall.getParcelableArrayList(SuggestionConst.KEY_RESULT_SUGGEST_APP_CATEGORY_DETAILS);
        if (parcelableArrayList != null) {
            this.mAppCategoryResult = new ArrayList();
            generateResult(parcelableArrayList);
            this.mSource.setResult((TResult) this.mAppCategoryResult);
        } else {
            Log.m9291e(TAG, "null!! result: " + parcelableArrayList);
            AbstractC2834b.m8505v(StatusCodes.ERROR, "bundle content is null", this.mSource);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_SUGGESTION_SUGGEST_APP_CATEGORY_DETAILS";
    }

    public void setPackageNames(List<String> list) {
        this.mPackageNames.addAll(list);
    }
}
