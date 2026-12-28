package com.samsung.android.spen.pen.setting;

import android.content.Context;
import android.content.pm.PackageManager;
import android.view.View;
import android.widget.FrameLayout;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.spen.pen.setting.host.HostSwitchOverlay;
import com.samsung.android.spen.pen.setting.host.HostSwitchOverlayInstaller;
import com.samsung.android.spen.pen.setting.host.HostUiContext;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0002)*B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u001e\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001fJ\u0006\u0010 \u001a\u00020\u001cJ\b\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020%H\u0016J\f\u0010&\u001a\u00020'*\u00020\u0015H\u0002J\f\u0010(\u001a\u00020\u0015*\u00020'H\u0002R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R(\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006+"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingSelectionLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "hostSettingsThemeName", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "hostContext", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingSelectionLayout;", "contentView", "Landroid/view/View;", "selectionInfoChangedListener", "Lcom/samsung/android/spen/pen/setting/SpenSettingSelectionLayout$SelectionInfoChangedListener;", "view", "getView$annotations", "()V", "getView", "()Landroid/view/View;", "value", "Lcom/samsung/android/spen/pen/SpenSettingSelectionInfo;", "info", "getInfo", "()Lcom/samsung/android/spen/pen/SpenSettingSelectionInfo;", "setInfo", "(Lcom/samsung/android/spen/pen/SpenSettingSelectionInfo;)V", "setSelectionInfoChangedListener", "", "listener", "setSelfClosedListener", "Lcom/samsung/android/spen/pen/setting/SpenSelfClosedListener;", ExtensionConst.VALUE_SCS_OP_CLOSE, "isShown", "", "setVisibility", "visibility", "", "toCoreInfo", "Lcom/samsung/android/spen/pen/ICoreSpenSettingSelectionInfo;", "toApiInfo", "SelectionInfoChangedListener", "ViewListener", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenSettingSelectionLayout extends FrameLayout {
    private final View contentView;
    private final ICoreSpenSettingSelectionLayout coreImpl;
    private final Context hostContext;
    private SelectionInfoChangedListener selectionInfoChangedListener;

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingSelectionLayout$SelectionInfoChangedListener;", "", "onSelectionInfoChanged", "", "selectionInfo", "Lcom/samsung/android/spen/pen/SpenSettingSelectionInfo;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface SelectionInfoChangedListener {
        void onSelectionInfoChanged(SpenSettingSelectionInfo selectionInfo);
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingSelectionLayout$ViewListener;", "Lcom/samsung/android/spen/pen/setting/SpenPopupLayout$ViewListener;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface ViewListener extends SpenPopupLayout.ViewListener {
    }

    public /* synthetic */ SpenSettingSelectionLayout(Context context, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : str);
    }

    @InterfaceC6854c
    public static /* synthetic */ void getView$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SpenSettingSelectionInfo toApiInfo(ICoreSpenSettingSelectionInfo iCoreSpenSettingSelectionInfo) {
        SpenSettingSelectionInfo spenSettingSelectionInfo = new SpenSettingSelectionInfo();
        spenSettingSelectionInfo.setType(iCoreSpenSettingSelectionInfo.getType());
        spenSettingSelectionInfo.setTypeFilter(iCoreSpenSettingSelectionInfo.getTypeFilter());
        spenSettingSelectionInfo.setIncludePartiallySelected(iCoreSpenSettingSelectionInfo.getIncludePartiallySelected());
        return spenSettingSelectionInfo;
    }

    private final ICoreSpenSettingSelectionInfo toCoreInfo(SpenSettingSelectionInfo spenSettingSelectionInfo) {
        return new ICoreSpenSettingSelectionInfo(spenSettingSelectionInfo) { // from class: com.samsung.android.spen.pen.setting.SpenSettingSelectionLayout.toCoreInfo.1
            private boolean includePartiallySelected;
            private int type;
            private int typeFilter;

            {
                this.type = spenSettingSelectionInfo.getType();
                this.typeFilter = spenSettingSelectionInfo.getTypeFilter();
                this.includePartiallySelected = spenSettingSelectionInfo.getIncludePartiallySelected();
            }

            @Override // com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo
            public boolean getIncludePartiallySelected() {
                return this.includePartiallySelected;
            }

            @Override // com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo
            public Object getRawObject() {
                return this;
            }

            @Override // com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo
            public int getType() {
                return this.type;
            }

            @Override // com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo
            public int getTypeFilter() {
                return this.typeFilter;
            }

            @Override // com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo
            public void setIncludePartiallySelected(boolean z9) {
                this.includePartiallySelected = z9;
            }

            @Override // com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo
            public void setType(int i11) {
                this.type = i11;
            }

            @Override // com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo
            public void setTypeFilter(int i11) {
                this.typeFilter = i11;
            }
        };
    }

    public final void close() {
        this.coreImpl.close();
    }

    public final SpenSettingSelectionInfo getInfo() {
        ICoreSpenSettingSelectionInfo info = this.coreImpl.getInfo();
        if (info != null) {
            return toApiInfo(info);
        }
        return null;
    }

    public final View getView() {
        return this;
    }

    @Override // android.view.View
    public boolean isShown() {
        return this.coreImpl.isShown();
    }

    public final void setInfo(SpenSettingSelectionInfo spenSettingSelectionInfo) {
        this.coreImpl.setInfo(spenSettingSelectionInfo != null ? toCoreInfo(spenSettingSelectionInfo) : null);
    }

    public final void setSelectionInfoChangedListener(final SelectionInfoChangedListener listener) {
        this.selectionInfoChangedListener = listener;
        this.coreImpl.setSelectionInfoChangedListener(listener != null ? new ICoreSpenSettingSelectionLayout.SelectionInfoChangedListener() { // from class: com.samsung.android.spen.pen.setting.SpenSettingSelectionLayout$setSelectionInfoChangedListener$1$1
            @Override // com.samsung.android.spen.pen.setting.ICoreSpenSettingSelectionLayout.SelectionInfoChangedListener
            public void onSelectionInfoChanged(ICoreSpenSettingSelectionInfo info) {
                listener.onSelectionInfoChanged(info != null ? this.toApiInfo(info) : null);
            }
        } : null);
    }

    public final void setSelfClosedListener(SpenSelfClosedListener listener) {
        this.coreImpl.setSelfClosedListener(listener);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        this.coreImpl.setVisibility(visibility);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenSettingSelectionLayout(Context context, String str) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        Context contextWrap = HostUiContext.INSTANCE.wrap(context, str);
        this.hostContext = contextWrap;
        SpenLoader spenLoader = SpenLoader.INSTANCE;
        spenLoader.ensureCoreRuntime(contextWrap);
        ICoreSpenSettingSelectionLayout iCoreSpenSettingSelectionLayoutCreateSpenSettingSelectionLayout = spenLoader.createSpenSettingSelectionLayout(contextWrap);
        if (iCoreSpenSettingSelectionLayoutCreateSpenSettingSelectionLayout == null) {
            throw new IllegalStateException("Unable to create SpenSettingSelectionLayout: spen-core runtime is unavailable.");
        }
        this.coreImpl = iCoreSpenSettingSelectionLayoutCreateSpenSettingSelectionLayout;
        View view = iCoreSpenSettingSelectionLayoutCreateSpenSettingSelectionLayout.getView();
        this.contentView = view;
        addView(view, new FrameLayout.LayoutParams(-1, -1));
        super.setVisibility(iCoreSpenSettingSelectionLayoutCreateSpenSettingSelectionLayout.getVisibility());
        HostSwitchOverlayInstaller.INSTANCE.installWhenReady(view, contextWrap, HostSwitchOverlay.INSTANCE.getSELECTION_SWITCH_ID_NAMES());
    }
}
