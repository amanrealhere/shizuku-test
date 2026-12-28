package com.samsung.android.spen.pen.setting;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.SpenSettingUIPenInfo;
import com.samsung.android.spen.pen.setting.common.SpenLayoutOrientation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0016\u0018\u0000 02\u00020\u0001:\u0005,-./0B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eJ\u0010\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0013\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\u0015\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u000e\u0010 \u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0005J\u0006\u0010)\u001a\u00020\fJ\u0010\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0005H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u00061"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingFavoritePenLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "mode", "", "penCount", "<init>", "(Landroid/content/Context;II)V", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingFavoritePenLayout;", "setFavoriteList", "", "list", "", "Lcom/samsung/android/spen/pen/SpenSettingUIPenInfo;", "setOnFavoriteDataChangedListener", "listener", "Lcom/samsung/android/spen/pen/setting/SpenSettingFavoritePenLayout$OnFavoriteDataChangedListener;", "setOnButtonClickListener", "Lcom/samsung/android/spen/pen/setting/SpenSettingFavoritePenLayout$OnButtonClickListener;", "setOnViewItemClickListener", "Lcom/samsung/android/spen/pen/setting/SpenSettingFavoritePenLayout$OnViewItemClickListener;", "setPenSettingButton", "", "buttonClickListener", "Landroid/view/View$OnClickListener;", "value", "Lcom/samsung/android/spen/pen/setting/common/SpenLayoutOrientation;", "layoutOrientation", "getLayoutOrientation", "()Lcom/samsung/android/spen/pen/setting/common/SpenLayoutOrientation;", "setLayoutOrientation", "(Lcom/samsung/android/spen/pen/setting/common/SpenLayoutOrientation;)V", IParameterKey.SRC_ORIENT, "index", "selectedItem", "getSelectedItem", "()I", "setSelectedItem", "(I)V", ExtensionConst.VALUE_SCS_OP_CLOSE, "setVisibility", "visibility", "OnButtonClickListener", "OnViewItemClickListener", "OnFavoriteDataChangedListener", "ViewListener", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenSettingFavoritePenLayout extends FrameLayout {
    public static final int VIEW_MODE = 1;
    private final ICoreSpenSettingFavoritePenLayout coreImpl;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingFavoritePenLayout$OnButtonClickListener;", "", "onCloseButtonClick", "", "onAddButtonClick", "onDeleteButtonClick", "onEditDoneButtonClick", "onEditCancelButtonClick", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface OnButtonClickListener {
        void onAddButtonClick();

        void onCloseButtonClick();

        void onDeleteButtonClick();

        void onEditCancelButtonClick();

        void onEditDoneButtonClick();
    }

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingFavoritePenLayout$OnFavoriteDataChangedListener;", "", "onFavoriteDataChanged", "", "list", "", "Lcom/samsung/android/spen/pen/SpenSettingUIPenInfo;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface OnFavoriteDataChangedListener {
        void onFavoriteDataChanged(List<SpenSettingUIPenInfo> list);
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingFavoritePenLayout$OnViewItemClickListener;", "", "onViewItemClick", "", "info", "Lcom/samsung/android/spen/pen/SpenSettingUIPenInfo;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface OnViewItemClickListener {
        void onViewItemClick(SpenSettingUIPenInfo info);
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingFavoritePenLayout$ViewListener;", "Lcom/samsung/android/spen/pen/setting/SpenPopupLayout$ViewListener;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface ViewListener extends SpenPopupLayout.ViewListener {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenSettingFavoritePenLayout(Context context, int i11, int i12) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        ICoreSpenSettingFavoritePenLayout iCoreSpenSettingFavoritePenLayoutCreateSpenSettingFavoritePenLayout = SpenLoader.INSTANCE.createSpenSettingFavoritePenLayout(context, i11, i12);
        if (iCoreSpenSettingFavoritePenLayoutCreateSpenSettingFavoritePenLayout == null) {
            throw new IllegalStateException("Favorite pen layout core is not available");
        }
        this.coreImpl = iCoreSpenSettingFavoritePenLayoutCreateSpenSettingFavoritePenLayout;
        addView(iCoreSpenSettingFavoritePenLayoutCreateSpenSettingFavoritePenLayout.getView(), new FrameLayout.LayoutParams(-1, -1));
    }

    public final void close() {
        this.coreImpl.close();
    }

    public final SpenLayoutOrientation getLayoutOrientation() {
        return this.coreImpl.getLayoutOrientation();
    }

    public final int getSelectedItem() {
        return this.coreImpl.getSelectedItem();
    }

    public final void setFavoriteList(List<? extends SpenSettingUIPenInfo> list) {
        ArrayList arrayList;
        ICoreSpenSettingFavoritePenLayout iCoreSpenSettingFavoritePenLayout = this.coreImpl;
        if (list != null) {
            arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((SpenSettingUIPenInfo) it.next()).ensureUiCoreImpl$SPenApi_release());
            }
        } else {
            arrayList = null;
        }
        iCoreSpenSettingFavoritePenLayout.setFavoriteList(arrayList);
    }

    public final void setLayoutOrientation(SpenLayoutOrientation value) {
        AbstractC6405j.m14278f(value, "value");
        this.coreImpl.setLayoutOrientation(value);
    }

    public final void setOnButtonClickListener(OnButtonClickListener listener) {
        this.coreImpl.setOnButtonClickListener(listener);
    }

    public final void setOnFavoriteDataChangedListener(OnFavoriteDataChangedListener listener) {
        this.coreImpl.setOnFavoriteDataChangedListener(listener);
    }

    public final void setOnViewItemClickListener(OnViewItemClickListener listener) {
        this.coreImpl.setOnViewItemClickListener(listener);
    }

    public final boolean setPenSettingButton(View.OnClickListener buttonClickListener) {
        return this.coreImpl.setPenSettingButton(buttonClickListener);
    }

    public final void setSelectedItem(int i11) {
        this.coreImpl.setSelectedItem(i11);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        this.coreImpl.setVisibility(visibility);
    }

    public final void setLayoutOrientation(int orientation) {
        SpenLayoutOrientation spenLayoutOrientationFromValue = SpenLayoutOrientation.INSTANCE.fromValue(orientation);
        if (spenLayoutOrientationFromValue != null) {
            setLayoutOrientation(spenLayoutOrientationFromValue);
        }
    }
}
