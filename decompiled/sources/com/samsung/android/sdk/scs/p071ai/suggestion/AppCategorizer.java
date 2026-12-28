package com.samsung.android.sdk.scs.p071ai.suggestion;

import android.content.Context;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AppCategorizer {
    private static final String TAG = "AppCategorizer";
    private Context mContext;
    private SuggestionProviderExecutor mProviderExecutor;

    public AppCategorizer(Context context) {
        this.mContext = context;
        this.mProviderExecutor = new SuggestionProviderExecutor(context);
    }

    public Task<List<String>> getAppCategories(List<String> list) {
        Log.m9293i(TAG, "getAppCategories() executed");
        AppCategorizationRunnable appCategorizationRunnable = new AppCategorizationRunnable(this.mContext);
        appCategorizationRunnable.setPackageNames(list);
        this.mProviderExecutor.execute(appCategorizationRunnable);
        return appCategorizationRunnable.getTask();
    }

    public Task<List<AppCategoryResult>> getAppCategoryDetails(List<String> list) {
        Log.m9293i(TAG, "getAppCategoryDetails() executed");
        AppCategoryDetailsRunnable appCategoryDetailsRunnable = new AppCategoryDetailsRunnable(this.mContext);
        appCategoryDetailsRunnable.setPackageNames(list);
        this.mProviderExecutor.execute(appCategoryDetailsRunnable);
        return appCategoryDetailsRunnable.getTask();
    }
}
