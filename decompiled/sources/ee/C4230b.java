package ee;

import com.arcsoft.libarccommon.parameters.ASVLOFFSCREEN;
import com.samsung.android.lvmmanager.utils.LvmCommonValues;
import de.EnumC3990a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p004a3.C0080h;

/* JADX INFO: renamed from: ee.b */
/* JADX INFO: loaded from: classes.dex */
public final class C4230b extends AbstractC4254u {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f21373f;

    public /* synthetic */ C4230b(int i11) {
        this.f21373f = i11;
    }

    /* JADX INFO: renamed from: h */
    public static void m11718h(ArrayList arrayList, ArrayList arrayList2, String str) {
        int iIndexOf = str.indexOf(59);
        if (iIndexOf < 0) {
            arrayList.add(str);
            arrayList2.add(null);
        } else {
            arrayList.add(str.substring(0, iIndexOf));
            String strSubstring = str.substring(iIndexOf + 1);
            arrayList2.add(strSubstring.startsWith("via=") ? strSubstring.substring(4) : null);
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m11719i(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        if (bArr != null && bArr.length > 0) {
            for (byte b9 : bArr) {
                String hexString = Integer.toHexString(b9 & 255);
                if (hexString.length() < 2) {
                    hexString = String.valueOf(0) + hexString;
                }
                stringBuffer.append(hexString.toUpperCase());
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: j */
    public static String m11720j(int i11, String str) {
        char cCharAt;
        if (str.charAt(i11) != '(') {
            return null;
        }
        String strSubstring = str.substring(i11 + 1);
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < strSubstring.length() && (cCharAt = strSubstring.charAt(i12)) != ')'; i12++) {
            if (cCharAt < '0' || cCharAt > '9') {
                return null;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: k */
    public static String[] m11721k(String str, String str2) {
        ArrayList arrayList = null;
        for (int i11 = 1; i11 <= 3; i11++) {
            String[] strArrM11729b = AbstractC4254u.m11729b(str + i11 + ":", str2, '\r', true);
            String str3 = strArrM11729b == null ? null : strArrM11729b[0];
            if (str3 == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList(3);
            }
            arrayList.add(str3);
        }
        if (arrayList == null) {
            return null;
        }
        return (String[]) arrayList.toArray(AbstractC4254u.f21485e);
    }

    /* JADX INFO: renamed from: l */
    public static String m11722l(String str, String str2) {
        List listM11709k = C4229a0.m11709k(str, str2, true, false);
        if (listM11709k == null || listM11709k.isEmpty()) {
            return null;
        }
        return (String) listM11709k.get(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:304:0x0595  */
    /* JADX WARN: Code duplicated, block: B:305:0x0598  */
    /* JADX WARN: Code duplicated, block: B:308:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:309:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:312:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:313:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:316:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:317:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:320:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:321:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:324:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:325:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:328:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:329:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:332:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:333:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:336:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:337:0x0600  */
    /* JADX WARN: Code duplicated, block: B:340:0x0609  */
    /* JADX WARN: Code duplicated, block: B:341:0x060d  */
    /* JADX WARN: Code duplicated, block: B:344:0x0617  */
    /* JADX WARN: Code duplicated, block: B:345:0x061b  */
    /* JADX WARN: Code duplicated, block: B:348:0x0625  */
    /* JADX WARN: Code duplicated, block: B:349:0x0629  */
    /* JADX WARN: Code duplicated, block: B:352:0x0633  */
    /* JADX WARN: Code duplicated, block: B:353:0x0637  */
    /* JADX WARN: Code duplicated, block: B:356:0x0641  */
    /* JADX WARN: Code duplicated, block: B:357:0x0645  */
    /* JADX WARN: Code duplicated, block: B:360:0x064f  */
    /* JADX WARN: Code duplicated, block: B:361:0x0653  */
    /* JADX WARN: Code duplicated, block: B:364:0x065d  */
    /* JADX WARN: Code duplicated, block: B:365:0x0661  */
    /* JADX WARN: Code duplicated, block: B:368:0x066b  */
    /* JADX WARN: Code duplicated, block: B:369:0x066f  */
    /* JADX WARN: Code duplicated, block: B:372:0x0679  */
    /* JADX WARN: Code duplicated, block: B:373:0x067d  */
    /* JADX WARN: Code duplicated, block: B:376:0x0687  */
    /* JADX WARN: Code duplicated, block: B:377:0x068b  */
    /* JADX WARN: Code duplicated, block: B:380:0x0695  */
    /* JADX WARN: Code duplicated, block: B:381:0x0699  */
    /* JADX WARN: Code duplicated, block: B:384:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:385:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:388:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:389:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:392:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:393:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:396:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:397:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:400:0x06db  */
    /* JADX WARN: Code duplicated, block: B:401:0x06df  */
    /* JADX WARN: Code duplicated, block: B:404:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:405:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:408:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:409:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:412:0x0705  */
    /* JADX WARN: Code duplicated, block: B:413:0x0709  */
    /* JADX WARN: Code duplicated, block: B:416:0x0713  */
    /* JADX WARN: Code duplicated, block: B:417:0x0715  */
    /* JADX WARN: Code duplicated, block: B:420:0x071f  */
    /* JADX WARN: Code duplicated, block: B:421:0x0721  */
    /* JADX WARN: Code duplicated, block: B:424:0x072b  */
    /* JADX WARN: Code duplicated, block: B:425:0x072d  */
    /* JADX WARN: Code duplicated, block: B:428:0x0737  */
    /* JADX WARN: Code duplicated, block: B:429:0x0739  */
    /* JADX WARN: Code duplicated, block: B:432:0x0743  */
    /* JADX WARN: Code duplicated, block: B:433:0x0745  */
    /* JADX WARN: Code duplicated, block: B:436:0x074f  */
    /* JADX WARN: Code duplicated, block: B:437:0x0751  */
    /* JADX WARN: Code duplicated, block: B:440:0x075b  */
    /* JADX WARN: Code duplicated, block: B:441:0x075d  */
    /* JADX WARN: Code duplicated, block: B:444:0x0767  */
    /* JADX WARN: Code duplicated, block: B:446:0x076b  */
    /* JADX WARN: Code duplicated, block: B:447:0x076f  */
    /* JADX WARN: Code duplicated, block: B:450:0x0776  */
    /* JADX WARN: Code duplicated, block: B:451:0x0783  */
    /* JADX WARN: Code duplicated, block: B:452:0x078a  */
    /* JADX WARN: Code duplicated, block: B:454:0x0793  */
    /* JADX WARN: Code duplicated, block: B:455:0x079a  */
    /* JADX WARN: Code duplicated, block: B:456:0x079d  */
    /* JADX WARN: Code duplicated, block: B:457:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:458:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:459:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:460:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:510:0x07be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:512:0x07ab A[SYNTHETIC] */
    @Override // ee.AbstractC4254u
    /* JADX INFO: renamed from: e */
    public final AbstractC4251r mo11717e(C0080h c0080h) {
        String string;
        String string2;
        String strM11728a;
        int length;
        String str;
        String str2;
        String strSubstring;
        String str3;
        String[] strArr;
        AbstractC4251r c4235d0;
        int i11 = -1;
        int i12 = 0;
        String strSubstring2 = null;
        switch (this.f21373f) {
            case 0:
                String strM11728a2 = AbstractC4254u.m11728a(c0080h);
                if (!strM11728a2.contains("MEMORY") || !strM11728a2.contains("\r\n")) {
                    return null;
                }
                String[] strArrM11729b = AbstractC4254u.m11729b("NAME1:", strM11728a2, '\r', true);
                String str4 = strArrM11729b == null ? null : strArrM11729b[0];
                String[] strArrM11729b2 = AbstractC4254u.m11729b("NAME2:", strM11728a2, '\r', true);
                String str5 = strArrM11729b2 == null ? null : strArrM11729b2[0];
                String[] strArrM11721k = m11721k("TEL", strM11728a2);
                String[] strArrM11721k2 = m11721k("MAIL", strM11728a2);
                String[] strArrM11729b3 = AbstractC4254u.m11729b("MEMORY:", strM11728a2, '\r', false);
                String str6 = strArrM11729b3 == null ? null : strArrM11729b3[0];
                String[] strArrM11729b4 = AbstractC4254u.m11729b("ADD:", strM11728a2, '\r', true);
                String str7 = strArrM11729b4 == null ? null : strArrM11729b4[0];
                return new C4234d(AbstractC4254u.m11731d(str4), null, null, null, str5, strArrM11721k, null, strArrM11721k2, null, null, str6, str7 == null ? null : new String[]{str7}, null, null, null, null, null, null, null, null, null);
            case 1:
                if (((EnumC3990a) c0080h.f203c) != EnumC3990a.RSS_EXPANDED) {
                    return null;
                }
                String strM11728a3 = AbstractC4254u.m11728a(c0080h);
                HashMap map = new HashMap();
                int length2 = 0;
                String str8 = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String strSubstring3 = null;
                String strSubstring4 = null;
                String strSubstring5 = null;
                String strSubstring6 = null;
                while (length2 < strM11728a3.length()) {
                    String strM11720j = m11720j(length2, strM11728a3);
                    if (strM11720j == null) {
                        return null;
                    }
                    int length3 = strM11720j.length() + 2 + length2;
                    StringBuilder sb2 = new StringBuilder();
                    String strSubstring7 = strM11728a3.substring(length3);
                    for (int i13 = 0; i13 < strSubstring7.length(); i13++) {
                        char cCharAt = strSubstring7.charAt(i13);
                        if (cCharAt != '(') {
                            sb2.append(cCharAt);
                        } else if (m11720j(i13, strSubstring7) != null) {
                            string = sb2.toString();
                            length2 = string.length() + length3;
                            switch (strM11720j) {
                                case "00":
                                    str9 = string;
                                    continue;
                                    continue;
                                    break;
                                case "01":
                                    str8 = string;
                                    continue;
                                    continue;
                                    break;
                                case "10":
                                    str10 = string;
                                    continue;
                                    continue;
                                    break;
                                case "11":
                                    str11 = string;
                                    continue;
                                    continue;
                                    break;
                                case "13":
                                    continue;
                                    continue;
                                    break;
                                case "15":
                                    str12 = string;
                                    continue;
                                    continue;
                                    break;
                                case "17":
                                    str13 = string;
                                    continue;
                                    continue;
                                    break;
                                case "3100":
                                case "3101":
                                case "3102":
                                case "3103":
                                case "3104":
                                case "3105":
                                case "3106":
                                case "3107":
                                case "3108":
                                case "3109":
                                    strSubstring3 = strM11720j.substring(3);
                                    str15 = "KG";
                                    break;
                                case "3200":
                                case "3201":
                                case "3202":
                                case "3203":
                                case "3204":
                                case "3205":
                                case "3206":
                                case "3207":
                                case "3208":
                                case "3209":
                                    strSubstring3 = strM11720j.substring(3);
                                    str15 = "LB";
                                    break;
                                case "3920":
                                case "3921":
                                case "3922":
                                case "3923":
                                    strSubstring5 = strM11720j.substring(3);
                                    strSubstring4 = string;
                                    continue;
                                    continue;
                                    break;
                                case "3930":
                                case "3931":
                                case "3932":
                                case "3933":
                                    if (string.length() < 4) {
                                        return null;
                                    }
                                    strSubstring4 = string.substring(3);
                                    strSubstring6 = string.substring(0, 3);
                                    strSubstring5 = strM11720j.substring(3);
                                    continue;
                                    continue;
                                    break;
                                    break;
                                default:
                                    map.put(strM11720j, string);
                                    continue;
                                    continue;
                                    break;
                            }
                            str14 = string;
                        } else {
                            sb2.append('(');
                        }
                    }
                    string = sb2.toString();
                    length2 = string.length() + length3;
                    switch (strM11720j) {
                        case LvmCommonValues.INPUT_MAJOR_LENGTH /* 1536 */:
                            if (!strM11720j.equals("00")) {
                            }
                            break;
                        case ASVLOFFSCREEN.ASVL_PAF_I420 /* 1537 */:
                            if (!strM11720j.equals("01")) {
                            }
                            break;
                        case 1567:
                            if (!strM11720j.equals("10")) {
                            }
                            break;
                        case 1568:
                            if (!strM11720j.equals("11")) {
                            }
                            break;
                        case 1570:
                            if (!strM11720j.equals("13")) {
                            }
                            break;
                        case 1572:
                            if (!strM11720j.equals("15")) {
                            }
                            break;
                        case 1574:
                            if (!strM11720j.equals("17")) {
                            }
                            break;
                        case 1567966:
                            if (!strM11720j.equals("3100")) {
                            }
                            break;
                        case 1567967:
                            if (!strM11720j.equals("3101")) {
                            }
                            break;
                        case 1567968:
                            if (!strM11720j.equals("3102")) {
                            }
                            break;
                        case 1567969:
                            if (!strM11720j.equals("3103")) {
                            }
                            break;
                        case 1567970:
                            if (!strM11720j.equals("3104")) {
                            }
                            break;
                        case 1567971:
                            if (!strM11720j.equals("3105")) {
                            }
                            break;
                        case 1567972:
                            if (!strM11720j.equals("3106")) {
                            }
                            break;
                        case 1567973:
                            if (!strM11720j.equals("3107")) {
                            }
                            break;
                        case 1567974:
                            if (!strM11720j.equals("3108")) {
                            }
                            break;
                        case 1567975:
                            if (!strM11720j.equals("3109")) {
                            }
                            break;
                        case 1568927:
                            if (!strM11720j.equals("3200")) {
                            }
                            break;
                        case 1568928:
                            if (!strM11720j.equals("3201")) {
                            }
                            break;
                        case 1568929:
                            if (!strM11720j.equals("3202")) {
                            }
                            break;
                        case 1568930:
                            if (!strM11720j.equals("3203")) {
                            }
                            break;
                        case 1568931:
                            if (!strM11720j.equals("3204")) {
                            }
                            break;
                        case 1568932:
                            if (!strM11720j.equals("3205")) {
                            }
                            break;
                        case 1568933:
                            if (!strM11720j.equals("3206")) {
                            }
                            break;
                        case 1568934:
                            if (!strM11720j.equals("3207")) {
                            }
                            break;
                        case 1568935:
                            if (!strM11720j.equals("3208")) {
                            }
                            break;
                        case 1568936:
                            if (!strM11720j.equals("3209")) {
                            }
                            break;
                        case 1575716:
                            if (!strM11720j.equals("3920")) {
                            }
                            break;
                        case 1575717:
                            if (!strM11720j.equals("3921")) {
                            }
                            break;
                        case 1575718:
                            if (!strM11720j.equals("3922")) {
                            }
                            break;
                        case 1575719:
                            if (!strM11720j.equals("3923")) {
                            }
                            break;
                        case 1575747:
                            if (!strM11720j.equals("3930")) {
                            }
                            break;
                        case 1575748:
                            if (!strM11720j.equals("3931")) {
                            }
                            break;
                        case 1575749:
                            if (!strM11720j.equals("3932")) {
                            }
                            break;
                        case 1575750:
                            if (!strM11720j.equals("3933")) {
                            }
                            break;
                        default:
                            break;
                    }
                    /*  JADX ERROR: Method code generation error
                        java.lang.NullPointerException: Switch insn not found in header
                        	at java.base/java.util.Objects.requireNonNull(Objects.java:235)
                        	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                        	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                        	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                        	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                        */
                    /*
                        Method dump skipped, instruction units count: 2382
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ee.C4230b.mo11717e(a3.h):ee.r");
                }
            }
