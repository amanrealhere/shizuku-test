package com.samsung.android.app.smartcapture.aiassist.translate.contextual;

import com.samsung.android.app.smartcapture.aiassist.controller.state.WindowState;
import kotlin.Metadata;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/contextual/ContextualTranslationWindowManager;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ContextualTranslationWindowManager {

    /* JADX INFO: renamed from: a */
    public final C4410q1 f12412a;

    /* JADX INFO: renamed from: b */
    public final C4410q1 f12413b;

    /* JADX INFO: renamed from: c */
    public final ContextualTranslateFlexManager f12414c;

    public ContextualTranslationWindowManager(ContextualTranslationActivity contextualTranslationActivity, ContextualTranslationActivity contextualTranslationActivity2) {
        C4410q1 c4410q1M11836c = AbstractC4374e1.m11836c(WindowState.IsWritingAssistInVisible.f11835a);
        this.f12412a = c4410q1M11836c;
        this.f12413b = c4410q1M11836c;
        this.f12414c = new ContextualTranslateFlexManager(contextualTranslationActivity, contextualTranslationActivity2);
    }
}
