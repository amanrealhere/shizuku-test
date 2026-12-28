package com.samsung.android.app.sdk.deepsky.screenai.normalizer;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import lu.C6867p;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import p534wx.C11560h;
import p566xx.AbstractC12165o;
import p566xx.C12161k;
import p566xx.C12163m;
import p566xx.InterfaceC12160j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/DateTimeParser;", "", "<init>", "()V", "", "input", "findMonthString", "(Ljava/lang/String;)Ljava/lang/String;", "", "n1", "n2", "n3", "Llu/p;", "determineYearMonthDay", "(III)Llu/p;", "dateString", "Lxx/j;", "isMatch", "(Ljava/lang/String;)Lxx/j;", "", "groups", "Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;", "parse", "(Ljava/util/List;)Lcom/samsung/android/app/sdk/deepsky/screenai/normalizer/ParsedDate;", "Lxx/m;", "REGEX_MONTH_STRING", "Lxx/m;", "DATE_TIME_REGEX", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class DateTimeParser {
    private final C12163m REGEX_MONTH_STRING = new C12163m("(Jan(uary)?|Feb(ruary)?|Mar(ch)?|Apr(il)?|May|Jun(e)?|Jul(y)?|Aug(ust)?|Sep(tember)?|Oct(ober)?|Nov(ember)?|Dec(ember)?)[\\s.]");
    private final C12163m DATE_TIME_REGEX = new C12163m("(\\d{4}|\\d{1,2})[^\\d]*(\\d{1,2})(?:[^\\d]*(\\d{4}|\\d{1,2}))?(?:[^\\d]*(\\d{1,2})[^\\d]*(\\d{1,2})(?:[^\\d]*(\\d{1,2}))?)?(?:\\s*(AM|PM|am|pm))?");

    private final C6867p determineYearMonthDay(int n9, int n11, int n12) {
        if (n9 >= 1000) {
            return new C6867p(Integer.valueOf(n9), Integer.valueOf(n11), Integer.valueOf(n12));
        }
        if (n12 >= 1000) {
            if (n9 > 12 || n11 > 31) {
                return (n11 > 12 || n9 > 31) ? new C6867p(Integer.valueOf(n12), Integer.valueOf(n9), Integer.valueOf(n11)) : new C6867p(Integer.valueOf(n12), Integer.valueOf(n11), Integer.valueOf(n9));
            }
            return new C6867p(Integer.valueOf(n12), Integer.valueOf(n9), Integer.valueOf(n11));
        }
        int year = LocalDate.now().getYear();
        int i11 = (year / 100) * 100;
        int i12 = year % 100;
        boolean z9 = false;
        boolean z11 = 1 <= n11 && n11 < 13;
        boolean z12 = 1 <= n9 && n9 < 13;
        if (1 <= n12 && n12 < 13) {
            z9 = true;
        }
        if (n9 > 31) {
            if (n9 <= 99) {
                n9 += i11;
            }
            return new C6867p(Integer.valueOf(n9), Integer.valueOf(n11), Integer.valueOf(n12));
        }
        if (n12 > 31) {
            if (n12 > i12 + 20) {
                i11 -= 100;
            }
            return new C6867p(Integer.valueOf(i11 + n12), Integer.valueOf(n9), Integer.valueOf(n11));
        }
        if (!z11 && z12 && n12 <= 31) {
            if (n12 > i12 + 20) {
                i11 -= 100;
            }
            return new C6867p(Integer.valueOf(i11 + n12), Integer.valueOf(n9), Integer.valueOf(n11));
        }
        if (!z11 && z9 && n9 <= 31) {
            if (n9 > i12 + 20) {
                i11 -= 100;
            }
            return new C6867p(Integer.valueOf(i11 + n9), Integer.valueOf(n12), Integer.valueOf(n11));
        }
        if (!z12 || n11 > 31) {
            if (n9 > i12 + 20) {
                i11 -= 100;
            }
            return new C6867p(Integer.valueOf(i11 + n9), Integer.valueOf(n11), Integer.valueOf(n12));
        }
        if (n12 > i12 + 20) {
            i11 -= 100;
        }
        return new C6867p(Integer.valueOf(i11 + n12), Integer.valueOf(n9), Integer.valueOf(n11));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String findMonthString(String input) {
        Object next;
        C11560h c11560h = new C11560h(C12163m.m21639c(this.REGEX_MONTH_STRING, input));
        if (c11560h.hasNext()) {
            next = c11560h.next();
            if (c11560h.hasNext()) {
                int length = ((C12161k) ((InterfaceC12160j) next)).m21637c().length();
                do {
                    Object next2 = c11560h.next();
                    int length2 = ((C12161k) ((InterfaceC12160j) next2)).m21637c().length();
                    if (length < length2) {
                        next = next2;
                        length = length2;
                    }
                } while (c11560h.hasNext());
            }
        } else {
            next = null;
        }
        InterfaceC12160j interfaceC12160j = (InterfaceC12160j) next;
        String strM19443i = interfaceC12160j != null ? AbstractC10177l0.m19443i("[.\\s]", "compile(...)", ((C12161k) interfaceC12160j).m21637c(), "", "replaceAll(...)") : null;
        if (strM19443i != null) {
            String lowerCase = strM19443i.toLowerCase(Locale.ROOT);
            AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
            switch (lowerCase.hashCode()) {
                case -2029849391:
                    if (lowerCase.equals("september")) {
                        return "09";
                    }
                    break;
                case -1826660246:
                    if (lowerCase.equals("january")) {
                        return "01";
                    }
                    break;
                case -1621487904:
                    if (lowerCase.equals("october")) {
                        return "10";
                    }
                    break;
                case -1406703101:
                    if (lowerCase.equals("august")) {
                        return "08";
                    }
                    break;
                case -263893086:
                    if (lowerCase.equals("february")) {
                        return "02";
                    }
                    break;
                case 96803:
                    if (lowerCase.equals("apr")) {
                        return "04";
                    }
                    break;
                case 96947:
                    if (lowerCase.equals("aug")) {
                        return "08";
                    }
                    break;
                case 99330:
                    if (lowerCase.equals("dec")) {
                        return "12";
                    }
                    break;
                case 101251:
                    if (lowerCase.equals("feb")) {
                        return "02";
                    }
                    break;
                case 104983:
                    if (lowerCase.equals("jan")) {
                        return "01";
                    }
                    break;
                case 105601:
                    if (lowerCase.equals("jul")) {
                        return "07";
                    }
                    break;
                case 105603:
                    if (lowerCase.equals("jun")) {
                        return "06";
                    }
                    break;
                case 107870:
                    if (lowerCase.equals("mar")) {
                        return "03";
                    }
                    break;
                case 107877:
                    if (lowerCase.equals("may")) {
                        return "05";
                    }
                    break;
                case 109269:
                    if (lowerCase.equals("nov")) {
                        return "11";
                    }
                    break;
                case 109856:
                    if (lowerCase.equals("oct")) {
                        return "10";
                    }
                    break;
                case 113758:
                    if (lowerCase.equals("sep")) {
                        return "09";
                    }
                    break;
                case 3273752:
                    if (lowerCase.equals("july")) {
                        return "07";
                    }
                    break;
                case 3273794:
                    if (lowerCase.equals("june")) {
                        return "06";
                    }
                    break;
                case 93031046:
                    if (lowerCase.equals("april")) {
                        return "04";
                    }
                    break;
                case 103666243:
                    if (lowerCase.equals("march")) {
                        return "03";
                    }
                    break;
                case 561839141:
                    if (lowerCase.equals("december")) {
                        return "12";
                    }
                    break;
                case 1639129394:
                    if (lowerCase.equals("november")) {
                        return "11";
                    }
                    break;
            }
        }
        return null;
    }

    public final InterfaceC12160j isMatch(String dateString) {
        String string;
        AbstractC6405j.m14278f(dateString, "dateString");
        String strFindMonthString = findMonthString(dateString);
        if (strFindMonthString != null) {
            String strM19443i = AbstractC10177l0.m19443i("[,\\.]", "compile(...)", this.REGEX_MONTH_STRING.m21643e(dateString, " " + strFindMonthString + " "), " ", "replaceAll(...)");
            Pattern patternCompile = Pattern.compile("\\s+");
            AbstractC6405j.m14277e(patternCompile, "compile(...)");
            String strReplaceAll = patternCompile.matcher(strM19443i).replaceAll(" ");
            AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
            string = AbstractC12165o.m21669X(strReplaceAll).toString();
        } else {
            string = AbstractC12165o.m21669X(dateString).toString();
        }
        return this.DATE_TIME_REGEX.m21641b(string);
    }

    /* JADX WARN: Code duplicated, block: B:90:0x01fb  */
    public final ParsedDate parse(List<String> groups) {
        Object objM20541a;
        Object next;
        int i11;
        String input;
        Pattern patternCompile;
        AbstractC6405j.m14278f(groups, "groups");
        try {
            List listM15714C = AbstractC7332o.m15714C(groups, 1);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM15714C) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() >= 2) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    String input2 = (String) obj2;
                    Pattern patternCompile2 = Pattern.compile("\\d+");
                    AbstractC6405j.m14277e(patternCompile2, "compile(...)");
                    AbstractC6405j.m14278f(input2, "input");
                    if (patternCompile2.matcher(input2).matches()) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    input = (String) next;
                    patternCompile = Pattern.compile("(AM|PM|am|pm)");
                    AbstractC6405j.m14277e(patternCompile, "compile(...)");
                    AbstractC6405j.m14278f(input, "input");
                } while (!patternCompile.matcher(input).matches());
                String str = (String) next;
                if (arrayList2.size() != 2) {
                    if (arrayList2.size() >= 3) {
                        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
                        }
                        C6867p c6867pDetermineYearMonthDay = determineYearMonthDay(((Number) arrayList3.get(0)).intValue(), ((Number) arrayList3.get(1)).intValue(), ((Number) arrayList3.get(2)).intValue());
                        int iIntValue = ((Number) c6867pDetermineYearMonthDay.f29838a).intValue();
                        int iIntValue2 = ((Number) c6867pDetermineYearMonthDay.f29839b).intValue();
                        int iIntValue3 = ((Number) c6867pDetermineYearMonthDay.f29840c).intValue();
                        int iIntValue4 = arrayList3.size() > 3 ? ((Number) arrayList3.get(3)).intValue() : 0;
                        int iIntValue5 = arrayList3.size() > 4 ? ((Number) arrayList3.get(4)).intValue() : 0;
                        int iIntValue6 = arrayList3.size() > 5 ? ((Number) arrayList3.get(5)).intValue() : 0;
                        if (str != null) {
                            String upperCase = str.toUpperCase(Locale.ROOT);
                            AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
                            boolean zEquals = upperCase.equals("PM");
                            if (zEquals && iIntValue4 < 12) {
                                iIntValue4 += 12;
                            } else if (!zEquals && iIntValue4 == 12) {
                                i11 = 0;
                            }
                            i11 = iIntValue4;
                        } else {
                            i11 = iIntValue4;
                        }
                        if (iIntValue2 >= 1 && iIntValue2 <= 12 && iIntValue3 >= 1 && iIntValue3 <= 31 && i11 >= 0 && i11 <= 23 && iIntValue5 >= 0 && iIntValue5 <= 59 && iIntValue6 >= 0 && iIntValue6 <= 59) {
                            LocalDateTime localDateTimeOf = LocalDateTime.of(iIntValue, iIntValue2, iIntValue3, i11, iIntValue5, iIntValue6);
                            AbstractC6405j.m14277e(localDateTimeOf, "of(...)");
                            objM20541a = new ParsedDate(localDateTimeOf, true, true, true, arrayList3.size() > 3);
                        }
                    } else {
                        objM20541a = null;
                    }
                    return (ParsedDate) (objM20541a instanceof C6864m ? null : objM20541a);
                }
                Object obj3 = arrayList2.get(0);
                AbstractC6405j.m14277e(obj3, "get(...)");
                int i12 = Integer.parseInt((String) obj3);
                Object obj4 = arrayList2.get(1);
                AbstractC6405j.m14277e(obj4, "get(...)");
                int i13 = Integer.parseInt((String) obj4);
                if (i12 >= 1 && i12 <= 12 && i13 >= 1 && i13 <= 31) {
                    LocalDateTime localDateTimeOf2 = LocalDateTime.of(LocalDate.now().getYear(), i12, i13, 0, 0, 0);
                    AbstractC6405j.m14277e(localDateTimeOf2, "of(...)");
                    objM20541a = new ParsedDate(localDateTimeOf2, false, true, true, false);
                    return (ParsedDate) (objM20541a instanceof C6864m ? null : objM20541a);
                }
            }
            return null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
    }
}
