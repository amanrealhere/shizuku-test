package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import af.C0244b;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarTextSearchButton;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/BasicTextButton;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarTextSearchButton extends BasicTextButton {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f11215g = 0;

    /* JADX INFO: renamed from: b */
    public final Context f11216b;

    /* JADX INFO: renamed from: c */
    public final int f11217c = R.drawable.aiassist_toolbar_search_magnifyingglass;

    /* JADX INFO: renamed from: d */
    public final int f11218d = R.string.vision_text_extract_text;

    /* JADX INFO: renamed from: e */
    public final LoggerBase f11219e;

    /* JADX INFO: renamed from: f */
    public final C0244b f11220f;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarTextSearchButton$Companion;", "", "<init>", "()V", "SEARCH_URL_PREFIX", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public ToolbarTextSearchButton(Context context) {
        this.f11216b = context;
        Logger.f13199a.getClass();
        this.f11219e = Logger.Companion.m6513b("ToolbarTextSearchButton");
        this.f11220f = new C0244b(26);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: a */
    public final Integer mo5783a(boolean z9) {
        return Integer.valueOf(R.color.capsule_background);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getF11217c() {
        return this.f11217c;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getF11218d() {
        return this.f11218d;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: h */
    public final void mo5790h() {
        this.f11219e.mo6509a("text data is not initialized", new Object[0]);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.google.com/search?q=" + Uri.encode("")));
        intent.addCategory("android.intent.category.BROWSABLE");
        this.f11216b.startActivity(Intent.createChooser(intent, null));
        this.f11220f.getClass();
    }
}
