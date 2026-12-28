package p175gk;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenwriter.utils.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.screenwriter.widget.DrawSettingView;
import com.samsung.android.app.smartcapture.toolbar.model.SettingColorPaletteData;
import com.samsung.android.app.smartcapture.toolbar.model.SettingFavoritePenData;
import com.samsung.android.app.smartcapture.toolbar.model.SettingPenInfoData;
import com.samsung.android.spen.pen.SpenSettingUIPenInfo;
import com.samsung.android.spen.pen.engine.SpenColorPickerListener;
import com.samsung.android.spen.pen.setting.SpenRecentColorChangedListener;
import com.samsung.android.spen.pen.setting.SpenSelfClosedListener;
import com.samsung.android.spen.pen.setting.SpenSettingFavoritePenLayout;
import com.samsung.android.spen.pen.setting.colorpalette.SpenColorSettingPopup;
import com.samsung.android.spen.pen.setting.pencommon.SpenPenInfoChangedListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: gk.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5138a implements SpenColorPickerListener, SpenSelfClosedListener, SpenRecentColorChangedListener, SpenColorSettingPopup.OnColorSetChangedListener, SpenPenInfoChangedListener, SpenSettingFavoritePenLayout.OnFavoriteDataChangedListener, SpenSettingFavoritePenLayout.OnViewItemClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24078a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DrawSettingView f24079b;

    public /* synthetic */ C5138a(DrawSettingView drawSettingView, int i11) {
        this.f24078a = i11;
        this.f24079b = drawSettingView;
    }

    @Override // com.samsung.android.spen.pen.engine.SpenColorPickerListener
    public void onColorPicked(int i11, float f11, float f12) {
        int i12 = (int) f11;
        int i13 = (int) f12;
        DrawSettingView drawSettingView = this.f24079b;
        Bitmap bitmap = drawSettingView.f15678q;
        if (bitmap != null && !bitmap.isRecycled() && i12 >= 0 && i13 >= 0 && i12 < bitmap.getWidth() && i13 < bitmap.getHeight()) {
            i11 = bitmap.getPixel(i12, i13);
        }
        drawSettingView.f15675n.setColor(i11);
    }

    @Override // com.samsung.android.spen.pen.setting.colorpalette.SpenColorSettingPopup.OnColorSetChangedListener
    public void onColorSetChanged(List list) {
        DrawSettingView drawSettingView = this.f24079b;
        SettingColorPaletteData settingColorPaletteData = drawSettingView.f15666e;
        if (list == null) {
            settingColorPaletteData.getClass();
        } else {
            ArrayList arrayList = settingColorPaletteData.f17688a;
            if (arrayList == null) {
                settingColorPaletteData.f17688a = new ArrayList();
            } else {
                arrayList.clear();
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                sb2.append(num);
                sb2.append(";");
                settingColorPaletteData.f17688a.add(num);
            }
            Log.m6504d("SettingColorPaletteData", "setSelectList : " + ((Object) sb2));
            SharedPreferences.Editor editorEdit = settingColorPaletteData.f17689b.edit();
            editorEdit.putString("KEY_SETTING_COLOR_PALETTE", sb2.toString());
            editorEdit.apply();
        }
        drawSettingView.f15672k.setPalette(new ArrayList(list));
        drawSettingView.f15673l.setPalette(new ArrayList(list));
    }

    @Override // com.samsung.android.spen.pen.setting.SpenSettingFavoritePenLayout.OnFavoriteDataChangedListener
    public void onFavoriteDataChanged(List list) {
        Log.m6501a("DrawSettingView", "onFavoriteDataChanged : " + list.size());
        SettingFavoritePenData settingFavoritePenData = this.f24079b.f15669h;
        settingFavoritePenData.f17692a.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            settingFavoritePenData.f17692a.add(new SpenSettingUIPenInfo((SpenSettingUIPenInfo) it.next()));
        }
        settingFavoritePenData.m8317b();
    }

    @Override // com.samsung.android.spen.pen.setting.pencommon.SpenPenInfoChangedListener
    public void onPenInfoChanged(SpenSettingUIPenInfo spenSettingUIPenInfo) {
        int i11 = this.f24078a;
        DrawSettingView drawSettingView = this.f24079b;
        switch (i11) {
            case 5:
                drawSettingView.f15672k.setFavoriteButtonChecked(drawSettingView.f15669h.m8316a(spenSettingUIPenInfo));
                drawSettingView.m7600j(spenSettingUIPenInfo.getName());
                drawSettingView.m7603m(spenSettingUIPenInfo.getColor());
                drawSettingView.f15662a.setPenSettingInfo(spenSettingUIPenInfo);
                drawSettingView.f15667f.m8320c(spenSettingUIPenInfo);
                if (drawSettingView.f15670i != 3) {
                    drawSettingView.m7601k(1);
                }
                SpenSettingUIPenInfo spenSettingUIPenInfo2 = drawSettingView.f15671j;
                if (spenSettingUIPenInfo2 != null) {
                    if (!spenSettingUIPenInfo2.getName().equals(spenSettingUIPenInfo.getName())) {
                        String name = spenSettingUIPenInfo.getName();
                        SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
                        SmartCaptureSamsungAnalyticsUtils.m6196b("365", "3651", name);
                    }
                    if (drawSettingView.f15671j.getColor() != spenSettingUIPenInfo.getColor()) {
                        SamsungAnalyticsUtils samsungAnalyticsUtils2 = SamsungAnalyticsUtils.f15652a;
                        SmartCaptureSamsungAnalyticsUtils.m6195a("365", "3653");
                        SmartCaptureSamsungAnalyticsUtils.m6196b("365", "3654", drawSettingView.f15670i != 1 ? "1" : "0");
                    }
                    if (drawSettingView.f15671j.getSizeLevel() != spenSettingUIPenInfo.getSizeLevel()) {
                        int sizeLevel = spenSettingUIPenInfo.getSizeLevel();
                        SamsungAnalyticsUtils samsungAnalyticsUtils3 = SamsungAnalyticsUtils.f15652a;
                        SmartCaptureSamsungAnalyticsUtils.m6196b("365", "3652", String.valueOf(sizeLevel));
                    }
                }
                drawSettingView.f15671j = spenSettingUIPenInfo;
                break;
            default:
                drawSettingView.f15680s = spenSettingUIPenInfo;
                break;
        }
    }

    @Override // com.samsung.android.spen.pen.setting.SpenRecentColorChangedListener
    public void onRecentColorChanged(List list) {
        int i11 = this.f24078a;
        DrawSettingView drawSettingView = this.f24079b;
        switch (i11) {
            case 2:
                drawSettingView.f15668g.m8315b(list);
                break;
            default:
                drawSettingView.f15668g.m8315b(list);
                break;
        }
    }

    @Override // com.samsung.android.spen.pen.setting.SpenSelfClosedListener
    public void onSelfClosed() {
        DrawSettingView drawSettingView = this.f24079b;
        drawSettingView.f15673l.setRecentColor(drawSettingView.f15668g.m8314a());
    }

    @Override // com.samsung.android.spen.pen.setting.SpenSettingFavoritePenLayout.OnViewItemClickListener
    public void onViewItemClick(SpenSettingUIPenInfo spenSettingUIPenInfo) {
        DrawSettingView drawSettingView = this.f24079b;
        drawSettingView.f15674m.setVisibility(8);
        drawSettingView.m7600j(spenSettingUIPenInfo.getName());
        drawSettingView.m7603m(spenSettingUIPenInfo.getColor());
        drawSettingView.f15662a.setPenSettingInfo(spenSettingUIPenInfo);
        drawSettingView.f15672k.setInfo(spenSettingUIPenInfo);
        SettingPenInfoData settingPenInfoData = drawSettingView.f15667f;
        settingPenInfoData.m8320c(spenSettingUIPenInfo);
        settingPenInfoData.m8319b();
    }
}
