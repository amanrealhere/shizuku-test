package com.samsung.android.app.sdk.deepsky.barcode.action;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.barcode.R$string;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.barcode.action.p055di.Injector;
import ee.C4247n;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/action/ViewOnMapAction;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "Landroid/content/Context;", "context", "Lee/n;", "parsedResult", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;", "injector", "<init>", "(Landroid/content/Context;Lee/n;Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;)V", "", "getTitleId", "()I", "", "getActionId", "()Ljava/lang/String;", "Landroid/content/Intent;", "getIntent", "()Landroid/content/Intent;", "Lee/n;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/di/Injector;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ViewOnMapAction extends Action {
    private final Injector injector;
    private final C4247n parsedResult;

    public /* synthetic */ ViewOnMapAction(Context context, C4247n c4247n, Injector injector, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, c4247n, (i11 & 4) != 0 ? new Injector() { // from class: com.samsung.android.app.sdk.deepsky.barcode.action.ViewOnMapAction.1
            @Override // com.samsung.android.app.sdk.deepsky.barcode.action.p055di.Injector
            public Intent getIntent() {
                return new Intent();
            }
        } : injector);
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public String getActionId() {
        return "ViewOnMap";
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public Intent getIntent() {
        Intent intent = this.injector.getIntent();
        intent.setAction("android.intent.action.VIEW");
        C4247n c4247n = this.parsedResult;
        String str = c4247n.f21465e;
        StringBuilder sb2 = new StringBuilder("geo:");
        sb2.append(c4247n.f21462b);
        sb2.append(',');
        sb2.append(c4247n.f21463c);
        double d11 = c4247n.f21464d;
        if (d11 > 0.0d) {
            sb2.append(',');
            sb2.append(d11);
        }
        if (str != null) {
            sb2.append('?');
            sb2.append(str);
        }
        intent.setData(Uri.parse(sb2.toString()));
        intent.addFlags(268435456);
        return intent;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public int getTitleId() {
        return R$string.barcode_dialog_action_view_on_map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnMapAction(Context context, C4247n parsedResult, Injector injector) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(parsedResult, "parsedResult");
        AbstractC6405j.m14278f(injector, "injector");
        this.parsedResult = parsedResult;
        this.injector = injector;
    }
}
