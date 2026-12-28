package p005a4;

import android.net.Uri;
import com.samsung.android.sesl.token.SeslTokenTypography;

/* JADX INFO: renamed from: a4.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0100l {

    /* JADX INFO: renamed from: a */
    public final Uri f269a;

    /* JADX INFO: renamed from: b */
    public final int f270b;

    /* JADX INFO: renamed from: c */
    public final int f271c;

    /* JADX INFO: renamed from: d */
    public final boolean f272d;

    /* JADX INFO: renamed from: e */
    public final String f273e;

    /* JADX INFO: renamed from: f */
    public final int f274f;

    public C0100l(Uri uri, int i11, int i12, boolean z9, int i13) {
        uri.getClass();
        this.f269a = uri;
        this.f270b = i11;
        this.f271c = i12;
        this.f272d = z9;
        this.f273e = null;
        this.f274f = i13;
    }

    public C0100l(String str, String str2) {
        this.f269a = new Uri.Builder().scheme("systemfont").authority(str).build();
        this.f270b = 0;
        this.f271c = SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular;
        this.f272d = false;
        this.f273e = str2;
        this.f274f = 0;
    }
}
