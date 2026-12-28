package com.samsung.android.app.smartcapture.toolbar.model;

import android.content.SharedPreferences;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class SettingColorPaletteData {

    /* JADX INFO: renamed from: c */
    public static final int[] f17687c = {1, 2, 3, 4};

    /* JADX INFO: renamed from: a */
    public ArrayList f17688a;

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f17689b;

    public SettingColorPaletteData(SharedPreferences sharedPreferences) {
        this.f17689b = sharedPreferences;
        if (this.f17688a == null) {
            this.f17688a = new ArrayList();
        }
        String string = sharedPreferences.getString("KEY_SETTING_COLOR_PALETTE", "");
        int i11 = 0;
        if (string.isEmpty()) {
            while (i11 < 4) {
                this.f17688a.add(Integer.valueOf(f17687c[i11]));
                i11++;
            }
            return;
        }
        String[] strArrSplit = string.split(";");
        int length = strArrSplit.length;
        while (i11 < length) {
            this.f17688a.add(Integer.valueOf(strArrSplit[i11]));
            i11++;
        }
    }
}
