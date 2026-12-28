package com.samsung.android.app.smartcapture.smartselect.preview;

import android.animation.Animator;
import android.content.Intent;
import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.pkg.ShareUtils;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import java.io.File;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.smartselect.preview.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2598c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16102a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16103b;

    public /* synthetic */ RunnableC2598c(int i11, Object obj) {
        this.f16102a = i11;
        this.f16103b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strM6411m;
        int i11 = this.f16102a;
        Object obj = this.f16103b;
        switch (i11) {
            case 0:
                GifPreviewActivity gifPreviewActivity = GifPreviewActivity.this;
                gifPreviewActivity.m7699z();
                Uri uriM6435e = MediaUtils.m6435e(gifPreviewActivity, new File(gifPreviewActivity.f15869i3));
                Log.m6501a("GifPreviewActivity", "Share " + uriM6435e);
                if (uriM6435e == null) {
                    Log.m6501a("GifPreviewActivity", "PrepareShareAndPostExecute uri is null");
                    strM6411m = null;
                } else {
                    strM6411m = FileUtils.m6411m(gifPreviewActivity.f15934a, uriM6435e);
                }
                ShareUtils.f13322a.getClass();
                Intent intentM6562b = ShareUtils.Companion.m6562b(uriM6435e, "image/gif", 268435459);
                if (!DeviceUtils.m6303a0(gifPreviewActivity.f15934a)) {
                    intentM6562b.putExtra("more_actions_quick_connect", 1);
                }
                if (!gifPreviewActivity.f15872l3.isCancelled()) {
                    gifPreviewActivity.startActivity(ShareUtils.Companion.m6561a(intentM6562b, null, "smart_select_preview", null, strM6411m));
                }
                break;
            default:
                final ShapePreviewActivity shapePreviewActivity = (ShapePreviewActivity) obj;
                shapePreviewActivity.f16052j3.m6701e(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity.2
                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        ShapePreviewActivity shapePreviewActivity2 = ShapePreviewActivity.this;
                        if (!shapePreviewActivity2.f15917O2) {
                            if (shapePreviewActivity2.f15953s2) {
                                shapePreviewActivity2.m7735a0();
                            }
                            shapePreviewActivity2.f16035K3 = true;
                        }
                        shapePreviewActivity2.m7715D();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        ((SmartClipMainService) PreviewActivity.f15898c3).m7619l().getDecorView().setVisibility(8);
                    }
                });
                break;
        }
    }
}
