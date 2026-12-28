package p148fe;

import ee.AbstractC4251r;
import ee.AbstractC4254u;
import java.util.regex.Pattern;
import p004a3.C0080h;

/* JADX INFO: renamed from: fe.b */
/* JADX INFO: loaded from: classes.dex */
public final class C4735b extends AbstractC4254u {

    /* JADX INFO: renamed from: f */
    public static final Pattern f23080f = Pattern.compile("^(Z:)\\p{Alnum}+(\\$I:)\\p{Alnum}+(\\%SN:)\\p{Alnum}{5}(A)[1-5]{1}\\p{Alnum}{7}$");

    /* JADX INFO: renamed from: g */
    public static final Pattern f23081g = Pattern.compile("^(SN:)[0-9]{1}(0)[0-9]{1}(1)[0-9]{6}(\\%E:)\\p{Alnum}{12}");

    /* JADX INFO: renamed from: h */
    public static final Pattern f23082h = Pattern.compile(".*Z[:\\$]{1}.*(\\$I:)\\p{XDigit}{18}.*");

    /* JADX INFO: renamed from: i */
    public static final Pattern f23083i = Pattern.compile(".*Z(\\$I:)\\p{XDigit}{18}.*");

    /* JADX INFO: renamed from: j */
    public static final Pattern f23084j = Pattern.compile("^(zws2dsk:){1}(\\p{Digit}{5}-){7}\\p{Digit}{5}$");

    /* JADX INFO: renamed from: k */
    public static final Pattern f23085k = Pattern.compile("^(90)\\p{Digit}{88,}");

    /* JADX INFO: renamed from: l */
    public static final Pattern f23086l = Pattern.compile("[\r\n]");

    /* JADX INFO: renamed from: m */
    public static final String[] f23087m = {"https://qr.samsungiots", "https://qrd.samsungiots"};

    @Override // ee.AbstractC4254u
    /* JADX INFO: renamed from: e */
    public final AbstractC4251r mo11717e(C0080h c0080h) {
        String str = (String) c0080h.f202b;
        if (str == null || str.length() == 0) {
            return null;
        }
        String strReplaceAll = f23086l.matcher(str).replaceAll("");
        if (f23080f.matcher(strReplaceAll).matches()) {
            return new C4734a(strReplaceAll, EnumC4736c.SAMJIN_SENSOR);
        }
        if (f23081g.matcher(strReplaceAll).matches()) {
            return new C4734a(strReplaceAll, EnumC4736c.SAMJIN_HUB_V3);
        }
        if (f23084j.matcher(strReplaceAll).matches()) {
            return new C4734a(strReplaceAll, EnumC4736c.ZWAVE_V2_SPEC_OLD);
        }
        if (f23085k.matcher(strReplaceAll).matches()) {
            return new C4734a(strReplaceAll, EnumC4736c.ZWAVE_V2_SPEC_NEW);
        }
        if (f23082h.matcher(strReplaceAll).matches() || f23083i.matcher(strReplaceAll).matches()) {
            return new C4734a(strReplaceAll, EnumC4736c.ZIGBEE_V3);
        }
        if (!strReplaceAll.startsWith("(MN)") ? !(strReplaceAll.startsWith("(SN)") && strReplaceAll.contains("(MAC)") && strReplaceAll.contains("(PIN)")) : !strReplaceAll.contains("(SN)")) {
            return new C4734a(strReplaceAll, EnumC4736c.ST_Camera);
        }
        for (String str2 : f23087m) {
            if (!strReplaceAll.contains(str2 + ".cn")) {
                if (!strReplaceAll.contains(str2 + ".com")) {
                }
            }
            return new C4734a(strReplaceAll, EnumC4736c.ON_BOARDING_STANDARD_QR);
        }
        if (strReplaceAll.length() != 0 && strReplaceAll.contains("https://spotted.smartthings.com")) {
            return new C4734a(strReplaceAll, EnumC4736c.SMART_TAG_QR);
        }
        if (strReplaceAll.startsWith("https://www.smartthings.com/applink")) {
            return new C4734a(strReplaceAll, EnumC4736c.APP_LINK_QR);
        }
        if (strReplaceAll.startsWith("MT:")) {
            return new C4734a(strReplaceAll, EnumC4736c.MATTER_QR);
        }
        return null;
    }
}
