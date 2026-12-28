package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.view.textclassifier.TextClassification;
import com.samsung.android.app.sdk.deepsky.classifier.TextClassifierExtraUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2285d implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TextClassification f11022a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EntityCapsuleConverter f11023b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f11024c;

    public /* synthetic */ C2285d(TextClassification textClassification, EntityCapsuleConverter entityCapsuleConverter, String str) {
        this.f11022a = textClassification;
        this.f11023b = entityCapsuleConverter;
        this.f11024c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws PendingIntent.CanceledException {
        RemoteAction action = (RemoteAction) obj;
        EntityCapsuleConverter.Companion companion = EntityCapsuleConverter.f10948g;
        AbstractC6405j.m14278f(action, "action");
        TextClassification textClassification = this.f11022a;
        String actionId = TextClassifierExtraUtils.getActionId(textClassification, action);
        AbstractC6405j.m14277e(actionId, "getActionId(...)");
        EntityCapsuleConverter.f10949h.mo6511c("callClassifyText, onClick, actionId: ".concat(actionId), new Object[0]);
        Rune.f13043a.getClass();
        if (Rune.m6384c() && (actionId.equals("sec.actions.intent.CREATE_EVENT") || actionId.equals("sec.actions.intent.CREATE_REMINDER"))) {
            C6237f c6237f = AbstractC0899k0.f3948a;
            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new EntityCapsuleConverter$callClassifyText$listener$1$1(this.f11023b, actionId, this.f11024c, textClassification, action, null), 3);
        } else {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            action.getActionIntent().send(activityOptionsMakeBasic.toBundle());
        }
        return Unit.f28134a;
    }
}
