package com.samsung.android.app.sdk.deepsky.textextraction.translate;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0004¨\u0006\u0013À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslateLanguageListener;", "", "", "onCodeClicked", "()V", "onSwapClicked", "onCloseClicked", "", "isSourceLanguage", "onAddLanguagesClicked", "(Z)V", "", "onDeviceLangCode", "isRecentlyUsedLanguage", "onSourceSelected", "(Ljava/lang/String;Z)V", "onTargetSelected", "onSourceExpanded", "onTargetExpanded", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface TranslateLanguageListener {
    default void onAddLanguagesClicked(boolean isSourceLanguage) {
    }

    default void onCloseClicked() {
    }

    void onCodeClicked();

    void onSourceExpanded();

    default void onSourceSelected(String onDeviceLangCode, boolean isRecentlyUsedLanguage) {
        AbstractC6405j.m14278f(onDeviceLangCode, "onDeviceLangCode");
    }

    default void onSwapClicked() {
    }

    void onTargetExpanded();

    default void onTargetSelected(String onDeviceLangCode, boolean isRecentlyUsedLanguage) {
        AbstractC6405j.m14278f(onDeviceLangCode, "onDeviceLangCode");
    }
}
