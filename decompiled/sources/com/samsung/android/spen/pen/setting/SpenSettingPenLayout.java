package com.samsung.android.spen.pen.setting;

import android.content.Context;
import android.content.pm.PackageManager;
import android.view.View;
import android.widget.FrameLayout;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.SpenSettingUIPenInfo;
import com.samsung.android.spen.pen.setting.colorpalette.SpenHSVColor;
import com.samsung.android.spen.pen.setting.colorpalette.SpenPaletteActionButtonListener;
import com.samsung.android.spen.pen.setting.common.SpenColorSource;
import com.samsung.android.spen.pen.setting.common.SpenLayoutOrientation;
import com.samsung.android.spen.pen.setting.pencommon.SpenPenInfoChangedListener;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6854c;
import mu.AbstractC7332o;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001KB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u001bJ\u0016\u0010\u001c\u001a\u00020\u00172\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001eJ\u000e\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\rJ\u0016\u0010 \u001a\u00020\u00172\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001eJ\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(J\u0016\u0010)\u001a\u00020\u00172\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\u001eJ\u0010\u0010,\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010-J\u0010\u0010,\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010.J\u0010\u0010/\u001a\u00020$2\b\u00100\u001a\u0004\u0018\u000101J\u0010\u00102\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u000101J\u000e\u00103\u001a\u00020\u00172\u0006\u00104\u001a\u00020$J\u000e\u00105\u001a\u00020\u00172\u0006\u00106\u001a\u00020$J\u001a\u00107\u001a\u00020\u00172\b\u00108\u001a\u0004\u0018\u0001092\b\u0010\u0018\u001a\u0004\u0018\u000101J\u000e\u0010:\u001a\u00020\u00172\u0006\u0010;\u001a\u00020<J\u000e\u0010:\u001a\u00020\u00172\u0006\u0010;\u001a\u00020\"J\u000e\u0010=\u001a\u00020\u00172\u0006\u0010>\u001a\u00020(J\u001c\u0010?\u001a\u00020$2\u0006\u0010@\u001a\u00020A2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020D0CJ\u0010\u0010E\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010FJ\u0006\u0010G\u001a\u00020\u0017J\b\u0010H\u001a\u00020$H\u0016J\u0010\u0010I\u001a\u00020\u00172\u0006\u0010J\u001a\u00020\"H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006L"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingPenLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "layoutInfo", "Lcom/samsung/android/spen/pen/setting/SpenPenLayoutInfo;", "<init>", "(Landroid/content/Context;Lcom/samsung/android/spen/pen/setting/SpenPenLayoutInfo;)V", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingPenLayout;", "contentView", "Landroid/view/View;", "currentInfo", "Lcom/samsung/android/spen/pen/SpenSettingUIPenInfo;", "info", "getInfo", "()Lcom/samsung/android/spen/pen/SpenSettingUIPenInfo;", "view", "getView$annotations", "()V", "getView", "()Landroid/view/View;", "setPenInfoChangedListener", "", "listener", "Lcom/samsung/android/spen/pen/setting/pencommon/SpenPenInfoChangedListener;", "setPaletteActionButtonListener", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenPaletteActionButtonListener;", "setPenInfoList", "uiInfoList", "", "setInfo", "setPalette", "paletteList", "", "setCurrentColor", "", "colorSource", "Lcom/samsung/android/spen/pen/setting/common/SpenColorSource;", "hsvColor", "", "setRecentColor", "recentList", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenHSVColor;", "setRecentColorChangedListener", "Lcom/samsung/android/spen/pen/setting/SpenRecentColorChangedListener;", "Lcom/samsung/android/spen/pen/setting/SpenSettingPenLayout$SpenRecentColorChangedListener;", "setFavoriteButton", "buttonClickListener", "Landroid/view/View$OnClickListener;", "setChangeViewModeButtonListener", "setFavoriteButtonChecked", "isChecked", "setHeaderVisibility", "isVisible", "addActionButton", "text", "", "setLayoutOrientation", IParameterKey.SRC_ORIENT, "Lcom/samsung/android/spen/pen/setting/common/SpenLayoutOrientation;", "addRecentColor", "hsv", "setCustomPatternSizes", "penName", "", "patternSizes", "", "", "setSelfClosedListener", "Lcom/samsung/android/spen/pen/setting/SpenSelfClosedListener;", ExtensionConst.VALUE_SCS_OP_CLOSE, "isShown", "setVisibility", "visibility", "SpenRecentColorChangedListener", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenSettingPenLayout extends FrameLayout {
    private final View contentView;
    private final ICoreSpenSettingPenLayout coreImpl;
    private SpenSettingUIPenInfo currentInfo;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingPenLayout$SpenRecentColorChangedListener;", "", "onRecentColorChanged", "", "list", "", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenHSVColor;", "onColorChanged", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface SpenRecentColorChangedListener {

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class DefaultImpls {
            public static void onColorChanged(SpenRecentColorChangedListener spenRecentColorChangedListener, List<SpenHSVColor> list) {
            }
        }

        void onColorChanged(List<SpenHSVColor> list);

        void onRecentColorChanged(List<SpenHSVColor> list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenSettingPenLayout(Context context, SpenPenLayoutInfo layoutInfo) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(layoutInfo, "layoutInfo");
        SpenLoader spenLoader = SpenLoader.INSTANCE;
        spenLoader.ensureCoreRuntime(context);
        layoutInfo.ensureCoreImpl$SPenApi_release();
        ICoreSpenSettingPenLayout iCoreSpenSettingPenLayoutCreateSpenSettingPenLayout = spenLoader.createSpenSettingPenLayout(context, layoutInfo);
        AbstractC6405j.m14275c(iCoreSpenSettingPenLayoutCreateSpenSettingPenLayout);
        this.coreImpl = iCoreSpenSettingPenLayoutCreateSpenSettingPenLayout;
        View view = iCoreSpenSettingPenLayoutCreateSpenSettingPenLayout.getView();
        this.contentView = view;
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        super.setVisibility(iCoreSpenSettingPenLayoutCreateSpenSettingPenLayout.getVisibility());
    }

    @InterfaceC6854c
    public static /* synthetic */ void getView$annotations() {
    }

    public final void addActionButton(CharSequence text, View.OnClickListener listener) {
        this.coreImpl.addActionButton(text, listener);
    }

    public final void addRecentColor(float[] hsv) {
        AbstractC6405j.m14278f(hsv, "hsv");
        this.coreImpl.addRecentColor(hsv);
    }

    public final void close() {
        this.coreImpl.close();
    }

    /* JADX INFO: renamed from: getInfo, reason: from getter */
    public final SpenSettingUIPenInfo getCurrentInfo() {
        return this.currentInfo;
    }

    public final View getView() {
        return this;
    }

    @Override // android.view.View
    public boolean isShown() {
        return this.coreImpl.isShown();
    }

    public final void setChangeViewModeButtonListener(View.OnClickListener listener) {
        this.coreImpl.setChangeViewModeButtonListener(listener);
    }

    public final boolean setCurrentColor(SpenColorSource colorSource, float[] hsvColor) {
        AbstractC6405j.m14278f(colorSource, "colorSource");
        AbstractC6405j.m14278f(hsvColor, "hsvColor");
        return this.coreImpl.setCurrentColor(colorSource, hsvColor);
    }

    public final boolean setCustomPatternSizes(String penName, List<Float> patternSizes) {
        AbstractC6405j.m14278f(penName, "penName");
        AbstractC6405j.m14278f(patternSizes, "patternSizes");
        return this.coreImpl.setCustomPatternSizes(penName, patternSizes);
    }

    public final boolean setFavoriteButton(View.OnClickListener buttonClickListener) {
        return this.coreImpl.setFavoriteButton(buttonClickListener);
    }

    public final void setFavoriteButtonChecked(boolean isChecked) {
        this.coreImpl.setFavoriteButtonChecked(isChecked);
    }

    public final void setHeaderVisibility(boolean isVisible) {
        this.coreImpl.setHeaderVisibility(isVisible);
    }

    public final void setInfo(SpenSettingUIPenInfo info) {
        AbstractC6405j.m14278f(info, "info");
        this.currentInfo = info;
        this.coreImpl.setInfo(info.ensureUiCoreImpl$SPenApi_release());
    }

    public final void setLayoutOrientation(SpenLayoutOrientation orientation) {
        AbstractC6405j.m14278f(orientation, "orientation");
        this.coreImpl.setLayoutOrientation(orientation);
    }

    public final void setPalette(List<Integer> paletteList) {
        this.coreImpl.setPalette(paletteList);
    }

    public final void setPaletteActionButtonListener(SpenPaletteActionButtonListener listener) {
        this.coreImpl.setPaletteActionButtonListener(listener);
    }

    public final void setPenInfoChangedListener(SpenPenInfoChangedListener listener) {
        this.coreImpl.setPenInfoChangedListener(listener);
    }

    public final void setPenInfoList(List<SpenSettingUIPenInfo> uiInfoList) {
        ArrayList arrayListM15766x0;
        ICoreSpenSettingPenLayout iCoreSpenSettingPenLayout = this.coreImpl;
        if (uiInfoList != null) {
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(uiInfoList, 10));
            Iterator<T> it = uiInfoList.iterator();
            while (it.hasNext()) {
                arrayList.add(((SpenSettingUIPenInfo) it.next()).ensureUiCoreImpl$SPenApi_release());
            }
            arrayListM15766x0 = AbstractC7332o.m15766x0(arrayList);
        } else {
            arrayListM15766x0 = null;
        }
        iCoreSpenSettingPenLayout.setPenInfoList(arrayListM15766x0);
    }

    public final void setRecentColor(List<SpenHSVColor> recentList) {
        ArrayList arrayListM15766x0;
        ICoreSpenSettingPenLayout iCoreSpenSettingPenLayout = this.coreImpl;
        if (recentList != null) {
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(recentList, 10));
            Iterator<T> it = recentList.iterator();
            while (it.hasNext()) {
                arrayList.add(new SpenHSVColor((SpenHSVColor) it.next()));
            }
            arrayListM15766x0 = AbstractC7332o.m15766x0(arrayList);
        } else {
            arrayListM15766x0 = null;
        }
        iCoreSpenSettingPenLayout.setRecentColor(arrayListM15766x0);
    }

    public final void setRecentColorChangedListener(com.samsung.android.spen.pen.setting.SpenRecentColorChangedListener listener) {
        this.coreImpl.setRecentColorChangedListener(listener);
    }

    public final void setSelfClosedListener(SpenSelfClosedListener listener) {
        this.coreImpl.setSelfClosedListener(listener);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        this.coreImpl.setVisibility(visibility);
    }

    public final void setLayoutOrientation(int orientation) {
        SpenLayoutOrientation spenLayoutOrientationFromValue = SpenLayoutOrientation.INSTANCE.fromValue(orientation);
        if (spenLayoutOrientationFromValue != null) {
            this.coreImpl.setLayoutOrientation(spenLayoutOrientationFromValue);
        }
    }

    public final void setRecentColorChangedListener(final SpenRecentColorChangedListener listener) {
        this.coreImpl.setRecentColorChangedListener(listener != null ? new com.samsung.android.spen.pen.setting.SpenRecentColorChangedListener() { // from class: com.samsung.android.spen.pen.setting.SpenSettingPenLayout$setRecentColorChangedListener$1$1
            @Override // com.samsung.android.spen.pen.setting.SpenRecentColorChangedListener
            public void onRecentColorChanged(List<SpenHSVColor> list) {
                listener.onRecentColorChanged(list != null ? AbstractC7332o.m15766x0(AbstractC7332o.m15718F(list)) : null);
            }
        } : null);
    }
}
