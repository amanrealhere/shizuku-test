package ai;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.widget.Button;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindContext;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindViewController;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController;
import com.samsung.android.app.smartcapture.screenrecorder.util.SamsungAnalyticsUtil;
import com.samsung.android.app.smartcapture.screenrecorder.view.EnhancedRadioButton;
import com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity;
import com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity;
import com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewTextExtractionActivity;
import com.samsung.android.app.smartcapture.smartselect.preview.textextraction.ShapePreviewTextExtractionData;
import com.samsung.android.app.smartcapture.smartselect.preview.textextraction.ShapePreviewTextExtractionDataHolder;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: ai.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0262e implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f770a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f771b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f772c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f773d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f774e;

    public /* synthetic */ ViewOnClickListenerC0262e(Object obj, Object obj2, Object obj3, Object obj4, int i11) {
        this.f770a = i11;
        this.f771b = obj;
        this.f772c = obj2;
        this.f773d = obj3;
        this.f774e = obj4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String packageName;
        int i11 = this.f770a;
        Object obj = this.f774e;
        Object obj2 = this.f773d;
        Object obj3 = this.f772c;
        Object obj4 = this.f771b;
        switch (i11) {
            case 0:
                RewindContext rewindContext = (RewindContext) obj2;
                Button button = (Button) obj;
                ((AiSelectMainLayoutBinding) obj4).f11953t2.setVisibility(8);
                List list = rewindContext.f12163c;
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding = rewindContext.f12162b;
                ScreenCaptureViewModel screenCaptureViewModel = rewindContext.f12164d;
                Bitmap bitmap = (Bitmap) list.get(((RewindViewController) obj3).f12207b);
                Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                if (bitmapCopy != null) {
                    bitmap = bitmapCopy;
                }
                screenCaptureViewModel.m5648g(bitmap);
                rewindContext.f12165e.m5644s(rewindContext.f12161a, bitmap);
                aiSelectMainLayoutBinding.f11951r2.m6171s();
                screenCaptureViewModel.m5647f();
                aiSelectMainLayoutBinding.f11950q2.f12713c.f12534c = false;
                ComponentName componentNameM6278C = DeviceUtils.m6278C(button.getContext());
                if (componentNameM6278C != null && (packageName = componentNameM6278C.getPackageName()) != null) {
                    Context context = button.getContext();
                    HashMap map = SamsungAnalyticsUtils.f12841a;
                    HashMap map2 = new HashMap();
                    map2.put("background app", packageName);
                    SmartCaptureSamsungAnalyticsUtils.m6197c(SamsungAnalyticsUtils.m6194a(context, 903), "9038", map2);
                    break;
                }
                break;
            case 1:
                ShapePreviewActivity shapePreviewActivity = (ShapePreviewActivity) obj4;
                TextData textData = (TextData) obj3;
                Uri uri = (Uri) obj2;
                int i12 = ShapePreviewActivity.f16024W3;
                Log.m6504d("ShapePreviewActivity", "TextExtraction icon clicked");
                SmartCaptureSamsungAnalyticsUtils.m6195a(shapePreviewActivity.f15909I2, "3039");
                ShapePreviewTextExtractionActivity.f16087M2 = PreviewActivity.f15898c3;
                Intent intent = new Intent(shapePreviewActivity.f15934a, (Class<?>) ShapePreviewTextExtractionActivity.class);
                intent.setFlags(335544320);
                ShapePreviewTextExtractionData shapePreviewTextExtractionData = new ShapePreviewTextExtractionData(textData, uri, ((Boolean) obj).booleanValue() ? shapePreviewActivity.f15952s : null);
                ShapePreviewTextExtractionDataHolder.f16110a.getClass();
                ShapePreviewTextExtractionDataHolder.m7741b(shapePreviewTextExtractionData);
                shapePreviewActivity.f15934a.startActivity(intent);
                break;
            default:
                ScreenRecorderController screenRecorderController = (ScreenRecorderController) obj4;
                EnhancedRadioButton enhancedRadioButton = (EnhancedRadioButton) obj3;
                EnhancedRadioButton enhancedRadioButton2 = (EnhancedRadioButton) obj2;
                EnhancedRadioButton enhancedRadioButton3 = (EnhancedRadioButton) obj;
                int id2 = view.getId();
                if (id2 == R.id.radio_button_sound_none) {
                    screenRecorderController.f13937k2.m7194g(screenRecorderController.f13918a, "record_sound", "mute");
                    enhancedRadioButton.setSoundButtonSelectedState(true);
                    enhancedRadioButton2.setSoundButtonSelectedState(false);
                    enhancedRadioButton3.setSoundButtonSelectedState(false);
                    SamsungAnalyticsUtil.m7186b(screenRecorderController.f13918a, "mute");
                    SamsungAnalyticsUtil.m7185a("mute");
                } else if (id2 == R.id.radio_button_sound_media) {
                    screenRecorderController.f13937k2.m7194g(screenRecorderController.f13918a, "record_sound", "media_sound");
                    enhancedRadioButton.setSoundButtonSelectedState(false);
                    enhancedRadioButton2.setSoundButtonSelectedState(true);
                    enhancedRadioButton3.setSoundButtonSelectedState(false);
                    SamsungAnalyticsUtil.m7186b(screenRecorderController.f13918a, "media_sound");
                    SamsungAnalyticsUtil.m7185a("media_sound");
                } else if (id2 == R.id.radio_button_sound_all) {
                    screenRecorderController.f13937k2.m7194g(screenRecorderController.f13918a, "record_sound", "all_sounds_with_mic");
                    enhancedRadioButton.setSoundButtonSelectedState(false);
                    enhancedRadioButton2.setSoundButtonSelectedState(false);
                    enhancedRadioButton3.setSoundButtonSelectedState(true);
                    SamsungAnalyticsUtil.m7186b(screenRecorderController.f13918a, "all_sounds_with_mic");
                    SamsungAnalyticsUtil.m7185a("all_sounds_with_mic");
                }
                break;
        }
    }
}
