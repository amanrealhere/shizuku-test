package com.samsung.android.app.smartcapture.smartselect.preview;

import android.content.Context;
import android.graphics.Path;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import bw.C1219i;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.solutionadapter.image.lasso.SPenScrapLibraryWrapper;
import com.samsung.android.view.animation.SineInOut33;
import java.util.ArrayList;
import java.util.HashMap;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class AutoShapeController {

    /* JADX INFO: renamed from: a */
    public final Context f15851a;

    /* JADX INFO: renamed from: b */
    public final View f15852b;

    /* JADX INFO: renamed from: c */
    public boolean f15853c = false;

    public AutoShapeController(View view) {
        this.f15852b = view;
        this.f15851a = view.getContext();
    }

    /* JADX INFO: renamed from: a */
    public final Path m7659a(SPenScrapLibraryWrapper sPenScrapLibraryWrapper, int i11) {
        Path pathM8098a;
        sPenScrapLibraryWrapper.getClass();
        this.f15853c = (i11 == 0 || i11 == 2 || i11 == 3) ? false : true;
        if (i11 == 0) {
            HashMap map = DeviceUtils.f12964a;
            if (((int) TypedValue.applyDimension(1, 1.0f, this.f15851a.getResources().getDisplayMetrics())) <= 1) {
                Log.m6501a("SPenScrapLibraryWrapper", "enhancePath : Device has low resolution screen. Using original crop path..");
                pathM8098a = C1219i.m2922r((ArrayList) sPenScrapLibraryWrapper.f17058a.f5119b, false);
            } else {
                pathM8098a = sPenScrapLibraryWrapper.m8098a(0);
            }
        } else if (i11 != 2) {
            pathM8098a = i11 != 3 ? sPenScrapLibraryWrapper.m8098a(0) : sPenScrapLibraryWrapper.m8098a(3);
        } else {
            pathM8098a = sPenScrapLibraryWrapper.m8098a(2);
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "get enhancePath from library, shapeMode = ", " , antiAliasing = ");
        sbM19444j.append(this.f15853c);
        android.util.Log.d("AutoShapeToolbarController", sbM19444j.toString());
        return pathM8098a;
    }

    /* JADX INFO: renamed from: b */
    public final void m7660b() {
        View view = this.f15852b;
        if (view.getVisibility() == 0) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f15851a, R.anim.preview_toolbar_fade_out);
            animationLoadAnimation.setInterpolator(new SineInOut33());
            view.setVisibility(8);
            view.startAnimation(animationLoadAnimation);
        }
    }
}
