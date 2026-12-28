package com.samsung.android.spen.pen.setting;

import android.content.Context;
import android.content.pm.PackageManager;
import android.view.View;
import android.widget.FrameLayout;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.ICoreSpenSettingRemoverInfo;
import com.samsung.android.spen.pen.SpenSettingRemoverInfo;
import com.samsung.android.spen.pen.setting.host.HostSwitchOverlay;
import com.samsung.android.spen.pen.setting.host.HostSwitchOverlayInstaller;
import com.samsung.android.spen.pen.setting.host.HostUiContext;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$J\u0010\u0010%\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010&J\u000e\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020)J\u0010\u0010*\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010+J\u0006\u0010,\u001a\u00020\"J\b\u0010-\u001a\u00020\u0005H\u0016J\b\u0010.\u001a\u00020/H\u0016J\u0010\u00100\u001a\u00020\"2\u0006\u00101\u001a\u00020/H\u0016R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u000e8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R(\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR4\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001b2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00062"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/SpenSettingRemoverLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "supportHighlighterOnly", "", "hostSettingsThemeName", "", "<init>", "(Landroid/content/Context;ZLjava/lang/String;)V", "hostContext", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingRemoverLayout;", "contentView", "Landroid/view/View;", "view", "getView$annotations", "()V", "getView", "()Landroid/view/View;", "value", "Lcom/samsung/android/spen/pen/SpenSettingRemoverInfo;", "info", "getInfo", "()Lcom/samsung/android/spen/pen/SpenSettingRemoverInfo;", "setInfo", "(Lcom/samsung/android/spen/pen/SpenSettingRemoverInfo;)V", "", "removerInfoList", "getRemoverInfoList", "()[Lcom/samsung/android/spen/pen/SpenSettingRemoverInfo;", "setRemoverInfoList", "([Lcom/samsung/android/spen/pen/SpenSettingRemoverInfo;)V", "setRemoverInfoChangedListener", "", "listener", "Lcom/samsung/android/spen/pen/setting/ISpenSettingRemover$RemoverInfoChangedListener;", "setRemoverListener", "Lcom/samsung/android/spen/pen/setting/ISpenSettingRemover$EventListener;", "setTitle", "text", "", "setSelfClosedListener", "Lcom/samsung/android/spen/pen/setting/SpenSelfClosedListener;", ExtensionConst.VALUE_SCS_OP_CLOSE, "isShown", "getVisibility", "", "setVisibility", "visibility", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenSettingRemoverLayout extends FrameLayout {
    private final View contentView;
    private final ICoreSpenSettingRemoverLayout coreImpl;
    private final Context hostContext;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpenSettingRemoverLayout(Context context, boolean z9) {
        this(context, z9, null, 4, null);
        AbstractC6405j.m14278f(context, "context");
    }

    @InterfaceC6854c
    public static /* synthetic */ void getView$annotations() {
    }

    public final void close() {
        this.coreImpl.close();
    }

    public final SpenSettingRemoverInfo getInfo() {
        ICoreSpenSettingRemoverInfo info = this.coreImpl.getInfo();
        if (info != null) {
            return new SpenSettingRemoverInfo(info);
        }
        return null;
    }

    public final SpenSettingRemoverInfo[] getRemoverInfoList() {
        return null;
    }

    public final View getView() {
        return this;
    }

    @Override // android.view.View
    public int getVisibility() {
        return this.coreImpl.getVisibility();
    }

    @Override // android.view.View
    public boolean isShown() {
        return this.coreImpl.isShown();
    }

    public final void setInfo(SpenSettingRemoverInfo spenSettingRemoverInfo) {
        this.coreImpl.setInfo(spenSettingRemoverInfo != null ? spenSettingRemoverInfo.ensureCoreImpl$SPenApi_release() : null);
    }

    public final void setRemoverInfoChangedListener(ISpenSettingRemover.RemoverInfoChangedListener listener) {
        this.coreImpl.setRemoverInfoChangedListener(listener);
    }

    public final void setRemoverInfoList(SpenSettingRemoverInfo[] spenSettingRemoverInfoArr) {
    }

    public final void setRemoverListener(ISpenSettingRemover.EventListener listener) {
        this.coreImpl.setRemoverListener(listener);
    }

    public final void setSelfClosedListener(SpenSelfClosedListener listener) {
        this.coreImpl.setSelfClosedListener(listener);
    }

    public final void setTitle(CharSequence text) {
        AbstractC6405j.m14278f(text, "text");
        this.coreImpl.setTitle(text);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        this.coreImpl.setVisibility(visibility);
    }

    public /* synthetic */ SpenSettingRemoverLayout(Context context, boolean z9, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, z9, (i11 & 4) != 0 ? null : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenSettingRemoverLayout(Context context, boolean z9, String str) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        Context contextWrap = HostUiContext.INSTANCE.wrap(context, str);
        this.hostContext = contextWrap;
        SpenLoader spenLoader = SpenLoader.INSTANCE;
        spenLoader.ensureCoreRuntime(contextWrap);
        ICoreSpenSettingRemoverLayout iCoreSpenSettingRemoverLayoutCreateSpenSettingRemoverLayout = spenLoader.createSpenSettingRemoverLayout(contextWrap, z9);
        if (iCoreSpenSettingRemoverLayoutCreateSpenSettingRemoverLayout != null) {
            this.coreImpl = iCoreSpenSettingRemoverLayoutCreateSpenSettingRemoverLayout;
            View view = iCoreSpenSettingRemoverLayoutCreateSpenSettingRemoverLayout.getView();
            this.contentView = view;
            addView(view, new FrameLayout.LayoutParams(-1, -1));
            super.setVisibility(iCoreSpenSettingRemoverLayoutCreateSpenSettingRemoverLayout.getVisibility());
            HostSwitchOverlayInstaller.INSTANCE.installWhenReady(view, contextWrap, HostSwitchOverlay.INSTANCE.getREMOVER_SWITCH_ID_NAMES());
            return;
        }
        throw new IllegalStateException("Unable to create SpenSettingRemoverLayout: spen-core runtime is unavailable.");
    }
}
