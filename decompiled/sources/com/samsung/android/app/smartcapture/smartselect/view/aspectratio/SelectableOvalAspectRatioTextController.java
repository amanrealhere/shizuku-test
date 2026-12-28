package com.samsung.android.app.smartcapture.smartselect.view.aspectratio;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class SelectableOvalAspectRatioTextController extends SelectableAspectRatioTextController {

    /* JADX INFO: renamed from: p */
    public final HashMap f16358p;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.smartselect.view.aspectratio.SelectableOvalAspectRatioTextController$1 */
    public class C26161 extends HashMap<Float, String> {
    }

    public SelectableOvalAspectRatioTextController(Context context) {
        super(context);
        C26161 c26161 = new C26161();
        c26161.put(Float.valueOf(1.0f), "1:1");
        this.f16358p = c26161;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.aspectratio.AspectRatioTextController
    /* JADX INFO: renamed from: b */
    public final HashMap mo6212b() {
        return this.f16358p;
    }
}
