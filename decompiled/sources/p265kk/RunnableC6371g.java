package p265kk;

import android.app.PendingIntent;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.samsungaccount.SamsungAccountCommonActivity$getTranslateListener$1;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.smartselect.env.SmartSelectEnv;
import com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewTextExtractionActivity;
import com.samsung.android.app.smartcapture.smartselect.preview.SharedComponentReceiver;
import com.samsung.android.app.smartcapture.toolbar.model.TextExtractionConfiguration;
import p012ab.ViewOnTouchListenerC0203o;

/* JADX INFO: renamed from: kk.g */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6371g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28087a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ShapePreviewTextExtractionActivity f28088b;

    public /* synthetic */ RunnableC6371g(ShapePreviewTextExtractionActivity shapePreviewTextExtractionActivity, int i11) {
        this.f28087a = i11;
        this.f28088b = shapePreviewTextExtractionActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f28087a;
        ShapePreviewTextExtractionActivity shapePreviewTextExtractionActivity = this.f28088b;
        switch (i11) {
            case 0:
                shapePreviewTextExtractionActivity.f16088E2.m8341b(new TextExtractionConfiguration(shapePreviewTextExtractionActivity.f16089F2, shapePreviewTextExtractionActivity.f16090G2, "smartselect", shapePreviewTextExtractionActivity.f16091H2));
                FrameLayout frameLayout = (FrameLayout) shapePreviewTextExtractionActivity.findViewById(R.id.layout_toast_touch_highlight);
                int i12 = 1;
                if (frameLayout != null) {
                    View viewInflate = LayoutInflater.from(shapePreviewTextExtractionActivity.getApplicationContext()).inflate(R.layout.vision_text_help_popup, (ViewGroup) null);
                    viewInflate.findViewById(R.id.vision_text_help_text_container).setBackground(ViewHelper.m6756c(shapePreviewTextExtractionActivity.getResources().getDimensionPixelSize(R.dimen.vision_text_help_popup_corner_radius), shapePreviewTextExtractionActivity.getResources().getColor(R.color.vision_text_help_popup_bg_color)));
                    frameLayout.addView(viewInflate);
                    shapePreviewTextExtractionActivity.f16088E2.setHideHelpToastCallback(new RunnableC6371g(shapePreviewTextExtractionActivity, i12));
                }
                FrameLayout frameLayout2 = (FrameLayout) shapePreviewTextExtractionActivity.findViewById(R.id.layout_handle_touch_event);
                if (frameLayout2 != null) {
                    frameLayout2.setOnTouchListener(new ViewOnTouchListenerC0203o(9, shapePreviewTextExtractionActivity));
                }
                TextExtractionDrawHelper textExtractionHelper = shapePreviewTextExtractionActivity.f16088E2.getTextExtractionHelper();
                shapePreviewTextExtractionActivity.f13351t2 = textExtractionHelper;
                SamsungAccountCommonActivity$getTranslateListener$1 samsungAccountCommonActivity$getTranslateListener$1 = shapePreviewTextExtractionActivity.f13357z2;
                if (samsungAccountCommonActivity$getTranslateListener$1 == null) {
                    samsungAccountCommonActivity$getTranslateListener$1 = new SamsungAccountCommonActivity$getTranslateListener$1(shapePreviewTextExtractionActivity);
                    shapePreviewTextExtractionActivity.f13357z2 = samsungAccountCommonActivity$getTranslateListener$1;
                }
                textExtractionHelper.setTranslateClickListener(samsungAccountCommonActivity$getTranslateListener$1);
                shapePreviewTextExtractionActivity.f13351t2.setCapsuleListener(shapePreviewTextExtractionActivity.f13356y2);
                shapePreviewTextExtractionActivity.f13351t2.setOnSelectedTextChangeListener(shapePreviewTextExtractionActivity.f13347A2);
                TextExtractionDrawHelper textExtractionDrawHelper = shapePreviewTextExtractionActivity.f13351t2;
                if (textExtractionDrawHelper != null) {
                    textExtractionDrawHelper.setDimEnabled(true);
                    shapePreviewTextExtractionActivity.f13351t2.startTextSelectionByButton();
                    shapePreviewTextExtractionActivity.f13351t2.selectAll();
                    TextExtractionDrawHelper textExtractionDrawHelper2 = shapePreviewTextExtractionActivity.f13351t2;
                    Intent intent = new Intent("action_share_chosen_component");
                    intent.setClass(shapePreviewTextExtractionActivity.getApplicationContext(), SharedComponentReceiver.class);
                    intent.putExtra("isFromExtractText", true);
                    textExtractionDrawHelper2.setPendingShareIntent(PendingIntent.getBroadcast(shapePreviewTextExtractionActivity.getApplicationContext(), 0, intent, 167772160));
                }
                break;
            case 1:
                SmartSelectEnv smartSelectEnv = ShapePreviewTextExtractionActivity.f16087M2;
                shapePreviewTextExtractionActivity.m7739D();
                break;
            default:
                SmartSelectEnv smartSelectEnv2 = ShapePreviewTextExtractionActivity.f16087M2;
                shapePreviewTextExtractionActivity.finish();
                shapePreviewTextExtractionActivity.overridePendingTransition(0, 0);
                break;
        }
    }
}
