package com.samsung.android.app.sdk.deepsky.barcode.action.text;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.samsung.android.app.sdk.deepsky.barcode.R$string;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.barcode.action.common.ActionUtil;
import com.samsung.android.app.sdk.deepsky.barcode.action.p055di.Injector;
import ee.AbstractC4251r;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/action/text/ViewTextAction;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "Landroid/content/Context;", "context", "Lee/r;", "parsedResult", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;", "injector", "<init>", "(Landroid/content/Context;Lee/r;Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;)V", "Landroid/content/Intent;", "", "setTarget", "(Landroid/content/Intent;)V", "", "getTitleId", "()I", "", "getActionId", "()Ljava/lang/String;", "getIntent", "()Landroid/content/Intent;", "", "isActionAddible", "()Z", "Lee/r;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;", "Companion", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ViewTextAction extends Action {
    private final Injector injector;
    private final AbstractC4251r parsedResult;

    public /* synthetic */ ViewTextAction(Context context, AbstractC4251r abstractC4251r, Injector injector, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, abstractC4251r, (i11 & 4) != 0 ? new Injector() { // from class: com.samsung.android.app.sdk.deepsky.barcode.action.text.ViewTextAction.1
            @Override // com.samsung.android.app.sdk.deepsky.barcode.action.p055di.Injector
            public Intent getIntent() {
                return new Intent();
            }
        } : injector);
    }

    private final void setTarget(Intent intent) {
        if (ActionUtil.INSTANCE.isPackageInstalled(getAppContext(), "com.samsung.android.app.notes")) {
            intent.setType("text/plain");
            intent.setComponent(new ComponentName("com.samsung.android.app.notes", "com.samsung.android.app.notes.composer.ComposerBaseActivity"));
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public String getActionId() {
        return "ViewText";
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public Intent getIntent() {
        Intent intent = this.injector.getIntent();
        intent.setAction("android.intent.action.SEND");
        setTarget(intent);
        intent.putExtra("android.intent.extra.TEXT", this.parsedResult.mo11723a());
        intent.addFlags(268435456);
        return intent;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public int getTitleId() {
        return R$string.barcode_dialog_action_open_in_notes;
    }

    public final boolean isActionAddible() {
        return ActionUtil.INSTANCE.isPackageInstalled(getAppContext(), "com.samsung.android.app.notes");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewTextAction(Context context, AbstractC4251r parsedResult, Injector injector) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(parsedResult, "parsedResult");
        AbstractC6405j.m14278f(injector, "injector");
        this.parsedResult = parsedResult;
        this.injector = injector;
    }
}
