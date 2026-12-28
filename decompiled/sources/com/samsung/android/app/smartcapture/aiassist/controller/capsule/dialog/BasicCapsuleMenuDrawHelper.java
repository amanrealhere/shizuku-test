package com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.EntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ExternalSearchCapsule;
import com.samsung.android.app.smartcapture.aiassist.util.CapsuleIconResolver;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.aiassist.util.IconShadowDrawable;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import p314n3.C7464a;
import vg.ViewOnClickListenerC10758c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/dialog/BasicCapsuleMenuDrawHelper;", "", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class BasicCapsuleMenuDrawHelper {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f11035a;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/dialog/BasicCapsuleMenuDrawHelper$Companion;", "", "<init>", "()V", "ICON_SHADOW_ALPHA", "", "ICON_SHADOW_SIGMA_DP", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public BasicCapsuleMenuDrawHelper() {
        Logger.f13199a.getClass();
        this.f11035a = Logger.Companion.m6513b("BasicCapsuleMenuDrawHelper");
    }

    /* JADX INFO: renamed from: b */
    public static void m5756b(ImageView imageView, Context context) {
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(new IconShadowDrawable(drawable, context.getResources().getDisplayMetrics().density * 0.5f));
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ba  */
    /* JADX INFO: renamed from: a */
    public final void m5757a(Context context, LinearLayout linearLayout, Capsule capsule, AbstractCapsuleAdaptor abstractCapsuleAdaptor, int i11, int i12) {
        Icon icon;
        View viewInflate = View.inflate(context, R.layout.ai_select_capsule_more_list_item_view, null);
        viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, context.getResources().getDimensionPixelSize(R.dimen.capsule_more_popup_entity_height)));
        viewInflate.setContentDescription(mo5758c(capsule));
        TextView textView = (TextView) viewInflate.findViewById(R.id.entity_title);
        AbstractC6405j.m14275c(textView);
        textView.setText(mo5758c(capsule));
        textView.setTextColor(context.getColor(R.color.ai_select_more_capsule_text_color));
        textView.setHorizontallyScrolling(true);
        textView.setSelected(true);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.entity_icon);
        boolean z9 = capsule instanceof EntityCapsule;
        EntityCapsule entityCapsule = z9 ? (EntityCapsule) capsule : null;
        if (entityCapsule == null || (icon = entityCapsule.f12037m) == null) {
            Uri uriMo5550n = abstractCapsuleAdaptor.mo5550n();
            CapsuleIconResolver.f12425a.getClass();
            C7464a c7464aM6076a = CapsuleIconResolver.m6076a(context, uriMo5550n);
            if (c7464aM6076a != null) {
                imageView.setImageDrawable(c7464aM6076a);
            } else {
                imageView.setImageURI(uriMo5550n);
            }
            if (CapsuleIconResolver.m6078c(uriMo5550n)) {
                imageView.setImageTintList(null);
                m5756b(imageView, context);
            } else {
                EntityCapsule entityCapsule2 = z9 ? (EntityCapsule) capsule : null;
                if (entityCapsule2 != null) {
                    CommonUtil commonUtil = CommonUtil.f12429a;
                    String str = entityCapsule2.f12033i;
                    commonUtil.getClass();
                    if (CommonUtil.m6083d(str)) {
                        imageView.setImageTintList(null);
                        m5756b(imageView, context);
                    }
                }
                if ((capsule instanceof ExternalSearchCapsule ? (ExternalSearchCapsule) capsule : null) == null) {
                    imageView.setImageTintList(ColorStateList.valueOf(context.getColor(R.color.ai_select_more_capsule_text_color)));
                }
            }
        } else {
            imageView.setImageIcon(icon);
            imageView.setImageTintList(null);
            m5756b(imageView, context);
        }
        EntityCapsule entityCapsule3 = z9 ? (EntityCapsule) capsule : null;
        String str2 = entityCapsule3 != null ? entityCapsule3.f12033i : null;
        EntityCapsule entityCapsule4 = z9 ? (EntityCapsule) capsule : null;
        boolean z11 = (entityCapsule4 != null ? entityCapsule4.f12037m : null) != null;
        boolean z12 = imageView.getImageTintList() != null;
        this.f11035a.mo6511c("more menu icon: entityType=" + str2 + ", fromActionIcon=" + z11 + ", tinted=" + z12 + ", icon=" + abstractCapsuleAdaptor.mo5550n(), new Object[0]);
        viewInflate.setOnClickListener(new ViewOnClickListenerC10758c(this, capsule, abstractCapsuleAdaptor, viewInflate, context, 4));
        viewInflate.setContentDescription(mo5759d(capsule));
        ViewHelper.m6754a(viewInflate);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.ai_select_more_padding_top_bottom);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.ai_select_more_padding_horizontal);
        if (i12 == 0) {
            viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, AbstractC6317a.m14160d(context, R.dimen.capsule_more_popup_entity_height, dimensionPixelSize)));
            viewInflate.setPadding(dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize);
        } else if (i11 == 0) {
            viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, AbstractC6317a.m14160d(context, R.dimen.capsule_more_popup_entity_height, dimensionPixelSize)));
            viewInflate.setPadding(dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2, 0);
        } else if (i11 == i12) {
            viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, AbstractC6317a.m14160d(context, R.dimen.capsule_more_popup_entity_height, dimensionPixelSize)));
            viewInflate.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, dimensionPixelSize);
        }
        linearLayout.addView(viewInflate);
    }

    /* JADX INFO: renamed from: c */
    public String mo5758c(Capsule capsule) {
        return capsule.getF12045e();
    }

    /* JADX INFO: renamed from: d */
    public String mo5759d(Capsule capsule) {
        return mo5758c(capsule);
    }

    /* JADX INFO: renamed from: e */
    public void mo5760e(Context context) {
    }
}
