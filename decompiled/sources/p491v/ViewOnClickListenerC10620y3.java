package p491v;

import android.content.Context;
import android.view.View;
import android.view.Window;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p464u.C9934a;

/* JADX INFO: renamed from: v.y3 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC10620y3 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final C9934a f42423a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10625z3 f42424b;

    public ViewOnClickListenerC10620y3(C10625z3 c10625z3) {
        this.f42424b = c10625z3;
        Context context = c10625z3.f42434a.getContext();
        CharSequence charSequence = c10625z3.f42441h;
        C9934a c9934a = new C9934a();
        c9934a.f40675e = SpenSettingSelectionInfo.FIND_TYPE_WEB;
        c9934a.f40677g = SpenSettingSelectionInfo.FIND_TYPE_WEB;
        c9934a.f40682l = null;
        c9934a.f40683m = null;
        c9934a.f40684n = false;
        c9934a.f40685o = false;
        c9934a.f40686p = 16;
        c9934a.f40679i = context;
        c9934a.f40671a = charSequence;
        this.f42423a = c9934a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C10625z3 c10625z3 = this.f42424b;
        Window.Callback callback = c10625z3.f42444k;
        if (callback == null || !c10625z3.f42445l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f42423a);
    }
}
