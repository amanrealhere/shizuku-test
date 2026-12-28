package vg;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog$show$dialog$1;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.BasicCapsuleMenuDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import com.samsung.android.ocr.AbstractC2834b;

/* JADX INFO: renamed from: vg.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC10758c implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42919a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42920b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f42921c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f42922d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ View f42923e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f42924f;

    public /* synthetic */ ViewOnClickListenerC10758c(Object obj, Object obj2, Object obj3, View view, Object obj4, int i11) {
        this.f42919a = i11;
        this.f42920b = obj;
        this.f42921c = obj2;
        this.f42922d = obj3;
        this.f42923e = view;
        this.f42924f = obj4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f42919a) {
            case 0:
                EditEventDialog.m5563d((InputMethodManager) this.f42920b, (EditEventDialog$show$dialog$1) this.f42921c, (EditText) this.f42922d, (EditText) this.f42923e, (EditEventDialog) this.f42924f, 1, true);
                break;
            case 1:
                EditEventDialog.m5563d((InputMethodManager) this.f42920b, (EditEventDialog$show$dialog$1) this.f42921c, (EditText) this.f42922d, (EditText) this.f42923e, (EditEventDialog) this.f42924f, 2, true);
                break;
            case 2:
                EditEventDialog.m5563d((InputMethodManager) this.f42920b, (EditEventDialog$show$dialog$1) this.f42921c, (EditText) this.f42922d, (EditText) this.f42923e, (EditEventDialog) this.f42924f, 1, false);
                break;
            case 3:
                EditEventDialog.m5563d((InputMethodManager) this.f42920b, (EditEventDialog$show$dialog$1) this.f42921c, (EditText) this.f42922d, (EditText) this.f42923e, (EditEventDialog) this.f42924f, 2, false);
                break;
            default:
                BasicCapsuleMenuDrawHelper basicCapsuleMenuDrawHelper = (BasicCapsuleMenuDrawHelper) this.f42920b;
                Capsule capsule = (Capsule) this.f42921c;
                AbstractCapsuleAdaptor abstractCapsuleAdaptor = (AbstractCapsuleAdaptor) this.f42922d;
                Context context = (Context) this.f42924f;
                basicCapsuleMenuDrawHelper.f11035a.m6514d(AbstractC2834b.m8492i("click capsule in more button, title = ", basicCapsuleMenuDrawHelper.mo5758c(capsule)), new Object[0]);
                basicCapsuleMenuDrawHelper.mo5760e(context);
                abstractCapsuleAdaptor.mo5548k().run();
                break;
        }
    }
}
