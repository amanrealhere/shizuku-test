package com.samsung.android.app.smartcapture.smartselect.preview;

import ai.ViewOnClickListenerC0262e;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import java.io.File;
import java.util.function.BiConsumer;
import p021ay.C0915p1;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.smartselect.preview.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2599d implements BiConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ShapePreviewActivity f16104a;

    public /* synthetic */ C2599d(ShapePreviewActivity shapePreviewActivity) {
        this.f16104a = shapePreviewActivity;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        TextData textData = (TextData) obj;
        Boolean bool = (Boolean) obj2;
        final ShapePreviewActivity shapePreviewActivity = this.f16104a;
        C0915p1 c0915p1 = shapePreviewActivity.f16042R3.f16119c;
        if (c0915p1 == null || c0915p1.isCancelled() || textData == null) {
            return;
        }
        shapePreviewActivity.f16041Q3.setVisibility(0);
        final LottieAnimationView lottieAnimationView = (LottieAnimationView) shapePreviewActivity.findViewById(R.id.animation_view);
        View viewFindViewById = shapePreviewActivity.f16041Q3.findViewById(R.id.vision_text_button);
        Resources resources = shapePreviewActivity.f15934a.getResources();
        ViewHelper.m6760g(viewFindViewById, resources.getDimension(R.dimen.vision_text_button_radius), resources.getColor(R.color.capture_standalone_background, null));
        ScaleAnimation scaleAnimationM6758e = ViewHelper.m6758e(0L);
        scaleAnimationM6758e.setAnimationListener(new Animation.AnimationListener() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity.5
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                lottieAnimationView.m3558d();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                if (ShapePreviewActivity.this.f16038N3) {
                    lottieAnimationView.setAnimation("ic_text_scan_dark.json");
                }
            }
        });
        viewFindViewById.startAnimation(scaleAnimationM6758e);
        lottieAnimationView.f6763e.f42764b.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                lottieAnimationView.setVisibility(8);
                ShapePreviewActivity.this.findViewById(R.id.vision_text_icon).setVisibility(0);
            }
        });
        viewFindViewById.findViewById(R.id.vision_text_button).setOnClickListener(new ViewOnClickListenerC0262e(shapePreviewActivity, textData, MediaUtils.m6434d(shapePreviewActivity, new File(shapePreviewActivity.f15952s)), bool, 1));
    }
}
