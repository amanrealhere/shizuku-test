package com.samsung.android.spen.pen.setting.colorpalette;

import android.content.Context;
import android.view.View;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.setting.ICoreSpenColorSettingPopup;
import com.samsung.android.spen.pen.setting.host.HostColorSetCheckBoxOverlayInstaller;
import com.samsung.android.spen.pen.setting.host.HostUiContext;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000f\u001a\u00020\u00102\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0017\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0018J\u0006\u0010\u0019\u001a\u00020\u0014J\u0006\u0010\u001a\u001a\u00020\u0014J\u0006\u0010\u001b\u001a\u00020\u0010R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpalette/SpenColorSettingPopup;", "", "context", "Landroid/content/Context;", "swatchList", "", "", "maxSelectCount", "<init>", "(Landroid/content/Context;Ljava/util/List;I)V", "hostContext", "coreImpl", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorSettingPopup;", "hostCheckBoxOverlayInstaller", "Lcom/samsung/android/spen/pen/setting/host/HostColorSetCheckBoxOverlayInstaller;", "setSelectPaletteList", "", "selectList", "", "setOnColorSetChangedListener", "", "listener", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenColorSettingPopup$OnColorSetChangedListener;", "setOnSelectItemListener", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenColorSettingPopup$OnSelectItemListener;", "show", "dismiss", "isShowing", "OnColorSetChangedListener", "OnSelectItemListener", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenColorSettingPopup {
    private final ICoreSpenColorSettingPopup coreImpl;
    private HostColorSetCheckBoxOverlayInstaller hostCheckBoxOverlayInstaller;
    private final Context hostContext;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpalette/SpenColorSettingPopup$OnColorSetChangedListener;", "", "onColorSetChanged", "", "paletteIds", "", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface OnColorSetChangedListener {
        void onColorSetChanged(List<Integer> paletteIds);
    }

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpalette/SpenColorSettingPopup$OnSelectItemListener;", "", "onSelectItemChanged", "", WiggleAnimationConfig.KEY_POSITION, "", "selected", "", "onSelectItemUnchanged", "reason", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenColorSettingPopup$OnSelectItemListener$UnchangedReason;", "UnchangedReason", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface OnSelectItemListener {

        @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/colorpalette/SpenColorSettingPopup$OnSelectItemListener$UnchangedReason;", "", "<init>", "(Ljava/lang/String;I)V", "MIN_VALUE_LIMIT", "MAX_VALUE_LIMIT", "UNKNOWN", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public enum UnchangedReason {
            MIN_VALUE_LIMIT,
            MAX_VALUE_LIMIT,
            UNKNOWN;

            private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }
        }

        void onSelectItemChanged(int position, boolean selected);

        void onSelectItemUnchanged(int position, UnchangedReason reason);
    }

    public SpenColorSettingPopup(Context context, List<Integer> swatchList, int i11) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(swatchList, "swatchList");
        Context contextWrap$default = HostUiContext.wrap$default(HostUiContext.INSTANCE, context, null, 2, null);
        this.hostContext = contextWrap$default;
        ICoreSpenColorSettingPopup iCoreSpenColorSettingPopupCreateSpenColorSettingPopup = SpenLoader.INSTANCE.createSpenColorSettingPopup(contextWrap$default, swatchList, i11);
        if (iCoreSpenColorSettingPopupCreateSpenColorSettingPopup == null) {
            throw new IllegalStateException("SpenLoader.createSpenColorSettingPopup returned null");
        }
        this.coreImpl = iCoreSpenColorSettingPopupCreateSpenColorSettingPopup;
    }

    public final void dismiss() {
        HostColorSetCheckBoxOverlayInstaller hostColorSetCheckBoxOverlayInstaller = this.hostCheckBoxOverlayInstaller;
        if (hostColorSetCheckBoxOverlayInstaller != null) {
            hostColorSetCheckBoxOverlayInstaller.close();
        }
        this.hostCheckBoxOverlayInstaller = null;
        this.coreImpl.dismiss();
    }

    public final boolean isShowing() {
        return this.coreImpl.isShowing();
    }

    public final void setOnColorSetChangedListener(OnColorSetChangedListener listener) {
        this.coreImpl.setOnColorSetChangedListener(listener);
    }

    public final void setOnSelectItemListener(OnSelectItemListener listener) {
        this.coreImpl.setOnSelectItemListener(listener);
    }

    public final boolean setSelectPaletteList(List<Integer> selectList) {
        return this.coreImpl.setSelectPaletteList(selectList);
    }

    public final void show() {
        this.coreImpl.show();
        View view = this.coreImpl.getView();
        if (view == null) {
            return;
        }
        HostColorSetCheckBoxOverlayInstaller hostColorSetCheckBoxOverlayInstaller = this.hostCheckBoxOverlayInstaller;
        if ((hostColorSetCheckBoxOverlayInstaller != null ? hostColorSetCheckBoxOverlayInstaller.getContentView() : null) != view) {
            HostColorSetCheckBoxOverlayInstaller hostColorSetCheckBoxOverlayInstaller2 = this.hostCheckBoxOverlayInstaller;
            if (hostColorSetCheckBoxOverlayInstaller2 != null) {
                hostColorSetCheckBoxOverlayInstaller2.close();
            }
            this.hostCheckBoxOverlayInstaller = new HostColorSetCheckBoxOverlayInstaller(view, this.hostContext);
        }
    }
}
