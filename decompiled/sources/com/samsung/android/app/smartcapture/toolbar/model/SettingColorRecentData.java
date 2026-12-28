package com.samsung.android.app.smartcapture.toolbar.model;

import android.content.SharedPreferences;
import com.samsung.android.spen.pen.setting.colorpalette.SpenHSVColor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SettingColorRecentData {

    /* JADX INFO: renamed from: a */
    public ArrayList f17690a;

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f17691b;

    public SettingColorRecentData(SharedPreferences sharedPreferences) {
        this.f17691b = sharedPreferences;
        String string = sharedPreferences.getString("KEY_SETTING_COLOR_RECENT", "");
        if (string.isEmpty()) {
            return;
        }
        if (this.f17690a == null) {
            this.f17690a = new ArrayList();
        }
        for (String str : string.split(";")) {
            this.f17690a.add(Float.valueOf(str));
        }
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m8314a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f17690a;
        if (arrayList2 != null) {
            float[] fArr = {0.0f, 0.0f, 0.0f};
            for (int i11 = 0; i11 < arrayList2.size(); i11 += 3) {
                fArr[0] = ((Float) arrayList2.get(i11)).floatValue();
                fArr[1] = ((Float) arrayList2.get(i11 + 1)).floatValue();
                fArr[2] = ((Float) arrayList2.get(i11 + 2)).floatValue();
                arrayList.add(new SpenHSVColor(fArr));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final void m8315b(List list) {
        if (list != null) {
            ArrayList<Float> arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                float[] fArr = {0.0f, 0.0f, 0.0f};
                ((SpenHSVColor) it.next()).getColor(fArr);
                for (int i11 = 0; i11 < 3; i11++) {
                    arrayList.add(Float.valueOf(fArr[i11]));
                }
            }
            ArrayList arrayList2 = this.f17690a;
            if (arrayList2 == null) {
                this.f17690a = new ArrayList();
            } else {
                arrayList2.clear();
            }
            StringBuilder sb2 = new StringBuilder();
            for (Float f11 : arrayList) {
                sb2.append(f11);
                sb2.append(";");
                this.f17690a.add(f11);
            }
            SharedPreferences.Editor editorEdit = this.f17691b.edit();
            editorEdit.putString("KEY_SETTING_COLOR_RECENT", sb2.toString());
            editorEdit.apply();
        }
    }
}
