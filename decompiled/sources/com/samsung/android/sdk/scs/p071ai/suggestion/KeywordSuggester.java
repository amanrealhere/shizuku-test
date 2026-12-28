package com.samsung.android.sdk.scs.p071ai.suggestion;

import android.content.Context;
import com.samsung.android.sdk.scs.base.tasks.Task;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class KeywordSuggester {
    private static final String TAG = "ScsApi@KeywordSuggester";
    private Context mContext;
    private SuggestionProviderExecutor mProviderExecutor;

    public KeywordSuggester(Context context) {
        this.mContext = context;
        this.mProviderExecutor = new SuggestionProviderExecutor(context);
    }

    public Task<List<Keyword>> suggest(KeywordSuggestionType keywordSuggestionType, int i11, boolean z9) {
        KeywordSuggestionRunnable keywordSuggestionRunnable = new KeywordSuggestionRunnable(this.mContext, keywordSuggestionType, i11, z9);
        this.mProviderExecutor.execute(keywordSuggestionRunnable);
        return keywordSuggestionRunnable.getTask();
    }
}
