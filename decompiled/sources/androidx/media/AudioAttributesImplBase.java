package androidx.media;

import java.util.Arrays;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a */
    public int f2237a = 0;

    /* JADX INFO: renamed from: b */
    public int f2238b = 0;

    /* JADX INFO: renamed from: c */
    public int f2239c = 0;

    /* JADX INFO: renamed from: d */
    public int f2240d = -1;

    public final boolean equals(Object obj) {
        int i11;
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f2238b == audioAttributesImplBase.f2238b) {
            int i12 = this.f2239c;
            int i13 = audioAttributesImplBase.f2239c;
            int i14 = audioAttributesImplBase.f2240d;
            if (i14 == -1) {
                int i15 = audioAttributesImplBase.f2237a;
                int i16 = AudioAttributesCompat.f2233b;
                if ((i13 & 1) != 1) {
                    i11 = 4;
                    if ((i13 & 4) != 4) {
                        switch (i15) {
                            case 2:
                                i11 = 0;
                                break;
                            case 3:
                                i11 = 8;
                                break;
                            case 4:
                                break;
                            case 5:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                i11 = 5;
                                break;
                            case 6:
                                i11 = 2;
                                break;
                            case 11:
                                i11 = 10;
                                break;
                            case 12:
                            default:
                                i11 = 3;
                                break;
                            case 13:
                                i11 = 1;
                                break;
                        }
                    } else {
                        i11 = 6;
                    }
                } else {
                    i11 = 7;
                }
            } else {
                i11 = i14;
            }
            if (i11 == 6) {
                i13 |= 4;
            } else if (i11 == 7) {
                i13 |= 1;
            }
            if (i12 == (i13 & 273) && this.f2237a == audioAttributesImplBase.f2237a && this.f2240d == i14) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2238b), Integer.valueOf(this.f2239c), Integer.valueOf(this.f2237a), Integer.valueOf(this.f2240d)});
    }

    public final String toString() {
        String strM17545f;
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f2240d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f2240d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        int i11 = this.f2237a;
        int i12 = AudioAttributesCompat.f2233b;
        switch (i11) {
            case 0:
                strM17545f = "USAGE_UNKNOWN";
                break;
            case 1:
                strM17545f = "USAGE_MEDIA";
                break;
            case 2:
                strM17545f = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                strM17545f = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                strM17545f = "USAGE_ALARM";
                break;
            case 5:
                strM17545f = "USAGE_NOTIFICATION";
                break;
            case 6:
                strM17545f = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                strM17545f = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                strM17545f = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                strM17545f = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                strM17545f = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                strM17545f = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                strM17545f = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                strM17545f = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                strM17545f = "USAGE_GAME";
                break;
            case 15:
            default:
                strM17545f = AbstractC8471a.m17545f(i11, "unknown usage ");
                break;
            case 16:
                strM17545f = "USAGE_ASSISTANT";
                break;
        }
        sb2.append(strM17545f);
        sb2.append(" content=");
        sb2.append(this.f2238b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f2239c).toUpperCase());
        return sb2.toString();
    }
}
