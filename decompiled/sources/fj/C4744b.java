package fj;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingMenuController;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinScreenController;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinScreenController$handlePinRequest$onUiActionListener$1;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinUiController;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.TextExtractionHelper;
import com.samsung.android.app.smartcapture.pinscreen.model.PinData;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: fj.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4744b implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23107a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FloatingMenuController f23108b;

    public /* synthetic */ C4744b(FloatingMenuController floatingMenuController, int i11) {
        this.f23107a = i11;
        this.f23108b = floatingMenuController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f23107a;
        Unit unit = Unit.f28134a;
        FloatingMenuController floatingMenuController = this.f23108b;
        switch (i11) {
            case 0:
                int i12 = FloatingMenuController.f13520m;
                floatingMenuController.m6942e();
                return unit;
            case 1:
                ThumbnailView thumbnailView = floatingMenuController.f13522b;
                Context context = floatingMenuController.f13521a;
                View viewFindViewById = thumbnailView.findViewById(R.id.vision_text_icon);
                AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
                ImageView imageView = (ImageView) viewFindViewById;
                View viewFindViewById2 = thumbnailView.findViewById(R.id.vision_text_button);
                AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
                TextExtractionHelper textExtractionHelper = floatingMenuController.f13529i;
                if (textExtractionHelper.f13733q) {
                    if (textExtractionHelper.f13734r) {
                        viewFindViewById2.setBackground(context.getResources().getDrawable(R.drawable.pin_ui_textextraction_background_color, null));
                        imageView.setColorFilter(context.getColor(R.color.pin_to_screen_text_extraction_checked_color));
                    } else {
                        viewFindViewById2.setBackgroundResource(R.drawable.pin_ui_toolbar_icon_background);
                        imageView.setColorFilter(context.getColor(R.color.pin_to_screen_text_extraction_unchecked_color));
                    }
                    viewFindViewById2.setVisibility(0);
                }
                return unit;
            default:
                PinData pinData = floatingMenuController.f13523c;
                PinScreenController$handlePinRequest$onUiActionListener$1 pinScreenController$handlePinRequest$onUiActionListener$1 = pinData.f13779l;
                String uniqueId = pinData.f13777j;
                pinScreenController$handlePinRequest$onUiActionListener$1.getClass();
                AbstractC6405j.m14278f(uniqueId, "uniqueId");
                PinScreenController pinScreenController = pinScreenController$handlePinRequest$onUiActionListener$1.f13610a;
                pinScreenController.f13606f.mo6511c("onSelectedClose: ".concat(uniqueId), new Object[0]);
                HashMap map = pinScreenController.f13597V1;
                if (map == null) {
                    AbstractC6405j.m14283k("pinUiControllerMap");
                    throw null;
                }
                if (((PinUiController) map.get(uniqueId)) != null) {
                    pinScreenController.f13594L.m6958a(true);
                    pinScreenController.m6964d(uniqueId);
                }
                return unit;
        }
    }
}
