package com.samsung.android.app.smartcapture.smartselect.preview;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.samsung.android.app.smartcapture.baseutil.smartclip.SmartClipAnimator;

/* JADX INFO: loaded from: classes.dex */
public class MoveAnimationSet extends SmartClipAnimator {
    public MoveAnimationSet(Context context) {
        super(context);
        this.f13415d.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.1f, 1.0f));
    }

    /* JADX INFO: renamed from: f */
    public final void m7687f(View view, float f11) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "X", f11);
        this.f13413b = objectAnimatorOfFloat;
        this.f13416e.add(objectAnimatorOfFloat);
    }
}
