package com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.AbstractC3874f0;
import p083d4.AbstractC3898n0;
import p612zf.RunnableC13130b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"com/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/ViewTableResultViewDialog$configCallbacks$1", "Landroid/content/ComponentCallbacks;", "densityDpi", "", "fontScale", "", "onConfigurationChanged", "", "newConfig", "Landroid/content/res/Configuration;", "onLowMemory", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ViewTableResultViewDialog$configCallbacks$1 implements ComponentCallbacks {
    private final int densityDpi;
    private final float fontScale;
    final /* synthetic */ ViewTableResultViewDialog this$0;

    public ViewTableResultViewDialog$configCallbacks$1(ViewTableResultViewDialog viewTableResultViewDialog) {
        this.this$0 = viewTableResultViewDialog;
        this.densityDpi = viewTableResultViewDialog.ctx.getResources().getConfiguration().densityDpi;
        this.fontScale = viewTableResultViewDialog.ctx.getResources().getConfiguration().fontScale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConfigurationChanged$lambda$0(ViewTableResultViewDialog viewTableResultViewDialog) {
        viewTableResultViewDialog.applyPaneMode();
        viewTableResultViewDialog.applyTableAreaLayout();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        AbstractC6405j.m14278f(newConfig, "newConfig");
        if (newConfig.densityDpi != this.densityDpi || newConfig.fontScale != this.fontScale) {
            super/*j.h0*/.dismiss();
            return;
        }
        this.this$0.applyStatusBarVisibility();
        FrameLayout frameLayout = this.this$0.root;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3874f0.m11267b(frameLayout);
        this.this$0.pane.post(new RunnableC13130b(this.this$0, 1));
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }
}
