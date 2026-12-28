package p278l5;

import android.view.MotionEvent;
import android.view.View;
import androidx.picker.widget.SeslDatePicker;

/* JADX INFO: renamed from: l5.b */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC6580b implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SeslDatePicker f28753a;

    public ViewOnTouchListenerC6580b(SeslDatePicker seslDatePicker) {
        this.f28753a = seslDatePicker;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        }
        this.f28753a.m1566n();
        return false;
    }
}
