package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import p137f3.C4542h;

/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {

    /* JADX INFO: renamed from: a */
    public boolean f1444a;

    public Guideline(Context context) {
        super(context);
        this.f1444a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean filter) {
        this.f1444a = filter;
    }

    public void setGuidelineBegin(int margin) {
        C4542h c4542h = (C4542h) getLayoutParams();
        if (this.f1444a && c4542h.f22247a == margin) {
            return;
        }
        c4542h.f22247a = margin;
        setLayoutParams(c4542h);
    }

    public void setGuidelineEnd(int margin) {
        C4542h c4542h = (C4542h) getLayoutParams();
        if (this.f1444a && c4542h.f22249b == margin) {
            return;
        }
        c4542h.f22249b = margin;
        setLayoutParams(c4542h);
    }

    public void setGuidelinePercent(float ratio) {
        C4542h c4542h = (C4542h) getLayoutParams();
        if (this.f1444a && c4542h.f22251c == ratio) {
            return;
        }
        c4542h.f22251c = ratio;
        setLayoutParams(c4542h);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1444a = true;
        super.setVisibility(8);
    }

    public Guideline(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f1444a = true;
        super.setVisibility(8);
    }

    public Guideline(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11);
        this.f1444a = true;
        super.setVisibility(8);
    }
}
