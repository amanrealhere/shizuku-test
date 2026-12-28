package com.samsung.android.app.sdk.deepsky.contract.suggestion;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/SuggestionContract;", "", "<init>", "()V", "EXTRA_SUGGESTION_FROM", "", "EXTRA_SUGGESTION_PACKAGE", "EXTRA_IS_MAIN_ACTION", "EXTRA_CONFIDENCE", "EXTRA_ACTION_INTENT", "EXTRA_CONTEXT", "EXTRA_CONTEXT_CHANGED", "TYPE_ACTION_RULE", "TYPE_ACTION_PATTERN", "TYPE_APP_RULE", "TYPE_APP_PATTERN", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SuggestionContract {
    public static final String EXTRA_ACTION_INTENT = "extra_action_intent";
    public static final String EXTRA_CONFIDENCE = "extra_confidence";
    public static final String EXTRA_CONTEXT = "extra_context";
    public static final String EXTRA_CONTEXT_CHANGED = "extra_context_changed";
    public static final String EXTRA_IS_MAIN_ACTION = "extra_is_main_action";
    public static final String EXTRA_SUGGESTION_FROM = "extra_suggestion_from";
    public static final String EXTRA_SUGGESTION_PACKAGE = "extra_suggestion_package";
    public static final SuggestionContract INSTANCE = new SuggestionContract();
    public static final String TYPE_ACTION_PATTERN = "type_action_pattern";
    public static final String TYPE_ACTION_RULE = "type_action_rule";
    public static final String TYPE_APP_PATTERN = "type_app_pattern";
    public static final String TYPE_APP_RULE = "type_app_rule";

    private SuggestionContract() {
    }
}
