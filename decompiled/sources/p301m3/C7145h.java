package p301m3;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import com.samsung.android.sesl.token.SeslTokenTypography;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import p005a4.C0100l;

/* JADX INFO: renamed from: m3.h */
/* JADX INFO: loaded from: classes.dex */
public final class C7145h {
    /* JADX INFO: renamed from: b */
    public static Font m15488b(FontFamily fontFamily, int i11) {
        FontStyle fontStyle = new FontStyle((i11 & 1) != 0 ? 700 : SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular, (i11 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iM15489d = m15489d(fontStyle, font.getStyle());
        for (int i12 = 1; i12 < fontFamily.getSize(); i12++) {
            Font font2 = fontFamily.getFont(i12);
            int iM15489d2 = m15489d(fontStyle, font2.getStyle());
            if (iM15489d2 < iM15489d) {
                font = font2;
                iM15489d = iM15489d2;
            }
        }
        return font;
    }

    /* JADX INFO: renamed from: d */
    public static int m15489d(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    /* JADX INFO: renamed from: a */
    public final Typeface m15490a(Context context, List list, int i11) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyM15491c = m15491c((C0100l[]) list.get(0), contentResolver);
            if (fontFamilyM15491c == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyM15491c);
            for (int i12 = 1; i12 < list.size(); i12++) {
                FontFamily fontFamilyM15491c2 = m15491c((C0100l[]) list.get(i12), contentResolver);
                if (fontFamilyM15491c2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyM15491c2);
                }
            }
            return customFallbackBuilder.setStyle(m15488b(fontFamilyM15491c, i11).getStyle()).build();
        } catch (Exception e2) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final FontFamily m15491c(C0100l[] c0100lArr, ContentResolver contentResolver) {
        Font fontBuild;
        Font fontM15487f;
        FontFamily.Builder builder = null;
        for (C0100l c0100l : c0100lArr) {
            if (Objects.equals(c0100l.f269a.getScheme(), "systemfont")) {
                Uri uri = c0100l.f269a;
                boolean zEquals = Objects.equals(uri.getScheme(), "systemfont");
                String str = c0100l.f273e;
                fontBuild = null;
                String authority = zEquals ? uri.getAuthority() : null;
                if (authority != null) {
                    Typeface typefaceCreate = Typeface.create(authority, 0);
                    Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                    if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                        typefaceCreate = null;
                    }
                    if (typefaceCreate != null && (fontM15487f = AbstractC7144g.m15487f(typefaceCreate)) != null) {
                        if (TextUtils.isEmpty(str)) {
                            fontBuild = fontM15487f;
                        } else {
                            try {
                                fontBuild = new Font.Builder(fontM15487f).setFontVariationSettings(str).build();
                            } catch (IOException unused) {
                                Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
                            }
                        }
                    }
                }
            } else {
                try {
                    Uri uri2 = c0100l.f269a;
                    String str2 = c0100l.f273e;
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri2, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        }
                        fontBuild = null;
                    } else {
                        try {
                            Font.Builder ttcIndex = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(c0100l.f271c).setSlant(c0100l.f272d ? 1 : 0).setTtcIndex(c0100l.f270b);
                            if (!TextUtils.isEmpty(str2)) {
                                ttcIndex.setFontVariationSettings(str2);
                            }
                            fontBuild = ttcIndex.build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th2) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                } catch (IOException e2) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e2);
                }
            }
            if (fontBuild != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(fontBuild);
                } else {
                    builder.addFont(fontBuild);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }
}
