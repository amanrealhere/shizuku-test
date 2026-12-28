package com.samsung.android.app.smartcapture.toolbar.model;

import android.content.SharedPreferences;
import android.graphics.Color;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.spen.pen.SpenSettingUIPenInfo;
import com.samsung.android.spen.pen.pen.SpenPenManager;
import java.util.ArrayList;
import java.util.Iterator;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
public class SettingFavoritePenData {

    /* JADX INFO: renamed from: c */
    public final SharedPreferences f17694c;

    /* JADX INFO: renamed from: b */
    public final ArrayList f17693b = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final ArrayList f17692a = new ArrayList();

    public interface FavoritePenInfoChangeListener {
        /* JADX INFO: renamed from: a */
        void mo7608a(ArrayList arrayList);
    }

    public SettingFavoritePenData(SharedPreferences sharedPreferences) {
        this.f17694c = sharedPreferences;
        String string = sharedPreferences.getString("KEY_SETTING_FAVORITEPEN_INFO", "");
        if (string.isEmpty()) {
            return;
        }
        String[] strArrSplit = string.split(";");
        int i11 = Integer.parseInt(strArrSplit[0]);
        Log.m6504d("SettingFavoritePenData", "getFavoritePenList penCount = " + i11);
        for (int i12 = 1; i12 <= i11; i12++) {
            String[] strArrSplit2 = strArrSplit[i12].split(":");
            SpenSettingUIPenInfo spenSettingUIPenInfo = new SpenSettingUIPenInfo();
            spenSettingUIPenInfo.setColor(Integer.parseInt(strArrSplit2[0]));
            spenSettingUIPenInfo.setCurvable(Boolean.parseBoolean(strArrSplit2[1]));
            spenSettingUIPenInfo.setName(strArrSplit2[2]);
            spenSettingUIPenInfo.setSize(Float.parseFloat(strArrSplit2[3]));
            spenSettingUIPenInfo.setSizeLevel(Integer.parseInt(strArrSplit2[4]));
            spenSettingUIPenInfo.getHsv()[0] = Float.parseFloat(strArrSplit2[5]);
            spenSettingUIPenInfo.getHsv()[1] = Float.parseFloat(strArrSplit2[6]);
            spenSettingUIPenInfo.getHsv()[2] = Float.parseFloat(strArrSplit2[7]);
            if ((spenSettingUIPenInfo.getColor() | (-16777216)) != Color.HSVToColor(spenSettingUIPenInfo.getHsv())) {
                Log.m6504d("SettingFavoritePenData", "Different with color and hsv");
                Color.colorToHSV(spenSettingUIPenInfo.getColor(), spenSettingUIPenInfo.getHsv());
            }
            if (spenSettingUIPenInfo.getName().equals("com.samsung.android.sdk.pen.pen.preload.Marker") || spenSettingUIPenInfo.getName().equals(SpenPenManager.SPEN_MARKER2)) {
                spenSettingUIPenInfo.setName("com.samsung.android.sdk.pen.pen.preload.Marker4");
            }
            if (spenSettingUIPenInfo.getName().equals("com.samsung.android.sdk.pen.pen.preload.InkPen")) {
                spenSettingUIPenInfo.setName("com.samsung.android.sdk.pen.pen.preload.InkPen2");
            }
            if (strArrSplit2.length > 8) {
                spenSettingUIPenInfo.setColorUIInfo(Integer.parseInt(strArrSplit2[8]));
            }
            if (strArrSplit2.length > 9) {
                spenSettingUIPenInfo.setParticleSize(Float.parseFloat(strArrSplit2[9]));
            }
            if (strArrSplit2.length > 10) {
                spenSettingUIPenInfo.setFixedWidth(Boolean.parseBoolean(strArrSplit2[10]));
            }
            this.f17692a.add(spenSettingUIPenInfo);
            Log.m6504d("SettingFavoritePenData", "loadFavoritePenData [" + i12 + "] " + spenSettingUIPenInfo.getName() + ":" + spenSettingUIPenInfo.getColor() + ":" + spenSettingUIPenInfo.getSize() + ":" + spenSettingUIPenInfo.isCurvable() + ":" + spenSettingUIPenInfo.getSizeLevel() + ":" + spenSettingUIPenInfo.getParticleSize());
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8316a(SpenSettingUIPenInfo spenSettingUIPenInfo) {
        Iterator it = this.f17692a.iterator();
        while (it.hasNext()) {
            if (SettingViewDefaultInfo.m8321a((SpenSettingUIPenInfo) it.next(), spenSettingUIPenInfo)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m8317b() {
        int size = this.f17692a.size();
        String str = size + ";";
        Log.m6501a("SettingFavoritePenData", "saveFavoritePenData() favoritePenCount = " + size);
        StringBuilder sb2 = new StringBuilder();
        for (SpenSettingUIPenInfo spenSettingUIPenInfo : this.f17692a) {
            sb2.append(spenSettingUIPenInfo.getColor());
            sb2.append(':');
            sb2.append(spenSettingUIPenInfo.isCurvable());
            sb2.append(':');
            sb2.append(spenSettingUIPenInfo.getName());
            sb2.append(':');
            sb2.append(spenSettingUIPenInfo.getSize());
            sb2.append(':');
            sb2.append(spenSettingUIPenInfo.getSizeLevel());
            sb2.append(':');
            sb2.append(spenSettingUIPenInfo.getHsv()[0]);
            sb2.append(':');
            sb2.append(spenSettingUIPenInfo.getHsv()[1]);
            sb2.append(':');
            sb2.append(spenSettingUIPenInfo.getHsv()[2]);
            sb2.append(':');
            sb2.append(spenSettingUIPenInfo.getColorUIInfo());
            sb2.append(':');
            sb2.append(spenSettingUIPenInfo.getParticleSize());
            sb2.append(':');
            sb2.append(spenSettingUIPenInfo.isFixedWidth());
            sb2.append(';');
        }
        StringBuilder sbM170v = AbstractC0073a.m170v(str);
        sbM170v.append(sb2.toString());
        String string = sbM170v.toString();
        AbstractC0073a.m148D("saveFavoritePenData : ", string, "SettingFavoritePenData");
        ArrayList arrayList = this.f17693b;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((FavoritePenInfoChangeListener) it.next()).mo7608a(this.f17692a);
            }
        }
        SharedPreferences.Editor editorEdit = this.f17694c.edit();
        editorEdit.putString("KEY_SETTING_FAVORITEPEN_INFO", string);
        editorEdit.apply();
    }
}
