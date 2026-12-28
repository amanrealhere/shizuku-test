package p546xa;

import ac.C0222h;
import android.view.View;
import androidx.core.util.Supplier;
import ca.InterfaceC1606d;
import ca.InterfaceC1607e;
import com.samsung.android.aidrawing.scs.C2081a;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.solution.solutionadapter.mlkit.MlkitModelDownloadRequester;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.OnCompleteListener;
import com.samsung.android.sdk.scs.base.tasks.Task;
import java.util.Iterator;
import ng.C7548a;
import p083d4.C3896m1;
import p083d4.InterfaceC3894m;
import p434ry.C9275a1;
import p609zb.C13075b;
import p609zb.C13081h;

/* JADX INFO: renamed from: xa.n0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C11991n0 implements Supplier, OnCompleteListener, InterfaceC3894m, InterfaceC1607e, InterfaceC1606d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45614a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f45615b;

    public /* synthetic */ C11991n0(int i11, Object obj) {
        this.f45614a = i11;
        this.f45615b = obj;
    }

    /* JADX INFO: renamed from: a */
    public Iterator m21398a(C0222h c0222h, CharSequence charSequence) {
        int i11 = this.f45614a;
        Object obj = this.f45615b;
        switch (i11) {
            case 2:
                return new C13081h(c0222h, charSequence, (String) obj, 1);
            default:
                return new C13081h(c0222h, charSequence, (C13075b) obj, 0);
        }
    }

    @Override // androidx.core.util.Supplier
    public Object get() {
        return ((CapsuleController) this.f45615b).f10784o.f10852c;
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i11 = this.f45614a;
        Object obj = this.f45615b;
        switch (i11) {
            case 4:
                ((C7548a) obj).invoke(task);
                break;
            default:
                ((C2081a) obj).invoke(task);
                break;
        }
    }

    @Override // ca.InterfaceC1607e
    public void onSuccess(Object obj) {
        ((C9275a1) this.f45615b).invoke(obj);
    }

    @Override // ca.InterfaceC1606d
    /* JADX INFO: renamed from: p */
    public void mo2961p(Exception exc) {
        ((MlkitModelDownloadRequester) this.f45615b).f17064a.mo6510b(AbstractC2834b.m8492i("model download failed : ", exc.getMessage()), new Object[0]);
    }

    @Override // p083d4.InterfaceC3894m
    /* JADX INFO: renamed from: s */
    public C3896m1 mo49s(View view, C3896m1 c3896m1) {
        return ViewTableResultViewDialog._init_$lambda$12((ViewTableResultViewDialog) this.f45615b, view, c3896m1);
    }
}
