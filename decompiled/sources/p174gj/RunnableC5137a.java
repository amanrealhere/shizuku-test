package p174gj;

import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.TextExtractionHelper;
import com.samsung.android.app.smartcapture.pinscreen.model.PinData;

/* JADX INFO: renamed from: gj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC5137a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24076a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TextExtractionHelper f24077b;

    public /* synthetic */ RunnableC5137a(TextExtractionHelper textExtractionHelper, int i11) {
        this.f24076a = i11;
        this.f24077b = textExtractionHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f24076a;
        TextExtractionHelper textExtractionHelper = this.f24077b;
        switch (i11) {
            case 0:
                textExtractionHelper.f13722f.m6514d("onSelectedMinimize", new Object[0]);
                PinData pinData = textExtractionHelper.f13718b;
                pinData.f13779l.m6967a(pinData.f13777j);
                break;
            default:
                textExtractionHelper.f13719c.findViewById(R.id.vision_text_button).setBackground(textExtractionHelper.f13717a.getResources().getDrawable(R.drawable.pin_ui_toolbar_icon_background, null));
                textExtractionHelper.f13723g.setColorFilter(textExtractionHelper.f13717a.getColor(R.color.pin_to_screen_text_extraction_unchecked_color));
                break;
        }
    }
}
