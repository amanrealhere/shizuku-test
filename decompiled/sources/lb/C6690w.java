package lb;

import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.android.material.textfield.TextInputLayout;
import p083d4.C3861b;
import p111e4.C4179e;

/* JADX INFO: renamed from: lb.w */
/* JADX INFO: loaded from: classes.dex */
public final class C6690w extends C3861b {

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f29234a;

    public C6690w(TextInputLayout textInputLayout) {
        this.f29234a = textInputLayout;
    }

    @Override // p083d4.C3861b
    public final void onInitializeAccessibilityNodeInfo(View view, C4179e c4179e) {
        AccessibilityNodeInfo accessibilityNodeInfo = c4179e.f21294a;
        super.onInitializeAccessibilityNodeInfo(view, c4179e);
        TextInputLayout textInputLayout = this.f29234a;
        EditText editText = textInputLayout.getEditText();
        CharSequence text = editText != null ? editText.getText() : null;
        CharSequence hint = textInputLayout.getHint();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        boolean zIsEmpty2 = TextUtils.isEmpty(hint);
        boolean z9 = textInputLayout.f7312n3;
        boolean zIsEmpty3 = TextUtils.isEmpty(error);
        boolean z11 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
        String string = !zIsEmpty2 ? hint.toString() : "";
        C6687t c6687t = textInputLayout.f7288b;
        AppCompatTextView appCompatTextView = c6687t.f29225b;
        if (appCompatTextView.getVisibility() == 0) {
            accessibilityNodeInfo.setLabelFor(appCompatTextView);
            accessibilityNodeInfo.setTraversalAfter(appCompatTextView);
        } else {
            accessibilityNodeInfo.setTraversalAfter(c6687t.f29227d);
        }
        if (!zIsEmpty) {
            c4179e.m11587j(text);
        } else if (!TextUtils.isEmpty(string)) {
            c4179e.m11587j(string);
            if (!z9 && placeholderText != null) {
                c4179e.m11587j(string + ArcCommonLog.TAG_COMMA + ((Object) placeholderText));
            }
        } else if (placeholderText != null) {
            c4179e.m11587j(placeholderText);
        }
        if (!TextUtils.isEmpty(string)) {
            accessibilityNodeInfo.setHintText(string);
            accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        }
        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
        if (z11) {
            if (zIsEmpty3) {
                error = counterOverflowDescription;
            }
            accessibilityNodeInfo.setError(error);
        }
        AppCompatTextView appCompatTextView2 = textInputLayout.f7274Q.f29204y;
        if (appCompatTextView2 != null) {
            accessibilityNodeInfo.setLabelFor(appCompatTextView2);
        }
        textInputLayout.f7290c.m14784a().mo14779m(c4179e);
    }

    @Override // p083d4.C3861b
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        this.f29234a.f7290c.m14784a().mo14780n(accessibilityEvent);
    }
}
