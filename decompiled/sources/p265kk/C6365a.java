package p265kk;

import android.content.Context;
import android.view.textclassifier.TextClassification;
import com.samsung.android.app.sdk.deepsky.classifier.TextClassifierExtraUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity;
import java.util.function.Supplier;
import p427rn.C8958a;
import t00.C9699a;

/* JADX INFO: renamed from: kk.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6365a implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28075a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f28076b;

    public /* synthetic */ C6365a(int i11, Object obj) {
        this.f28075a = i11;
        this.f28076b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i11 = this.f28075a;
        Object obj = this.f28076b;
        switch (i11) {
            case 0:
                GifPreviewActivity gifPreviewActivity = (GifPreviewActivity) obj;
                int i12 = GifPreviewActivity.f15862C3;
                return DeviceUtils.m6285J(gifPreviewActivity.f15934a, gifPreviewActivity.f15900A2);
            case 1:
                return (Context) obj;
            case 2:
                return TextClassifierExtraUtils.lambda$getEntityText$2((TextClassification) obj);
            case 3:
                C8958a c8958a = (C8958a) obj;
                return "[onStream] : defaultUrl : " + c8958a.f37272a + ", play : " + c8958a.f37273b + ", odm : " + c8958a.f37274c;
            case 4:
                int i13 = MainUiViewForStandAlone.f14724b3;
                return Boolean.valueOf(!((MainUiViewForStandAlone) obj).m7334k());
            default:
                return (String) ((C9699a) obj).f40027c;
        }
    }
}
