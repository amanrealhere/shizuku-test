package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.popup;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import com.samsung.android.app.sdk.deepsky.objectcapture.C2139R;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCapturePopup;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0012\u0010\u0013\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/OverflowPanelViewHelper;", "", "objectCapturePopup", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCapturePopup;", "context", "Landroid/content/Context;", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCapturePopup;Landroid/content/Context;)V", "calculator", "Landroid/view/View;", "sidePadding", "", "mContext", "getView", "menuItem", "Landroid/view/MenuItem;", "minimumWidth", "convertView", "calculateWidth", "createMenuButton", "shouldShowIcon", "", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class OverflowPanelViewHelper {
    private final View calculator;
    private final Context mContext;
    private final ObjectCapturePopup objectCapturePopup;
    private final int sidePadding;

    public OverflowPanelViewHelper(ObjectCapturePopup objectCapturePopup, Context context) {
        AbstractC6405j.m14278f(objectCapturePopup, "objectCapturePopup");
        AbstractC6405j.m14278f(context, "context");
        this.objectCapturePopup = objectCapturePopup;
        this.sidePadding = context.getResources().getDimensionPixelSize(C2139R.dimen.object_capture_popup_overflow_side_padding);
        this.mContext = context;
        this.calculator = createMenuButton(null);
    }

    private final View createMenuButton(MenuItem menuItem) {
        View viewCreateMenuItemButton = this.objectCapturePopup.createMenuItemButton(this.mContext, menuItem, shouldShowIcon(menuItem));
        int i11 = this.sidePadding;
        viewCreateMenuItemButton.setPadding(i11, 0, i11, 0);
        return viewCreateMenuItemButton;
    }

    private final boolean shouldShowIcon(MenuItem menuItem) {
        return menuItem != null && menuItem.getGroupId() == 16908353;
    }

    public final int calculateWidth(MenuItem menuItem) {
        AbstractC6405j.m14278f(menuItem, "menuItem");
        this.objectCapturePopup.updateMenuItemButton(this.calculator, menuItem, shouldShowIcon(menuItem));
        this.calculator.measure(0, 0);
        return this.calculator.getMeasuredWidth();
    }

    public final View getView(MenuItem menuItem, int minimumWidth, View convertView) {
        AbstractC6405j.m14278f(menuItem, "menuItem");
        if (convertView != null) {
            this.objectCapturePopup.updateMenuItemButton(convertView, menuItem, shouldShowIcon(menuItem));
        } else {
            convertView = createMenuButton(menuItem);
        }
        convertView.setMinimumWidth(minimumWidth);
        return convertView;
    }
}
