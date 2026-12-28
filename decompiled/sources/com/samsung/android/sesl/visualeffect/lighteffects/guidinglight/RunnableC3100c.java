package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingMenuController;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingWindow;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinHoverController;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinUiController;
import com.samsung.android.app.smartcapture.pinscreen.controller.TrashBoxHelper;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.TextExtractionHelper;
import com.samsung.android.app.smartcapture.pinscreen.model.FloatingWindowData;
import com.samsung.android.app.smartcapture.pinscreen.util.DisplayInfo;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import com.samsung.android.app.smartcapture.pinscreen.view.TrashBoxLayout;
import fj.RunnableC4746d;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3100c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18500a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18501b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f18502c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f18503d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f18504e;

    public /* synthetic */ RunnableC3100c(Object obj, float f11, float f12, Object obj2, int i11) {
        this.f18500a = i11;
        this.f18501b = obj;
        this.f18502c = f11;
        this.f18503d = f12;
        this.f18504e = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f18500a;
        Object obj = this.f18504e;
        float f11 = this.f18503d;
        float f12 = this.f18502c;
        Object obj2 = this.f18501b;
        switch (i11) {
            case 0:
                AnimationManager.createSizeAnimation$lambda$6((AnimationManager) obj2, f12, f11, (AnimationManager.AnimationCallback) obj);
                return;
            case 1:
                AnimationManager.createNowBarAnimation$lambda$15((AnimationManager) obj2, f12, f11, (AnimationManager.AnimationCallback) obj);
                return;
            case 2:
                AnimationManager.createNowBarAnimation$lambda$17((AnimationManager) obj2, f12, f11, (AnimationManager.AnimationCallback) obj);
                return;
            case 3:
                AnimationManager.createNowBarAnimation$lambda$18((AnimationManager) obj2, f12, f11, (AnimationManager.AnimationCallback) obj);
                return;
            case 4:
                AnimationManager.createNowBarAnimation$lambda$20((AnimationManager) obj2, f12, f11, (AnimationManager.AnimationCallback) obj);
                return;
            case 5:
                AnimationManager.createSizeAnimation$lambda$4((AnimationManager) obj2, f12, f11, (AnimationManager.AnimationCallback) obj);
                return;
            default:
                PinUiController pinUiController = (PinUiController) obj2;
                Configuration configuration = (Configuration) obj;
                pinUiController.f13616e.m6953i(0);
                int i12 = (int) f12;
                int i13 = (int) f11;
                FloatingWindow floatingWindow = pinUiController.f13616e;
                FloatingWindowData floatingWindowData = pinUiController.f13617f;
                int i14 = 1;
                if (floatingWindowData.m6986a()) {
                    DisplayInfo.f13817g.getClass();
                    DisplayInfo displayInfo = DisplayInfo.f13820j;
                    if (displayInfo != null) {
                        Rect rect = new Rect(0, 0, displayInfo.m6992b().x, displayInfo.m6992b().y);
                        Rect rect2 = new Rect();
                        rect2.left = i12;
                        int i15 = floatingWindowData.f13751c;
                        rect2.right = i12 + i15;
                        rect2.top = i13;
                        rect2.bottom = i15 + i13;
                        if (rect.contains(rect2)) {
                            int iM6947c = floatingWindow.m6947c(true);
                            if (i13 < iM6947c) {
                                i13 = iM6947c;
                            }
                            floatingWindow.m6952h(i12, i13);
                        } else {
                            pinUiController.m6972e(rect2);
                        }
                    }
                } else {
                    floatingWindow.m6952h(i12, i13);
                    if (floatingWindow.m6951g()) {
                        floatingWindow.m6956l();
                    }
                }
                floatingWindowData.m6987b(floatingWindow.m6948d());
                floatingWindow.f13553o.m6942e();
                floatingWindow.m6949e().post(new RunnableC4746d(floatingWindow, i14));
                TrashBoxHelper trashBoxHelper = floatingWindow.f13546h;
                Resources resources = floatingWindow.f13543e;
                FloatingMenuController floatingMenuController = floatingWindow.f13553o;
                View view = floatingWindow.f13547i;
                Context context = floatingWindow.f13539a;
                boolean zM6321j0 = DeviceUtils.m6321j0(context);
                if (floatingWindow.f13561w != zM6321j0) {
                    floatingWindow.f13561w = zM6321j0;
                    ThumbnailView thumbnailView = floatingMenuController.f13522b;
                    Context context2 = floatingMenuController.f13521a;
                    TextExtractionHelper textExtractionHelper = floatingMenuController.f13529i;
                    if (textExtractionHelper.f13731o) {
                        floatingMenuController.m6943f(4);
                    }
                    View view2 = floatingMenuController.f13527g;
                    AbstractC6405j.m14275c(view2);
                    LinearLayout linearLayout = (LinearLayout) view2.findViewById(R.id.pin_ui_floating_menu_view);
                    ImageView imageView = (ImageView) thumbnailView.findViewById(R.id.pin_ui_floating_menu_save_button_icon);
                    ImageView imageView2 = (ImageView) thumbnailView.findViewById(R.id.pin_ui_floating_menu_close_button_icon);
                    ImageView imageView3 = (ImageView) thumbnailView.findViewById(R.id.pin_ui_floating_menu_mini_button_icon);
                    imageView.setBackgroundTintList(context2.getColorStateList(R.color.smart_select_gif_menu_text_color));
                    imageView3.setBackgroundTintList(context2.getColorStateList(R.color.smart_select_gif_menu_text_color));
                    imageView2.setBackgroundTintList(context2.getColorStateList(R.color.smart_select_gif_menu_text_color));
                    int childCount = linearLayout.getChildCount();
                    for (int i16 = 0; i16 < childCount; i16++) {
                        View childAt = linearLayout.getChildAt(i16);
                        AbstractC6405j.m14276d(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
                        ((LinearLayout) childAt).setBackground(context2.getDrawable(R.drawable.pin_ui_toolbar_icon_background));
                    }
                    linearLayout.setBackground(context2.getDrawable(R.drawable.stroke_background_for_blur));
                    thumbnailView.findViewById(R.id.pin_ui_floating_menu_view).setBackgroundResource(R.drawable.pin_ui_toolbar_background_drawable);
                    ImageView imageView4 = textExtractionHelper.f13723g;
                    ThumbnailView thumbnailView2 = textExtractionHelper.f13719c;
                    Context context3 = textExtractionHelper.f13717a;
                    textExtractionHelper.f13726j = DeviceUtils.m6321j0(context3);
                    if (textExtractionHelper.f13733q) {
                        textExtractionHelper.f13730n.setBackground(context3.getDrawable(R.drawable.vision_text_icon_background));
                        if (textExtractionHelper.f13731o) {
                            thumbnailView2.findViewById(R.id.vision_text_button).setBackground(context3.getResources().getDrawable(R.drawable.pin_ui_textextraction_background_color, null));
                            imageView4.setColorFilter(context3.getColor(R.color.pin_to_screen_text_extraction_checked_color));
                        } else {
                            thumbnailView2.findViewById(R.id.vision_text_button).setBackground(context3.getResources().getDrawable(R.drawable.pin_ui_toolbar_icon_background, null));
                            imageView4.setColorFilter(context3.getColor(R.color.pin_to_screen_text_extraction_unchecked_color));
                        }
                    }
                    if (Rune.f13098y0) {
                        view.setBackground(context.getDrawable(R.drawable.minimized_pin_image_background));
                    } else {
                        ((ImageView) view.findViewById(R.id.minimized_pin_image_icon)).setColorFilter(context.getColor(R.color.pin_to_screen_text_color));
                        ViewHelper.m6760g(view, resources.getDimension(R.dimen.pin_ui_floating_menu_background_radius), resources.getColor(R.color.capture_standalone_background, null));
                        view.findViewById(R.id.minimized_pin_blur_background_stroke).setBackground(context.getDrawable(R.drawable.pin_ui_blur_background_stroke));
                    }
                    PinHoverController pinHoverController = floatingWindow.f13552n;
                    if (pinHoverController != null) {
                        pinHoverController.m6960b();
                    }
                    TrashBoxLayout trashBoxLayout = trashBoxHelper.f13664e;
                    if (trashBoxLayout == null) {
                        AbstractC6405j.m14283k("trashBoxLayout");
                        throw null;
                    }
                    int color = trashBoxLayout.getContext().getColor(R.color.remove_text_color);
                    View view3 = trashBoxLayout.f13865b;
                    TextView textView = (TextView) view3.findViewById(R.id.trash_box_text);
                    ImageView imageView5 = (ImageView) view3.findViewById(R.id.remove_icon);
                    textView.setTextColor(color);
                    imageView5.setColorFilter(color);
                    view3.setBackground(trashBoxLayout.getContext().getDrawable(R.drawable.remove_background_normal));
                }
                Locale locale = configuration.getLocales().get(0);
                if (AbstractC6405j.m14274b(floatingWindow.f13562x, locale)) {
                    return;
                }
                floatingMenuController.m6938a();
                TrashBoxLayout trashBoxLayout2 = trashBoxHelper.f13664e;
                if (trashBoxLayout2 == null) {
                    AbstractC6405j.m14283k("trashBoxLayout");
                    throw null;
                }
                ViewParent parent = trashBoxLayout2.getParent();
                AbstractC6405j.m14276d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup = (ViewGroup) parent;
                TrashBoxLayout trashBoxLayout3 = trashBoxHelper.f13664e;
                if (trashBoxLayout3 == null) {
                    AbstractC6405j.m14283k("trashBoxLayout");
                    throw null;
                }
                viewGroup.removeView(trashBoxLayout3);
                trashBoxHelper.m6979b(false);
                floatingWindow.f13562x = locale;
                return;
        }
    }
}
