package com.samsung.android.app.smartcapture.smartselect.intentbuilder;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Pair;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity;
import com.samsung.android.content.smartclip.SemSmartClipDataRepository;
import java.util.ArrayList;
import java.util.HashMap;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public abstract class IntentBuilder {

    /* JADX INFO: renamed from: a */
    public Rect f15836a;

    /* JADX INFO: renamed from: b */
    public boolean f15837b = true;

    /* JADX INFO: renamed from: c */
    public SemSmartClipDataRepository f15838c;

    /* JADX INFO: renamed from: d */
    public String f15839d;

    /* JADX INFO: renamed from: e */
    public ArrayList f15840e;

    /* JADX INFO: renamed from: f */
    public String f15841f;

    /* JADX INFO: renamed from: g */
    public String f15842g;

    /* JADX INFO: renamed from: h */
    public SmartClipDataExtractor.WebData f15843h;

    /* JADX INFO: renamed from: a */
    public Intent mo7657a(Intent intent, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("cropRect", this.f15836a);
        bundle2.putParcelable("repository", this.f15838c);
        bundle2.putParcelable("webData", this.f15843h);
        if (bundle != null) {
            bundle2.putBoolean("isSupportAutoSelect", bundle.getBoolean("isSupportAutoSelect", false));
            bundle2.putBoolean("mIsClearCropViewWhenBackPressed", bundle.getBoolean("mIsClearCropViewWhenBackPressed", false));
        }
        intent.addFlags(881131520);
        intent.putExtras(bundle2);
        intent.putExtra("savedFilePath", this.f15839d);
        intent.putExtra("cropPointList", this.f15840e);
        intent.putExtra("topApplication", this.f15841f);
        intent.putExtra("isFullScreenActivity", this.f15837b);
        return intent;
    }

    /* JADX INFO: renamed from: b */
    public void mo7658b(Context context, SmartClipMainService smartClipMainService) {
        int iIntValue;
        int iIntValue2;
        PreviewActivity.f15898c3 = smartClipMainService;
        Point point = null;
        Intent intentMo7657a = mo7657a(new Intent(), null);
        MultiWindowManagerReflection multiWindowManagerReflection = new MultiWindowManagerReflection();
        if (multiWindowManagerReflection.m6590t()) {
            Rect rect = this.f15836a;
            int i11 = rect.left;
            int iM19435a = AbstractC10177l0.m19435a(rect.right, i11, 2, i11);
            int i12 = rect.top;
            int iM19435a2 = AbstractC10177l0.m19435a(rect.bottom, i12, 2, i12);
            HashMap mapM6586n = multiWindowManagerReflection.m6586n();
            if (mapM6586n.isEmpty()) {
                iIntValue = -1;
            } else {
                ArrayList arrayList = new ArrayList(mapM6586n.keySet());
                int i13 = 0;
                iIntValue = -1;
                while (true) {
                    if (i13 < mapM6586n.size()) {
                        Rect rect2 = (Rect) ((Pair) mapM6586n.get(arrayList.get(i13))).first;
                        if (((Boolean) ((Pair) mapM6586n.get(arrayList.get(i13))).second).booleanValue()) {
                            iIntValue = ((Integer) arrayList.get(i13)).intValue();
                        }
                        if (iM19435a >= rect2.left && iM19435a <= rect2.right && iM19435a2 >= rect2.top && iM19435a2 <= rect2.bottom) {
                            iIntValue2 = ((Integer) arrayList.get(i13)).intValue();
                            point = new Point(rect2.right - rect2.left, rect2.bottom - rect2.top);
                            Log.m6504d("IntentBuilder", "taskId is " + iIntValue2);
                            break;
                        }
                        i13++;
                    }
                }
                if (iIntValue2 == -10000 && iIntValue != -1) {
                    Rect rect3 = (Rect) ((Pair) mapM6586n.get(Integer.valueOf(iIntValue))).first;
                    point = new Point(rect3.right - rect3.left, rect3.bottom - rect3.top);
                }
                intentMo7657a.putExtra("targetWindowSize", point);
                SepWrapper.Intent.m6653a(iIntValue2, intentMo7657a);
            }
            iIntValue2 = -10000;
            if (iIntValue2 == -10000) {
                Rect rect4 = (Rect) ((Pair) mapM6586n.get(Integer.valueOf(iIntValue))).first;
                point = new Point(rect4.right - rect4.left, rect4.bottom - rect4.top);
            }
            intentMo7657a.putExtra("targetWindowSize", point);
            SepWrapper.Intent.m6653a(iIntValue2, intentMo7657a);
        }
        context.startActivity(intentMo7657a);
    }
}
