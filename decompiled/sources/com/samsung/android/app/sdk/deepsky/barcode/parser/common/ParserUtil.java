package com.samsung.android.app.sdk.deepsky.barcode.parser.common;

import android.net.Uri;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12172v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0010\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0005H\u0002¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/common/ParserUtil;", "", "<init>", "()V", "getTtsOneDigitNumber", "", TextConst.KEY_PARAM_NUMBER, "getUrlHostString", "urlString", "isHttpStartsWith", "", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ParserUtil {
    public static final ParserUtil INSTANCE = new ParserUtil();

    private ParserUtil() {
    }

    private final boolean isHttpStartsWith(String urlString) {
        Locale locale = Locale.getDefault();
        AbstractC6405j.m14277e(locale, "getDefault(...)");
        String lowerCase = urlString.toLowerCase(locale);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        return AbstractC12172v.m21694o(lowerCase, "http:", false) || AbstractC12172v.m21694o(lowerCase, "https:", false);
    }

    public final String getTtsOneDigitNumber(String number) {
        AbstractC6405j.m14278f(number, "number");
        StringBuilder sb2 = new StringBuilder();
        char[] charArray = number.toCharArray();
        AbstractC6405j.m14277e(charArray, "toCharArray(...)");
        int length = charArray.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            char c11 = charArray[i11];
            int i13 = i12 + 1;
            if ((AbstractC6405j.m14279g(c11, 48) >= 0 && AbstractC6405j.m14279g(c11, 57) <= 0) || c11 == '+' || c11 == '*' || c11 == '#') {
                sb2.append(c11);
                if (i12 < number.length() - 1) {
                    sb2.append(' ');
                }
            }
            i11++;
            i12 = i13;
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    public final String getUrlHostString(String urlString) {
        Uri uri;
        if (urlString == null || !isHttpStartsWith(urlString) || (uri = Uri.parse(urlString)) == null) {
            return urlString == null ? "" : urlString;
        }
        String host = uri.getHost();
        return host == null ? "" : host;
    }
}
