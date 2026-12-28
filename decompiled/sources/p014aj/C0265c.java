package p014aj;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.os.Parcelable;
import com.samsung.android.app.sdk.deepsky.classifier.TextClassifierExtraUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenshot.CaptureTextExtractionActivity;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.screenwriter.common.file.ShareFileTask;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.sdk.scs.p071ai.translation.NeuralTranslator;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import p334o2.C7783n;
import p482un.C10388e;
import tn.AbstractC9815f;
import tn.C9814e;

/* JADX INFO: renamed from: aj.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0265c implements Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f783a;

    public /* synthetic */ C0265c(int i11) {
        this.f783a = i11;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i11 = 0;
        int i12 = 1;
        switch (this.f783a) {
            case 0:
                ComponentName componentName = ((ActivityManager.RunningTaskInfo) obj).topActivity;
                return componentName != null && componentName.getPackageName().equals("com.samsung.android.app.smartcapture");
            case 1:
                File file = (File) obj;
                int i13 = ShareFileTask.f15479k;
                if (file.delete()) {
                    Log.m6501a("ShareFileTask", "Deleted previous sharing file : " + file.getName());
                    return true;
                }
                Log.m6507g("ShareFileTask", "Failed to delete old sharing file: " + file.getName());
                return false;
            case 2:
                return NeuralTranslator.lambda$getSourceLanguageList$6((Map.Entry) obj);
            case 3:
                return NeuralTranslator.lambda$getTargetLanguageList$7((Map.Entry) obj);
            case 4:
                return TextClassifierExtraUtils.lambda$getEntityExtras$9((Parcelable) obj);
            case 5:
                HashMap map = DeviceUtils.f12964a;
                return !((ActivityManager.AppTask) obj).getTaskInfo().isVisible();
            case 6:
                HashMap map2 = DeviceUtils.f12964a;
                return ((ActivityManager.RunningTaskInfo) obj).topActivity != null;
            case 7:
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj;
                HashMap map3 = DeviceUtils.f12964a;
                return runningAppProcessInfo.importance == 125 && runningAppProcessInfo.processName.contains("com.samsung.android.app.readingglass");
            case 8:
                int i14 = CaptureTextExtractionActivity.f14650R2;
                return ((Boolean) ((Classification) obj).getSupportScreenshot().invoke()).booleanValue();
            case 9:
                int i15 = MainUiViewForStandAlone.f14724b3;
                return ((Boolean) ((Classification) obj).getSupportScreenshot().invoke()).booleanValue();
            case 10:
                return true;
            case 11:
                return Arrays.stream(AbstractC9815f.f40268a).anyMatch(new C9814e((Integer) obj, i11));
            case 12:
                return Arrays.stream(AbstractC9815f.f40269b).anyMatch(new C9814e((Integer) obj, i12));
            case 13:
                C7783n c7783n = C10388e.f41609f;
                return true;
            case 14:
                return ((Map.Entry) obj).getKey() != null;
            case 15:
                return Objects.nonNull((String) obj);
            default:
                BoundaryEntity boundaryEntity = (BoundaryEntity) obj;
                return boundaryEntity.f16660a.width() > 0 && boundaryEntity.f16660a.height() > 0;
        }
    }
}
