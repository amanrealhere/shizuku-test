package com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor;

import android.content.Context;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.AiAssistCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.BasicCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.EntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ExternalSearchCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.GifCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.MultimodalEntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.OtherCategoryCustomCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.QrCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.StickerCapsule;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p554xk.C12033a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/CapsuleAdaptorFactory;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapsuleAdaptorFactory {

    /* JADX INFO: renamed from: a */
    public static final CapsuleAdaptorFactory f10877a = new CapsuleAdaptorFactory();

    /* JADX INFO: renamed from: b */
    public static final C12033a f10878b = new C12033a(7);

    private CapsuleAdaptorFactory() {
    }

    /* JADX INFO: renamed from: a */
    public static AbstractCapsuleAdaptor m5728a(Context context, Capsule capsule, Runnable onServiceCloseCallback, boolean z9, Function1 dismissCapsuleDialogCallback) {
        AbstractCapsuleAdaptor entityCapsuleAdaptor;
        AbstractC6405j.m14278f(capsule, "capsule");
        AbstractC6405j.m14278f(onServiceCloseCallback, "onServiceCloseCallback");
        AbstractC6405j.m14278f(dismissCapsuleDialogCallback, "dismissCapsuleDialogCallback");
        if (z9) {
            for (CapsuleAction capsuleAction : capsule.getF12041g()) {
                SALoggingHelper.f11980a.getClass();
                SALoggingHelper.m5963c(capsuleAction);
            }
        }
        boolean z11 = capsule instanceof BasicCapsule;
        C12033a c12033a = f10878b;
        if (z11) {
            entityCapsuleAdaptor = new BasicCapsuleAdaptor(context, (BasicCapsule) capsule, onServiceCloseCallback, c12033a);
        } else if (capsule instanceof AiAssistCapsule) {
            AiAssistCapsule aiAssistCapsule = (AiAssistCapsule) capsule;
            entityCapsuleAdaptor = new BasicCapsuleAdaptor(context, new BasicCapsule(aiAssistCapsule.f12014e, capsule.getF12055f(), capsule.getF12041g(), aiAssistCapsule.f12015f, aiAssistCapsule.f12017h), onServiceCloseCallback, c12033a);
        } else if (capsule instanceof ExternalSearchCapsule) {
            entityCapsuleAdaptor = new ExternalSearchCapsuleAdaptor(context, (ExternalSearchCapsule) capsule, onServiceCloseCallback, c12033a);
        } else if (capsule instanceof StickerCapsule) {
            StickerCapsule stickerCapsule = (StickerCapsule) capsule;
            String str = stickerCapsule.f12067e;
            CapsuleType f12020f = capsule.getF12055f();
            List f12021g = capsule.getF12041g();
            CommonUtil.f12429a.getClass();
            entityCapsuleAdaptor = new BasicCapsuleAdaptor(context, new BasicCapsule(str, f12020f, f12021g, CommonUtil.m6081b(R.drawable.ai_select_sticker), stickerCapsule.f12069g), onServiceCloseCallback, c12033a);
        } else if (capsule instanceof QrCapsule) {
            QrCapsule qrCapsule = (QrCapsule) capsule;
            String str2 = qrCapsule.f12063e;
            CapsuleType f12020f2 = capsule.getF12055f();
            List f12021g2 = capsule.getF12041g();
            CommonUtil.f12429a.getClass();
            entityCapsuleAdaptor = new BasicCapsuleAdaptor(context, new BasicCapsule(str2, f12020f2, f12021g2, CommonUtil.m6081b(R.drawable.ai_select_qr_capsule_icon), qrCapsule.f12066h), onServiceCloseCallback, c12033a);
        } else if (capsule instanceof OtherCategoryCustomCapsule) {
            OtherCategoryCustomCapsule otherCategoryCustomCapsule = (OtherCategoryCustomCapsule) capsule;
            entityCapsuleAdaptor = new BasicCapsuleAdaptor(context, new BasicCapsule(otherCategoryCustomCapsule.f12054e, otherCategoryCustomCapsule.f12055f, capsule.getF12041g(), otherCategoryCustomCapsule.f12056g, otherCategoryCustomCapsule.f12057h), onServiceCloseCallback, c12033a);
        } else if (capsule instanceof GifCapsule) {
            GifCapsule gifCapsule = (GifCapsule) capsule;
            entityCapsuleAdaptor = new GifCapsuleAdaptor(context, new BasicCapsule(gifCapsule.f12045e, gifCapsule.f12046f, capsule.getF12041g(), gifCapsule.f12047g, gifCapsule.f12048h), onServiceCloseCallback, c12033a);
        } else if (capsule instanceof MultimodalEntityCapsule) {
            MultimodalEntityCapsule multimodalEntityCapsule = (MultimodalEntityCapsule) capsule;
            entityCapsuleAdaptor = new MultimodalEntityCapsuleAdaptor(context, new BasicCapsule(multimodalEntityCapsule.f12049e, capsule.getF12055f(), capsule.getF12041g(), multimodalEntityCapsule.f12051g, multimodalEntityCapsule.f12053i), onServiceCloseCallback, c12033a);
        } else {
            entityCapsuleAdaptor = capsule instanceof EntityCapsule ? new EntityCapsuleAdaptor(context, (EntityCapsule) capsule, onServiceCloseCallback, c12033a, dismissCapsuleDialogCallback) : new InvalidCapsuleAdaptor(context, capsule, onServiceCloseCallback, c12033a);
        }
        entityCapsuleAdaptor.f10863d = capsule.f12027d;
        return entityCapsuleAdaptor;
    }
}
