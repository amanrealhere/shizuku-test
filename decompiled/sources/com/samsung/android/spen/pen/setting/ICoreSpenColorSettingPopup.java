package com.samsung.android.spen.pen.setting;

import android.view.View;
import com.samsung.android.spen.pen.setting.colorpalette.SpenColorSettingPopup;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH&J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\fH&J\b\u0010\r\u001a\u00020\bH&J\b\u0010\u000e\u001a\u00020\bH&J\b\u0010\u000f\u001a\u00020\u0003H&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/ICoreSpenColorSettingPopup;", "", "setSelectPaletteList", "", "selectList", "", "", "setOnColorSetChangedListener", "", "listener", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenColorSettingPopup$OnColorSetChangedListener;", "setOnSelectItemListener", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenColorSettingPopup$OnSelectItemListener;", "show", "dismiss", "isShowing", "getView", "Landroid/view/View;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenColorSettingPopup {
    void dismiss();

    View getView();

    boolean isShowing();

    void setOnColorSetChangedListener(SpenColorSettingPopup.OnColorSetChangedListener listener);

    void setOnSelectItemListener(SpenColorSettingPopup.OnSelectItemListener listener);

    boolean setSelectPaletteList(List<Integer> selectList);

    void show();
}
