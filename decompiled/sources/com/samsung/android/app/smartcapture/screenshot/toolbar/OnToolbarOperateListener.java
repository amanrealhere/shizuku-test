package com.samsung.android.app.smartcapture.screenshot.toolbar;

import android.graphics.Bitmap;
import android.view.KeyEvent;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/toolbar/OnToolbarOperateListener;", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public interface OnToolbarOperateListener {
    /* JADX INFO: renamed from: a */
    boolean mo7311a(boolean z9);

    /* JADX INFO: renamed from: b */
    void mo7312b();

    /* JADX INFO: renamed from: c */
    Bitmap mo7313c();

    /* JADX INFO: renamed from: d */
    boolean mo7314d();

    /* JADX INFO: renamed from: e */
    void mo7315e(int i11);

    /* JADX INFO: renamed from: f */
    void mo7316f();

    /* JADX INFO: renamed from: g */
    void mo7317g(boolean z9);

    /* JADX INFO: renamed from: h */
    void mo7318h();

    void onKeyUp(int i11, KeyEvent keyEvent);
}
