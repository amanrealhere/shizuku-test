package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.content.Context;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.TextButtonToggleController;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarTextToggleButton;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/BasicTextButton;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarTextToggleButton extends BasicTextButton {

    /* JADX INFO: renamed from: b */
    public final TextButtonToggleController f11227b;

    /* JADX INFO: renamed from: c */
    public final int f11228c = R.drawable.icon_extract_text;

    /* JADX INFO: renamed from: d */
    public final int f11229d = R.string.vision_text_extract_text;

    public ToolbarTextToggleButton(Context context, TextButtonToggleController textButtonToggleController) {
        this.f11227b = textButtonToggleController;
        Logger.f13199a.getClass();
        Logger.Companion.m6513b("ToolbarTextToggleButton");
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: a */
    public final Integer mo5783a(boolean z9) {
        if (z9) {
            return null;
        }
        return Integer.valueOf(R.color.toolbar_text_capsule_background);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: b */
    public final int mo5784b(boolean z9) {
        return z9 ? R.drawable.ai_select_button_toggle_on_background : R.drawable.ai_select_toolbar_icon_background;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getF11228c() {
        return this.f11228c;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getF11229d() {
        return this.f11229d;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: h */
    public final void mo5790h() throws Throwable {
        this.f11227b.m5650b(false);
    }
}
