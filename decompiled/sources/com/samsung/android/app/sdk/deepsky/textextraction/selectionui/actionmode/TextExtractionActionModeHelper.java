package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode;

import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Rect;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.textclassifier.TextClassification;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.textclassification.TextClassificationHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p008a7.C0153r;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 82\u00020\u0001:\u000298B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJc\u0010*\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020$¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u000e¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00102\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u0006:"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextExtractionActionModeHelper;", "", "Landroid/content/Context;", "context", "Landroid/view/View;", "teView", "Lcom/samsung/android/app/sdk/deepsky/textextraction/textclassification/TextClassificationHelper;", "textClassificationHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/ActionModeListener;", "listener", "<init>", "(Landroid/content/Context;Landroid/view/View;Lcom/samsung/android/app/sdk/deepsky/textextraction/textclassification/TextClassificationHelper;Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/ActionModeListener;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextExtractionActionModeHelper$ActionModeRequest;", "request", "", "showActionMode", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextExtractionActionModeHelper$ActionModeRequest;)V", "Landroid/view/ActionMode;", "startActionModeInternal", "()Landroid/view/ActionMode;", "Landroid/app/PendingIntent;", "pendingIntent", "setPendingIntent", "(Landroid/app/PendingIntent;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnToolbarMenuClickListener;", "onToolbarMenuClickListener", "setOnToolbarMenuClickListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnToolbarMenuClickListener;)V", "", "selectedText", "selectedTextForTextClassification", "leftText", "rightText", "", "Landroid/graphics/Rect;", "visibleWordsRect", "", "isVertical", "isAllTextSelected", "isMultiSelectMode", "isLongPressSelection", "isMultiSelectEnabled", "startActionMode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZZZZ)V", "stopActionMode", "()V", "Landroid/view/View;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/textclassification/TextClassificationHelper;", "actionMode", "Landroid/view/ActionMode;", "shownRequest", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextExtractionActionModeHelper$ActionModeRequest;", "pendingRequest", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextActionModeCallback;", "textActionModeCallback", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextActionModeCallback;", "Companion", "ActionModeRequest", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TextExtractionActionModeHelper {
    private ActionMode actionMode;
    private ActionModeRequest pendingRequest;
    private ActionModeRequest shownRequest;
    private final View teView;
    private final TextActionModeCallback textActionModeCallback;
    private final TextClassificationHelper textClassificationHelper;

    @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0010\b\u0082\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u0013R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b\u000b\u0010#R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b\f\u0010#R\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b\r\u0010#R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b\u000e\u0010#R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b\u000f\u0010#¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextExtractionActionModeHelper$ActionModeRequest;", "", "", "selectedText", "selectedTextForTextClassification", "leftText", "rightText", "", "Landroid/graphics/Rect;", "visibleWordsRect", "", "isVertical", "isAllTextSelected", "isMultiSelectMode", "isLongPressSelection", "isMultiSelectEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSelectedText", "getSelectedTextForTextClassification", "getLeftText", "getRightText", "Ljava/util/List;", "getVisibleWordsRect", "()Ljava/util/List;", "Z", "()Z", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class ActionModeRequest {
        private final boolean isAllTextSelected;
        private final boolean isLongPressSelection;
        private final boolean isMultiSelectEnabled;
        private final boolean isMultiSelectMode;
        private final boolean isVertical;
        private final String leftText;
        private final String rightText;
        private final String selectedText;
        private final String selectedTextForTextClassification;
        private final List<Rect> visibleWordsRect;

        public ActionModeRequest(String selectedText, String selectedTextForTextClassification, String leftText, String rightText, List<Rect> visibleWordsRect, boolean z9, boolean z11, boolean z12, boolean z13, boolean z14) {
            AbstractC6405j.m14278f(selectedText, "selectedText");
            AbstractC6405j.m14278f(selectedTextForTextClassification, "selectedTextForTextClassification");
            AbstractC6405j.m14278f(leftText, "leftText");
            AbstractC6405j.m14278f(rightText, "rightText");
            AbstractC6405j.m14278f(visibleWordsRect, "visibleWordsRect");
            this.selectedText = selectedText;
            this.selectedTextForTextClassification = selectedTextForTextClassification;
            this.leftText = leftText;
            this.rightText = rightText;
            this.visibleWordsRect = visibleWordsRect;
            this.isVertical = z9;
            this.isAllTextSelected = z11;
            this.isMultiSelectMode = z12;
            this.isLongPressSelection = z13;
            this.isMultiSelectEnabled = z14;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionModeRequest)) {
                return false;
            }
            ActionModeRequest actionModeRequest = (ActionModeRequest) other;
            return AbstractC6405j.m14274b(this.selectedText, actionModeRequest.selectedText) && AbstractC6405j.m14274b(this.selectedTextForTextClassification, actionModeRequest.selectedTextForTextClassification) && AbstractC6405j.m14274b(this.leftText, actionModeRequest.leftText) && AbstractC6405j.m14274b(this.rightText, actionModeRequest.rightText) && AbstractC6405j.m14274b(this.visibleWordsRect, actionModeRequest.visibleWordsRect) && this.isVertical == actionModeRequest.isVertical && this.isAllTextSelected == actionModeRequest.isAllTextSelected && this.isMultiSelectMode == actionModeRequest.isMultiSelectMode && this.isLongPressSelection == actionModeRequest.isLongPressSelection && this.isMultiSelectEnabled == actionModeRequest.isMultiSelectEnabled;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isMultiSelectEnabled) + AbstractC0073a.m151c(AbstractC0073a.m151c(AbstractC0073a.m151c(AbstractC0073a.m151c(AbstractC8471a.m17541b(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.selectedText.hashCode() * 31, 31, this.selectedTextForTextClassification), 31, this.leftText), 31, this.rightText), 31, this.visibleWordsRect), 31, this.isVertical), 31, this.isAllTextSelected), 31, this.isMultiSelectMode), 31, this.isLongPressSelection);
        }

        public String toString() {
            String str = this.selectedText;
            String str2 = this.selectedTextForTextClassification;
            String str3 = this.leftText;
            String str4 = this.rightText;
            List<Rect> list = this.visibleWordsRect;
            boolean z9 = this.isVertical;
            boolean z11 = this.isAllTextSelected;
            boolean z12 = this.isMultiSelectMode;
            boolean z13 = this.isLongPressSelection;
            boolean z14 = this.isMultiSelectEnabled;
            StringBuilder sbM17555p = AbstractC8471a.m17555p("ActionModeRequest(selectedText=", str, ", selectedTextForTextClassification=", str2, ", leftText=");
            AbstractC0073a.m146B(sbM17555p, str3, ", rightText=", str4, ", visibleWordsRect=");
            sbM17555p.append(list);
            sbM17555p.append(", isVertical=");
            sbM17555p.append(z9);
            sbM17555p.append(", isAllTextSelected=");
            sbM17555p.append(z11);
            sbM17555p.append(", isMultiSelectMode=");
            sbM17555p.append(z12);
            sbM17555p.append(", isLongPressSelection=");
            sbM17555p.append(z13);
            sbM17555p.append(", isMultiSelectEnabled=");
            sbM17555p.append(z14);
            sbM17555p.append(")");
            return sbM17555p.toString();
        }
    }

    public TextExtractionActionModeHelper(Context context, View teView, TextClassificationHelper textClassificationHelper, ActionModeListener listener) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(teView, "teView");
        AbstractC6405j.m14278f(textClassificationHelper, "textClassificationHelper");
        AbstractC6405j.m14278f(listener, "listener");
        this.teView = teView;
        this.textClassificationHelper = textClassificationHelper;
        TextActionModeCallback textActionModeCallback = new TextActionModeCallback(context, teView, listener);
        textActionModeCallback.setOnDestroyListener(new C0153r(20, this));
        this.textActionModeCallback = textActionModeCallback;
    }

    private final void showActionMode(ActionModeRequest request) {
        ActionMode actionModeStartActionModeInternal = startActionModeInternal();
        this.actionMode = actionModeStartActionModeInternal;
        if (actionModeStartActionModeInternal == null) {
            request = null;
        }
        this.shownRequest = request;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startActionMode$lambda$3(TextExtractionActionModeHelper textExtractionActionModeHelper, ActionModeRequest actionModeRequest, TextClassification textClassification) {
        textExtractionActionModeHelper.pendingRequest = null;
        textExtractionActionModeHelper.textActionModeCallback.setTextClassification(textClassification);
        textExtractionActionModeHelper.showActionMode(actionModeRequest);
        return Unit.f28134a;
    }

    private final ActionMode startActionModeInternal() {
        ViewParent parent = this.teView.getParent();
        if (parent == null || !this.teView.isAttachedToWindow()) {
            return null;
        }
        try {
            return parent.startActionModeForChild(this.teView, this.textActionModeCallback, 99);
        } catch (AbstractMethodError unused) {
            return parent.startActionModeForChild(this.teView, this.textActionModeCallback);
        } catch (Exception unused2) {
            LibLogger.m5342e("TextExtractionActionModeHelper", "startActionMode exception");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit textActionModeCallback$lambda$1$lambda$0(TextExtractionActionModeHelper textExtractionActionModeHelper) {
        textExtractionActionModeHelper.actionMode = null;
        textExtractionActionModeHelper.shownRequest = null;
        return Unit.f28134a;
    }

    public final void setOnToolbarMenuClickListener(TextExtractionDrawHelper.OnToolbarMenuClickListener onToolbarMenuClickListener) {
        AbstractC6405j.m14278f(onToolbarMenuClickListener, "onToolbarMenuClickListener");
        this.textActionModeCallback.setOnToolbarMenuClickListener(onToolbarMenuClickListener);
    }

    public final void setPendingIntent(PendingIntent pendingIntent) {
        this.textActionModeCallback.setPendingIntent(pendingIntent);
    }

    public final void startActionMode(String selectedText, String selectedTextForTextClassification, String leftText, String rightText, List<Rect> visibleWordsRect, boolean isVertical, boolean isAllTextSelected, boolean isMultiSelectMode, boolean isLongPressSelection, boolean isMultiSelectEnabled) {
        AbstractC6405j.m14278f(selectedText, "selectedText");
        AbstractC6405j.m14278f(selectedTextForTextClassification, "selectedTextForTextClassification");
        AbstractC6405j.m14278f(leftText, "leftText");
        AbstractC6405j.m14278f(rightText, "rightText");
        AbstractC6405j.m14278f(visibleWordsRect, "visibleWordsRect");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(visibleWordsRect, 10));
        Iterator<T> it = visibleWordsRect.iterator();
        while (it.hasNext()) {
            arrayList.add(new Rect((Rect) it.next()));
        }
        final ActionModeRequest actionModeRequest = new ActionModeRequest(selectedText, selectedTextForTextClassification, leftText, rightText, arrayList, isVertical, isAllTextSelected, isMultiSelectMode, isLongPressSelection, isMultiSelectEnabled);
        TextActionModeCallback.setSelectedTextInformation$default(this.textActionModeCallback, selectedText, visibleWordsRect, isVertical, isAllTextSelected, isMultiSelectMode, isLongPressSelection, isMultiSelectEnabled, null, 128, null);
        if (this.actionMode != null && actionModeRequest.equals(this.shownRequest)) {
            this.textClassificationHelper.cancelAsyncTask();
            this.pendingRequest = null;
            LibLogger.m5344i("TextExtractionActionModeHelper", "startActionMode skipped, already shown for the same selection");
        } else {
            if (actionModeRequest.equals(this.pendingRequest) && this.textClassificationHelper.isClassifying()) {
                LibLogger.m5344i("TextExtractionActionModeHelper", "startActionMode skipped, already requested for the same selection");
                return;
            }
            if (!isMultiSelectMode) {
                this.pendingRequest = actionModeRequest;
                TextClassificationHelper.classifyTextAsync$default(this.textClassificationHelper, selectedTextForTextClassification, leftText, rightText, false, new Function1() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextExtractionActionModeHelper.startActionMode$lambda$3(this.f9937a, actionModeRequest, (TextClassification) obj);
                    }
                }, 8, null);
            } else {
                this.textClassificationHelper.cancelAsyncTask();
                this.pendingRequest = null;
                this.textActionModeCallback.setTextClassification(null);
                showActionMode(actionModeRequest);
            }
        }
    }

    public final void stopActionMode() {
        this.textClassificationHelper.cancelAsyncTask();
        this.pendingRequest = null;
        ActionMode actionMode = this.actionMode;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.actionMode = null;
        this.shownRequest = null;
    }
}
