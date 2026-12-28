package p578y9;

import com.samsung.android.sdk.cover.ScoverState;

/* JADX INFO: renamed from: y9.m0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12511m0 {

    /* JADX INFO: renamed from: a */
    public static final int f46824a = 66305;

    /* JADX INFO: renamed from: a */
    public static String m22027a(int i11) {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("LineBreak(strategy=");
        int i12 = i11 & ScoverState.TYPE_NFC_SMART_COVER;
        String str3 = "Invalid";
        if (i12 == 1) {
            str = "Strategy.Simple";
        } else if (i12 == 2) {
            str = "Strategy.HighQuality";
        } else if (i12 == 3) {
            str = "Strategy.Balanced";
        } else {
            str = i12 == 0 ? "Strategy.Unspecified" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", strictness=");
        int i13 = (i11 >> 8) & ScoverState.TYPE_NFC_SMART_COVER;
        if (i13 == 1) {
            str2 = "Strictness.None";
        } else if (i13 == 2) {
            str2 = "Strictness.Loose";
        } else if (i13 == 3) {
            str2 = "Strictness.Normal";
        } else if (i13 == 4) {
            str2 = "Strictness.Strict";
        } else {
            str2 = i13 == 0 ? "Strictness.Unspecified" : "Invalid";
        }
        sb2.append((Object) str2);
        sb2.append(", wordBreak=");
        int i14 = (i11 >> 16) & ScoverState.TYPE_NFC_SMART_COVER;
        if (i14 == 1) {
            str3 = "WordBreak.None";
        } else if (i14 == 2) {
            str3 = "WordBreak.Phrase";
        } else if (i14 == 0) {
            str3 = "WordBreak.Unspecified";
        }
        sb2.append((Object) str3);
        sb2.append(')');
        return sb2.toString();
    }
}
