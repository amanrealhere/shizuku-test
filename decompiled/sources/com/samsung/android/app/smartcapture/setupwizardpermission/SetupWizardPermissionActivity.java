package com.samsung.android.app.smartcapture.setupwizardpermission;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import com.samsung.android.app.smartcapture.R;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p112e5.C4193a;
import p228j.AbstractActivityC5956p;
import p522w9.AbstractC11094hb;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/setupwizardpermission/SetupWizardPermissionActivity;", "Lj/p;", "<init>", "()V", "Landroid/view/View;", "s2", "Landroid/view/View;", "getMainView", "()Landroid/view/View;", "setMainView", "(Landroid/view/View;)V", "mainView", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SetupWizardPermissionActivity extends AbstractActivityC5956p {

    /* JADX INFO: renamed from: t2 */
    public static final /* synthetic */ int f15699t2 = 0;

    /* JADX INFO: renamed from: s2, reason: from kotlin metadata */
    public View mainView;

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String action = getIntent().getAction();
        if ("com.samsung.android.spv.ACTION_VIEW_DETAIL".equals(action) || "com.sec.android.app.secsetupwizard.APP_PERMISSIONS_FOR_CHINA".equals(action)) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.setup_wizard_app_permissions, (ViewGroup) null, false);
            this.mainView = viewInflate;
            setContentView(viewInflate);
            View view = this.mainView;
            if (view != null) {
                C4193a c4193a = new C4193a(11);
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                AbstractC3880h0.m11279i(view, c4193a);
            }
            if (this.mainView == null) {
                return;
            }
            m13645C((Toolbar) findViewById(R.id.toolbar));
            AbstractC11094hb abstractC11094hbM13647z = m13647z();
            if (abstractC11094hbM13647z != null) {
                abstractC11094hbM13647z.mo13634m(true);
            }
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        AbstractC6405j.m14278f(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        finish();
        return true;
    }

    public final void setMainView(View view) {
        this.mainView = view;
    }
}
