package af;

import android.app.AlertDialog;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ScrollView;
import com.samsung.android.aidrawing.databinding.AiDrawingFtuDialogBinding;
import com.samsung.android.aidrawing.settings.AiDrawingFtuDialog;
import com.samsung.android.aidrawing.settings.AiDrawingFtuDialogActivity;
import com.samsung.android.app.smartcapture.R;
import kotlin.jvm.internal.AbstractC6405j;
import p081d2.C3790r;

/* JADX INFO: renamed from: af.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewTreeObserverOnScrollChangedListenerC0243a implements ViewTreeObserver.OnScrollChangedListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f730a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f731b;

    public /* synthetic */ ViewTreeObserverOnScrollChangedListenerC0243a(int i11, Object obj) {
        this.f730a = i11;
        this.f731b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        Button button;
        ScrollView scrollView;
        View childAt;
        ScrollView scrollView2;
        ScrollView scrollView3;
        int i11 = this.f730a;
        Object obj = this.f731b;
        switch (i11) {
            case 0:
                AiDrawingFtuDialog aiDrawingFtuDialog = (AiDrawingFtuDialog) obj;
                AiDrawingFtuDialogBinding aiDrawingFtuDialogBinding = aiDrawingFtuDialog.f9458d;
                AiDrawingFtuDialogActivity aiDrawingFtuDialogActivity = aiDrawingFtuDialog.f9455a;
                int scrollY = (aiDrawingFtuDialogBinding == null || (scrollView3 = aiDrawingFtuDialogBinding.f8824k2) == null) ? 0 : scrollView3.getScrollY();
                AiDrawingFtuDialogBinding aiDrawingFtuDialogBinding2 = aiDrawingFtuDialog.f9458d;
                int bottom = (aiDrawingFtuDialogBinding2 == null || (scrollView2 = aiDrawingFtuDialogBinding2.f8824k2) == null) ? 0 : scrollView2.getBottom();
                AiDrawingFtuDialogBinding aiDrawingFtuDialogBinding3 = aiDrawingFtuDialog.f9458d;
                int height = (aiDrawingFtuDialogBinding3 == null || (scrollView = aiDrawingFtuDialogBinding3.f8824k2) == null || (childAt = scrollView.getChildAt(0)) == null) ? 0 : childAt.getHeight();
                AlertDialog alertDialog = aiDrawingFtuDialog.f9457c;
                if (alertDialog != null && (button = alertDialog.getButton(-1)) != null) {
                    if (scrollY + bottom != height) {
                        if (!AbstractC6405j.m14274b(button.getText(), aiDrawingFtuDialogActivity.getString(R.string.ai_drawing_more))) {
                            button.setText(aiDrawingFtuDialogActivity.getString(R.string.ai_drawing_more));
                            button.setOnTouchListener(aiDrawingFtuDialog.f9459e);
                        }
                    } else if (!AbstractC6405j.m14274b(button.getText(), aiDrawingFtuDialog.m5026a())) {
                        button.setText(aiDrawingFtuDialog.m5026a());
                        button.setOnTouchListener(null);
                        button.setOnClickListener(new ViewOnClickListenerC0248f(0, aiDrawingFtuDialog));
                    }
                    break;
                }
                break;
            default:
                ((C3790r) obj).m11130C();
                break;
        }
    }
}
