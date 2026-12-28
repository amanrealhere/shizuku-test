package androidx.core.graphics.drawable;

import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.text.TextUtils;
import androidx.versionedparcelable.CustomVersionedParcelable;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: f */
    public static final PorterDuff.Mode f1477f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a */
    public final int f1478a;

    /* JADX INFO: renamed from: b */
    public Object f1479b;

    /* JADX INFO: renamed from: c */
    public int f1480c;

    /* JADX INFO: renamed from: d */
    public final PorterDuff.Mode f1481d;

    /* JADX INFO: renamed from: e */
    public String f1482e;

    public IconCompat() {
        this.f1478a = -1;
        this.f1480c = 0;
        this.f1481d = f1477f;
    }

    /* JADX INFO: renamed from: a */
    public static IconCompat m817a(int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f1480c = i11;
        iconCompat.f1479b = "";
        iconCompat.f1482e = "";
        return iconCompat;
    }

    /* JADX INFO: renamed from: b */
    public final int m818b() {
        int i11 = this.f1478a;
        if (i11 == -1) {
            return ((Icon) this.f1479b).getResId();
        }
        if (i11 == 2) {
            return this.f1480c;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    /* JADX INFO: renamed from: c */
    public final Icon m819c() {
        Icon iconCreateWithBitmap;
        String resPackage;
        Uri uri;
        int i11 = this.f1478a;
        switch (i11) {
            case -1:
                return (Icon) this.f1479b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) this.f1479b);
                break;
            case 2:
                if (i11 == -1) {
                    resPackage = ((Icon) this.f1479b).getResPackage();
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("called getResPackage() on " + this);
                    }
                    String str = this.f1482e;
                    resPackage = (str == null || TextUtils.isEmpty(str)) ? ((String) this.f1479b).split(":", -1)[0] : this.f1482e;
                }
                iconCreateWithBitmap = Icon.createWithResource(resPackage, this.f1480c);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) this.f1479b, this.f1480c, 0);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) this.f1479b);
                break;
            case 5:
                iconCreateWithBitmap = Icon.createWithAdaptiveBitmap((Bitmap) this.f1479b);
                break;
            case 6:
                if (i11 == -1) {
                    uri = ((Icon) this.f1479b).getUri();
                } else {
                    if (i11 != 4 && i11 != 6) {
                        throw new IllegalStateException("called getUri() on " + this);
                    }
                    uri = Uri.parse((String) this.f1479b);
                }
                iconCreateWithBitmap = Icon.createWithAdaptiveBitmapContentUri(uri);
                break;
        }
        PorterDuff.Mode mode = f1477f;
        PorterDuff.Mode mode2 = this.f1481d;
        if (mode2 != mode) {
            iconCreateWithBitmap.setTintMode(mode2);
        }
        return iconCreateWithBitmap;
    }

    public final String toString() {
        String str;
        int i11 = this.f1478a;
        if (i11 == -1) {
            return String.valueOf(this.f1479b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        switch (i11) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb2.append(str);
        switch (i11) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f1479b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f1479b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f1482e);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(m818b())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f1480c);
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f1479b);
                break;
        }
        PorterDuff.Mode mode = f1477f;
        PorterDuff.Mode mode2 = this.f1481d;
        if (mode2 != mode) {
            sb2.append(" mode=");
            sb2.append(mode2);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public IconCompat(int i11) {
        this.f1480c = 0;
        this.f1481d = f1477f;
        this.f1478a = i11;
    }
}
