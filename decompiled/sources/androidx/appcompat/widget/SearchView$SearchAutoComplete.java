package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.MOCRLang;
import p491v.AbstractC10534h2;
import p491v.C10571p;
import p491v.RunnableC10548k1;

/* JADX INFO: loaded from: classes.dex */
public class SearchView$SearchAutoComplete extends C10571p {

    /* JADX INFO: renamed from: d */
    public int f1026d;

    /* JADX INFO: renamed from: e */
    public boolean f1027e;

    /* JADX INFO: renamed from: f */
    public final RunnableC10548k1 f1028f;

    /* JADX INFO: renamed from: s */
    public boolean f1029s;

    public SearchView$SearchAutoComplete(Context context) {
        this(context, null);
    }

    private int getSearchViewTextMinWidthDp() {
        Configuration configuration = getResources().getConfiguration();
        int i11 = configuration.screenWidthDp;
        int i12 = configuration.screenHeightDp;
        if (i11 >= 960 && i12 >= 720 && configuration.orientation == 2) {
            return 256;
        }
        if (i11 >= 600) {
            return 192;
        }
        if (i11 < 640 || i12 < 480) {
            return MOCRLang.GURMUKHI;
        }
        return 192;
    }

    @Override // android.widget.AutoCompleteTextView
    public final boolean enoughToFilter() {
        return this.f1026d <= 0 || super.enoughToFilter();
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // p491v.C10571p, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (this.f1027e) {
            RunnableC10548k1 runnableC10548k1 = this.f1028f;
            removeCallbacks(runnableC10548k1);
            post(runnableC10548k1);
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z9, int i11, Rect rect) {
        super.onFocusChanged(z9, i11, rect);
        throw null;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        super.onTextChanged(charSequence, i11, i12, i13);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z9) {
        super.onWindowFocusChanged(z9);
        if (z9) {
            throw null;
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public final void performCompletion() {
    }

    @Override // android.widget.AutoCompleteTextView
    public final void replaceText(CharSequence charSequence) {
    }

    public void setImeVisibility(boolean z9) {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        RunnableC10548k1 runnableC10548k1 = this.f1028f;
        if (!z9) {
            this.f1027e = false;
            removeCallbacks(runnableC10548k1);
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        } else {
            if (!inputMethodManager.isActive(this)) {
                this.f1027e = true;
                return;
            }
            this.f1027e = false;
            removeCallbacks(runnableC10548k1);
            inputMethodManager.showSoftInput(this, 0);
        }
    }

    public void setNotCallShowSoftInput(boolean z9) {
        this.f1029s = z9;
    }

    public void setSearchView(AbstractC10534h2 abstractC10534h2) {
    }

    @Override // android.widget.AutoCompleteTextView
    public void setThreshold(int i11) {
        super.setThreshold(i11);
        this.f1026d = i11;
    }

    public SearchView$SearchAutoComplete(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
    }

    public SearchView$SearchAutoComplete(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f1028f = new RunnableC10548k1(1, this);
        this.f1026d = getThreshold();
    }
}
