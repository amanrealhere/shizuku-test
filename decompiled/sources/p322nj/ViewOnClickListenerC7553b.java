package p322nj;

import android.view.View;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.screenrecorder.partial.PartialResizableCropView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: nj.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC7553b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31638a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function0 f31639b;

    public /* synthetic */ ViewOnClickListenerC7553b(int i11, Function0 function0) {
        this.f31638a = i11;
        this.f31639b = function0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i11 = this.f31638a;
        Function0 function0 = this.f31639b;
        switch (i11) {
            case 0:
                int i12 = PartialResizableCropView.f14028L2;
                function0.invoke();
                SmartCaptureSamsungAnalyticsUtils.m6195a("371", "3711");
                break;
            case 1:
                int i13 = PartialResizableCropView.f14028L2;
                function0.invoke();
                break;
            case 2:
                int i14 = PartialResizableCropView.f14028L2;
                function0.invoke();
                break;
            default:
                int i15 = PartialResizableCropView.f14028L2;
                function0.invoke();
                SmartCaptureSamsungAnalyticsUtils.m6195a("371", "3710");
                break;
        }
    }
}
