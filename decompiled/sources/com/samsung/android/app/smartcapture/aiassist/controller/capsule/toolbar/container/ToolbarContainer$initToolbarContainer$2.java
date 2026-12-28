package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarAddToMyCollectionButton;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "it", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarContainer$initToolbarContainer$2", m18691f = "ToolbarContainer.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ToolbarContainer$initToolbarContainer$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ToolbarContainer f11263e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarContainer$initToolbarContainer$2(ToolbarContainer toolbarContainer, Continuation continuation) {
        super(2, continuation);
        this.f11263e = toolbarContainer;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ToolbarContainer$initToolbarContainer$2(this.f11263e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ToolbarContainer$initToolbarContainer$2) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ToolbarAddToMyCollectionButton.Companion companion = ToolbarAddToMyCollectionButton.f11103g;
        Context context = this.f11263e.f11256a;
        companion.getClass();
        boolean z9 = false;
        try {
            Bundle bundleCall = context.getContentResolver().call(Uri.parse(FeatureUtils.m6379c() ? "content://com.samsung.android.onetouch.provider.collection.settings" : "content://com.samsung.android.app.memory.provider.memory"), "getOnboardingStatus", (String) null, (Bundle) null);
            if (bundleCall != null) {
                Bundle bundle = bundleCall.containsKey("onboarding_completed") ? bundleCall : null;
                if (bundle != null) {
                    z9 = bundle.getBoolean("onboarding_completed");
                }
            }
        } catch (Exception e2) {
            Log.m6507g("ToolbarAddToMyCollectionButton", "Failed to get My Collection onboarding status: " + e2);
        }
        Log.m6504d("ToolbarAddToMyCollectionButton", "My Collection onboarding completed: " + z9);
        return Boolean.valueOf(z9);
    }
}
