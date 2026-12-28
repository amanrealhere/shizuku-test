package com.samsung.android.app.smartcapture.aiassist.controller.capsule.popupview;

import af.ViewOnClickListenerC0248f;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.SemBlurInfo;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleColor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.PopupCapsuleData;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.CustomMaxHeightScrollView;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/popupview/PopupCapsuleListDrawHelper;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/dialog/MoreMenuDrawHelper;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PopupCapsuleListDrawHelper extends MoreMenuDrawHelper {

    /* JADX INFO: renamed from: n */
    public final View f11088n;

    /* JADX INFO: renamed from: o */
    public final ArrayList f11089o;

    /* JADX INFO: renamed from: p */
    public final Runnable f11090p;

    /* JADX INFO: renamed from: q */
    public final ViewGroup f11091q;

    /* JADX INFO: renamed from: r */
    public final View f11092r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopupCapsuleListDrawHelper(View view, ArrayList arrayList, Runnable onServiceCloseCallback, ViewGroup viewGroup, View baseCapsuleView) {
        super(view, C7339v.f30921a, onServiceCloseCallback, viewGroup);
        AbstractC6405j.m14278f(onServiceCloseCallback, "onServiceCloseCallback");
        AbstractC6405j.m14278f(baseCapsuleView, "baseCapsuleView");
        this.f11088n = view;
        this.f11089o = arrayList;
        this.f11090p = onServiceCloseCallback;
        this.f11091q = viewGroup;
        this.f11092r = baseCapsuleView;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper
    /* JADX INFO: renamed from: a */
    public final SemBlurInfo mo5761a() {
        return null;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Runnable getF11040c() {
        return this.f11090p;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper
    /* JADX INFO: renamed from: f, reason: from getter */
    public final View getF11092r() {
        return this.f11092r;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper
    /* JADX INFO: renamed from: g, reason: from getter */
    public final View getF11038a() {
        return this.f11088n;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper
    /* JADX INFO: renamed from: h, reason: from getter */
    public final ViewGroup getF11041d() {
        return this.f11091q;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper
    /* JADX INFO: renamed from: i */
    public final View mo5769i(LayoutInflater layoutInflater) {
        if (layoutInflater != null) {
            return layoutInflater.inflate(R.layout.ai_select_capsule_popup_capsule_layout, (ViewGroup) null);
        }
        return null;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper
    /* JADX INFO: renamed from: k */
    public final void mo5771k() {
        ((CustomMaxHeightScrollView) m5764d().findViewById(R.id.entity_scroll_view)).setBackgroundTintList(ColorStateList.valueOf(m5763c().f10763a));
        LinearLayout linearLayout = (LinearLayout) m5764d().findViewById(R.id.entity_layout);
        ArrayList<PopupCapsuleData> arrayList = this.f11089o;
        int i11 = 0;
        for (PopupCapsuleData popupCapsuleData : arrayList) {
            PopupWindowCapsuleMenuDrawHelper popupWindowCapsuleMenuDrawHelper = new PopupWindowCapsuleMenuDrawHelper();
            Context context = linearLayout.getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            int size = arrayList.size() - 1;
            CapsuleColor capsuleColorM5763c = m5763c();
            AbstractC6405j.m14278f(popupCapsuleData, "popupCapsuleData");
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(capsuleColorM5763c.f10764b);
            AbstractC6405j.m14277e(colorStateListValueOf, "valueOf(...)");
            View viewInflate = View.inflate(context, R.layout.ai_select_capsule_popup_window_list_item_view, null);
            viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, context.getResources().getDimensionPixelSize(R.dimen.capsule_more_popup_entity_height)));
            Icon icon = popupCapsuleData.f12061d;
            LoggerBase loggerBase = popupWindowCapsuleMenuDrawHelper.f11093a;
            if (icon != null) {
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.entity_icon);
                imageView.setImageIcon(icon);
                imageView.setImageTintList(null);
                loggerBase.mo6511c("popup menu icon: fromActionIcon=true, tinted=false, actionIcon=" + icon, new Object[0]);
            } else {
                Uri uri = popupCapsuleData.f12059b;
                if (uri != null) {
                    ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.entity_icon);
                    imageView2.setImageURI(uri);
                    if (!popupCapsuleData.f12062e) {
                        colorStateListValueOf = null;
                    }
                    imageView2.setImageTintList(colorStateListValueOf);
                    loggerBase.mo6511c("popup menu icon: fromActionIcon=false, tinted=" + popupCapsuleData.f12062e + ", icon=" + uri, new Object[0]);
                } else {
                    loggerBase.mo6511c("popup menu icon: actionIcon and icon are null", new Object[0]);
                }
            }
            TextView textView = (TextView) viewInflate.findViewById(R.id.entity_title);
            textView.setText(popupCapsuleData.f12058a);
            textView.setTextColor(context.getColor(R.color.ai_select_more_capsule_text_color));
            viewInflate.setOnClickListener(new ViewOnClickListenerC0248f(6, popupCapsuleData));
            viewInflate.setContentDescription(popupCapsuleData.f12058a);
            ViewHelper.m6754a(viewInflate);
            viewInflate.setId(View.generateViewId());
            if (i11 == size) {
                viewInflate.setBackgroundResource(R.drawable.ripple_capsule_bottom);
            }
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.capsule_more_popup_entity_height);
            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.ai_select_popup_padding_bottom);
            int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.ai_select_more_padding_horizontal);
            Pair pair = i11 == size ? new Pair(Integer.valueOf(dimensionPixelSize), Integer.valueOf(dimensionPixelSize2)) : new Pair(Integer.valueOf(dimensionPixelSize), 0);
            int iIntValue = ((Number) pair.f28131a).intValue();
            int iIntValue2 = ((Number) pair.f28132b).intValue();
            viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, iIntValue));
            viewInflate.setPadding(dimensionPixelSize3, 0, dimensionPixelSize3, iIntValue2);
            linearLayout.addView(viewInflate);
            i11++;
        }
    }
}
