package com.samsung.android.app.smartcapture.baseutil.aspectratio;

import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.HapticFeedbackUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.p064ia.support.C2740a;
import com.samsung.android.sesl.visualeffect.lighteffects.transitionlight.C3126c;
import fj.RunnableC4750h;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class AspectRatioTextController {

    /* JADX INFO: renamed from: a */
    public final Context f12869a;

    /* JADX INFO: renamed from: b */
    public View f12870b;

    /* JADX INFO: renamed from: c */
    public View f12871c;

    /* JADX INFO: renamed from: d */
    public Handler f12872d = null;

    /* JADX INFO: renamed from: e */
    public boolean f12873e = true;

    /* JADX INFO: renamed from: f */
    public float f12874f = 1.0f;

    /* JADX INFO: renamed from: g */
    public final RunnableC4750h f12875g = new RunnableC4750h(25, this);

    /* JADX INFO: renamed from: h */
    public String f12876h = "";

    /* JADX INFO: renamed from: i */
    public final HashMap f12877i;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.baseutil.aspectratio.AspectRatioTextController$1 */
    public class C23321 extends HashMap<Float, String> {
    }

    public AspectRatioTextController(Context context) {
        C23321 c23321 = new C23321();
        c23321.put(Float.valueOf(1.0f), "1:1");
        c23321.put(Float.valueOf(1.33f), "4:3");
        c23321.put(Float.valueOf(0.75f), "3:4");
        c23321.put(Float.valueOf(1.78f), "16:9");
        c23321.put(Float.valueOf(0.56f), "9:16");
        c23321.put(Float.valueOf(0.67f), "2:3");
        c23321.put(Float.valueOf(1.5f), "3:2");
        c23321.put(Float.valueOf(0.6f), "3:5");
        c23321.put(Float.valueOf(1.67f), "5:3");
        c23321.put(Float.valueOf(0.8f), "4:5");
        c23321.put(Float.valueOf(1.25f), "5:4");
        c23321.put(Float.valueOf(0.71f), "5:7");
        c23321.put(Float.valueOf(1.4f), "7:5");
        this.f12877i = c23321;
        this.f12869a = context;
    }

    /* JADX INFO: renamed from: a */
    public static void m6211a(AspectRatioTextController aspectRatioTextController, float f11, Map.Entry entry) {
        Log.m6504d("AspectRatioTextController", "currentRatio : " + f11 + " roundedCurrentRatio : " + aspectRatioTextController.f12874f);
        String str = (String) entry.getValue();
        Handler handler = aspectRatioTextController.f12872d;
        RunnableC4750h runnableC4750h = aspectRatioTextController.f12875g;
        handler.removeCallbacks(runnableC4750h);
        View view = aspectRatioTextController.f12871c;
        if (view != null) {
            TextView textView = (TextView) view.findViewById(R.id.aspect_ratio_text_view);
            if (!str.isEmpty()) {
                textView.setText(str);
                if (!aspectRatioTextController.f12876h.equals(str) || aspectRatioTextController.f12873e) {
                    Log.m6501a("AspectRatioTextController", "playSoundVibration");
                    HapticFeedbackUtils.m6372c(aspectRatioTextController.f12869a, VibrationEffect.SemMagnitudeType.TYPE_TOUCH, 49, new VibrationAttributes.Builder().setUsage(18).semAddTag("ALLOWED_IN_BACKGROUND_PROCESS").build());
                    aspectRatioTextController.f12873e = false;
                    aspectRatioTextController.f12876h = str;
                } else {
                    Log.m6506f("AspectRatioTextController", "previousDisplayRatio is same!");
                }
            }
            if (aspectRatioTextController.f12870b.getVisibility() != 0) {
                aspectRatioTextController.f12870b.setVisibility(0);
            }
        }
        aspectRatioTextController.f12872d.postDelayed(runnableC4750h, 1000L);
    }

    /* JADX INFO: renamed from: b */
    public HashMap mo6212b() {
        return this.f12877i;
    }

    /* JADX INFO: renamed from: c */
    public void mo6213c(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f12869a).inflate(R.layout.aspect_ratio_text_view, (ViewGroup) null, false);
        this.f12871c = viewInflate;
        viewGroup.addView(viewInflate, -1, -1);
        View viewFindViewById = this.f12871c.findViewById(R.id.aspect_ratio_view);
        this.f12870b = viewFindViewById;
        viewFindViewById.setVisibility(4);
        this.f12873e = true;
    }

    /* JADX INFO: renamed from: d */
    public void mo6214d(Point point, Point point2) {
    }

    /* JADX INFO: renamed from: e */
    public void mo6215e() {
        View view = this.f12870b;
        Context context = this.f12869a;
        ViewHelper.m6760g(view, context.getResources().getDimensionPixelSize(R.dimen.crop_done_button_background_radius), context.getResources().getColor(R.color.crop_done_background_color, null));
    }

    /* JADX INFO: renamed from: f */
    public void mo6216f(int i11, int i12) {
        float fFloatValue;
        if (this.f12870b == null) {
            return;
        }
        if (this.f12872d == null) {
            this.f12872d = new Handler();
        }
        float f11 = i11 / i12;
        Log.m6504d("AspectRatioTextController", "currentRatio : " + f11);
        try {
            fFloatValue = BigDecimal.valueOf(f11).setScale(2, RoundingMode.HALF_DOWN).floatValue();
        } catch (NumberFormatException e2) {
            Log.m6501a("AspectRatioTextController", "Exception : " + e2);
            fFloatValue = -1.0f;
        }
        this.f12874f = fFloatValue;
        mo6212b().entrySet().stream().filter(new C2740a(11, this)).findFirst().ifPresent(new C3126c(this, f11, 6));
    }

    /* JADX INFO: renamed from: g */
    public void mo6217g() {
    }

    /* JADX INFO: renamed from: h */
    public void mo6218h() {
        Handler handler = this.f12872d;
        RunnableC4750h runnableC4750h = this.f12875g;
        if (handler != null) {
            handler.removeCallbacks(runnableC4750h);
        }
        runnableC4750h.run();
    }
}
