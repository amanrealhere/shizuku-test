package p403qr;

import a10.C0009b;
import a10.InterfaceC0008a;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import androidx.core.widget.NestedScrollView;
import androidx.picker.widget.SeslDatePickerSpinnerLayout;
import androidx.picker.widget.SeslNumberPicker;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import androidx.sqlite.p018db.SupportSQLiteOpenHelper;
import androidx.work.multiprocess.RemoteListenableDelegatingWorker;
import aw.EnumC0853u0;
import c10.AbstractC1333b;
import c10.C1357j;
import c10.C1363l;
import ca.C1610h;
import ca.InterfaceC1604b;
import ca.InterfaceC1606d;
import ca.InterfaceC1607e;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;
import com.sec.spac.core.data.local.C3300c;
import com.sec.spac.core.data.local.C3302d;
import com.sec.spac.core.data.local.C3366e;
import com.sec.spac.core.data.local.C3368f;
import com.sec.spac.core.data.local.C3370g;
import com.sec.spac.core.data.local.C3372h;
import com.sec.spac.core.data.local.C3374i;
import com.sec.spac.core.data.local.C3375i0;
import com.sec.spac.core.data.local.C3376j;
import com.sec.spac.core.data.local.C3377j0;
import com.sec.spac.core.data.local.C3378k;
import com.sec.spac.core.data.local.C3379k0;
import com.sec.spac.core.data.local.C3380l;
import com.sec.spac.core.data.local.C3381l0;
import com.sec.spac.core.data.local.C3382m;
import com.sec.spac.core.data.local.C3383m0;
import com.sec.spac.core.data.local.C3384n;
import com.sec.spac.core.data.local.C3385n0;
import com.sec.spac.core.data.local.C3387o0;
import com.sec.spac.core.data.local.p075db.dao.AttestationDao;
import com.sec.spac.core.data.local.p075db.dao.SpacTransparencyReportDao;
import com.sec.spac.core.data.local.p075db.model.SpacTransparencyReportLogModel;
import f30.AbstractC4560d;
import f30.C4561e;
import g30.AbstractC5047e;
import h00.InterfaceC5267z;
import io.grpc.okhttp.internal.C5699e;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.AbstractC6405j;
import l00.C6489h0;
import net.zetetic.database.sqlcipher.SQLiteDatabaseConfiguration;
import p004a3.C0076d;
import p008a7.AbstractC0124c0;
import p027b4.C0998f;
import p040c0.InterfaceC1268b0;
import p040c0.InterfaceC1303t;
import p044c4.InterfaceC1534e;
import p083d4.C3896m1;
import p083d4.InterfaceC3894m;
import p099dq.AbstractC4012c;
import p115e8.C4206c;
import p115e8.C4208e;
import p137f3.C4543i;
import p143f9.C4679l;
import p143f9.InterfaceC4677j;
import p186h6.C5325a;
import p202hx.C5495f;
import p202hx.InterfaceC5496g;
import p226ix.C5897c;
import p257k3.AbstractC6317a;
import p259k9.BinderC6335h;
import p259k9.C6328a;
import p259k9.C6334g;
import p259k9.C6337j;
import p259k9.C6338k;
import p278l5.C6605n0;
import p278l5.InterfaceC6610s;
import p278l5.InterfaceC6612u;
import p299m1.C7039b;
import p305m7.BinderC7227p;
import p305m7.InterfaceC7214c;
import p305m7.InterfaceC7225n;
import p316n5.InterfaceC7484e;
import p318n7.C7501g;
import p419r9.AbstractC8926c;
import p432rv.AbstractC9231w;
import p432rv.InterfaceC9197f0;
import p432rv.InterfaceC9204i0;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10256s6;
import p489uw.C10469b;
import p491v.InterfaceC10610w3;
import p522w9.AbstractC11061fg;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import q00.AbstractC8471a;
import r00.C8818a;
import r00.C8822e;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: qr.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C8642l implements InterfaceC0008a, InterfaceC1534e, InterfaceC1303t, InterfaceC1607e, InterfaceC1606d, InterfaceC1604b, InterfaceC5267z, InterfaceC3894m, SQLiteDriver, InterfaceC5496g, InterfaceC10610w3, InterfaceC4677j, InterfaceC6610s, InterfaceC6612u, InterfaceC7225n, InterfaceC7484e {

    /* JADX INFO: renamed from: c */
    public static C8642l f36394c;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36395a;

    /* JADX INFO: renamed from: b */
    public Object f36396b;

    public /* synthetic */ C8642l(char c11, int i11) {
        this.f36395a = i11;
    }

    /* JADX INFO: renamed from: P */
    public static synchronized C8642l m17780P() {
        try {
            if (f36394c == null) {
                C8642l c8642l = new C8642l((char) 0, 0);
                c8642l.f36396b = Collections.EMPTY_LIST;
                f36394c = c8642l;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36394c;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: A */
    public Object m17781A(String str, long j11, String str2, Integer num, String str3, AbstractC9529c abstractC9529c) {
        C3383m0 c3383m0;
        if (abstractC9529c instanceof C3383m0) {
            c3383m0 = (C3383m0) abstractC9529c;
            int i11 = c3383m0.f19010H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3383m0.f19010H = i11 - Integer.MIN_VALUE;
            } else {
                c3383m0 = new C3383m0(this, abstractC9529c);
            }
        } else {
            c3383m0 = new C3383m0(this, abstractC9529c);
        }
        C3383m0 c3383m1 = c3383m0;
        Object objMarkFailed = c3383m1.f19012f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3383m1.f19010H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objMarkFailed);
            SpacTransparencyReportDao spacTransparencyReportDao = (SpacTransparencyReportDao) this.f36396b;
            c3383m1.f19011e = str;
            c3383m1.f19010H = 1;
            objMarkFailed = spacTransparencyReportDao.markFailed(str, j11, str2, num, str3, c3383m1);
            if (objMarkFailed == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c3383m1.f19011e;
            AbstractC11267qe.m20542b(objMarkFailed);
        }
        AbstractC4012c.m11451c("SpacTransparencyReportLocalDataSource", "markFailed - requestId: " + str + ", count: " + ((Number) objMarkFailed).intValue());
        return objMarkFailed;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: B */
    public Object m17782B(String str, long j11, String str2, AbstractC9529c abstractC9529c) {
        C3385n0 c3385n0;
        if (abstractC9529c instanceof C3385n0) {
            c3385n0 = (C3385n0) abstractC9529c;
            int i11 = c3385n0.f19020H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3385n0.f19020H = i11 - Integer.MIN_VALUE;
            } else {
                c3385n0 = new C3385n0(this, abstractC9529c);
            }
        } else {
            c3385n0 = new C3385n0(this, abstractC9529c);
        }
        C3385n0 c3385n1 = c3385n0;
        Object objMarkSucceeded = c3385n1.f19022f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3385n1.f19020H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objMarkSucceeded);
            SpacTransparencyReportDao spacTransparencyReportDao = (SpacTransparencyReportDao) this.f36396b;
            c3385n1.f19021e = str;
            c3385n1.f19020H = 1;
            objMarkSucceeded = spacTransparencyReportDao.markSucceeded(str, j11, str2, c3385n1);
            if (objMarkSucceeded == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c3385n1.f19021e;
            AbstractC11267qe.m20542b(objMarkSucceeded);
        }
        AbstractC4012c.m11451c("SpacTransparencyReportLocalDataSource", "markSucceeded - requestId: " + str + ", count: " + ((Number) objMarkSucceeded).intValue());
        return objMarkSucceeded;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: C */
    public Object m17783C(String str, String str2, long j11, int i11, long j12, long j13, AbstractC9529c abstractC9529c) {
        C3378k c3378k;
        if (abstractC9529c instanceof C3378k) {
            c3378k = (C3378k) abstractC9529c;
            int i12 = c3378k.f18990L;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c3378k.f18990L = i12 - Integer.MIN_VALUE;
            } else {
                c3378k = new C3378k(this, abstractC9529c);
            }
        } else {
            c3378k = new C3378k(this, abstractC9529c);
        }
        C3378k c3378k2 = c3378k;
        Object objIncrementReuse = c3378k2.f18993s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c3378k2.f18990L;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(objIncrementReuse);
            AttestationDao attestationDao = (AttestationDao) this.f36396b;
            c3378k2.f18991e = str;
            c3378k2.f18992f = str2;
            c3378k2.f18990L = 1;
            objIncrementReuse = attestationDao.incrementReuse(str, str2, j11, i11, j12, j13, c3378k2);
            if (objIncrementReuse == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = c3378k2.f18992f;
            str = c3378k2.f18991e;
            AbstractC11267qe.m20542b(objIncrementReuse);
        }
        int iIntValue = ((Number) objIncrementReuse).intValue();
        StringBuilder sbM17555p = AbstractC8471a.m17555p("incrementReuse - model: ", str, ", keyId: ", str2, ", updated: ");
        sbM17555p.append(iIntValue);
        AbstractC4012c.m11451c("AttestationLocalDataSource", sbM17555p.toString());
        return objIncrementReuse;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: D */
    public Object m17784D(String str, String str2, long j11, AbstractC9529c abstractC9529c) {
        C3382m c3382m;
        if (abstractC9529c instanceof C3382m) {
            c3382m = (C3382m) abstractC9529c;
            int i11 = c3382m.f19006L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3382m.f19006L = i11 - Integer.MIN_VALUE;
            } else {
                c3382m = new C3382m(this, abstractC9529c);
            }
        } else {
            c3382m = new C3382m(this, abstractC9529c);
        }
        C3382m c3382m2 = c3382m;
        Object objMarkFirstUse = c3382m2.f19009s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3382m2.f19006L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objMarkFirstUse);
            AttestationDao attestationDao = (AttestationDao) this.f36396b;
            c3382m2.f19007e = str;
            c3382m2.f19008f = str2;
            c3382m2.f19006L = 1;
            objMarkFirstUse = attestationDao.markFirstUse(str, str2, j11, c3382m2);
            if (objMarkFirstUse == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = c3382m2.f19008f;
            str = c3382m2.f19007e;
            AbstractC11267qe.m20542b(objMarkFirstUse);
        }
        int iIntValue = ((Number) objMarkFirstUse).intValue();
        StringBuilder sbM17555p = AbstractC8471a.m17555p("markFirstUse - model: ", str, ", keyId: ", str2, ", count: ");
        sbM17555p.append(iIntValue);
        AbstractC4012c.m11451c("AttestationLocalDataSource", sbM17555p.toString());
        return objMarkFirstUse;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX INFO: renamed from: E */
    public Object m17785E(String str, String str2, AbstractC9529c abstractC9529c) {
        C3368f c3368f;
        C3387o0 c3387o0;
        switch (this.f36395a) {
            case 7:
                if (abstractC9529c instanceof C3368f) {
                    c3368f = (C3368f) abstractC9529c;
                    int i11 = c3368f.f18949L;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c3368f.f18949L = i11 - Integer.MIN_VALUE;
                    } else {
                        c3368f = new C3368f(this, abstractC9529c);
                    }
                } else {
                    c3368f = new C3368f(this, abstractC9529c);
                }
                Object objDeleteByModelAndKeyId = c3368f.f18952s;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = c3368f.f18949L;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(objDeleteByModelAndKeyId);
                    AttestationDao attestationDao = (AttestationDao) this.f36396b;
                    c3368f.f18950e = str;
                    c3368f.f18951f = str2;
                    c3368f.f18949L = 1;
                    objDeleteByModelAndKeyId = attestationDao.deleteByModelAndKeyId(str, str2, c3368f);
                    if (objDeleteByModelAndKeyId == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = c3368f.f18951f;
                    str = c3368f.f18950e;
                    AbstractC11267qe.m20542b(objDeleteByModelAndKeyId);
                }
                int iIntValue = ((Number) objDeleteByModelAndKeyId).intValue();
                StringBuilder sbM17555p = AbstractC8471a.m17555p("deleteByModelAndKeyId - model: ", str, ", keyId: ", str2, ", count: ");
                sbM17555p.append(iIntValue);
                AbstractC4012c.m11451c("AttestationLocalDataSource", sbM17555p.toString());
                return objDeleteByModelAndKeyId;
            default:
                if (abstractC9529c instanceof C3387o0) {
                    c3387o0 = (C3387o0) abstractC9529c;
                    int i13 = c3387o0.f19027H;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c3387o0.f19027H = i13 - Integer.MIN_VALUE;
                    } else {
                        c3387o0 = new C3387o0(this, abstractC9529c);
                    }
                } else {
                    c3387o0 = new C3387o0(this, abstractC9529c);
                }
                Object attestations = c3387o0.f19029f;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = c3387o0.f19027H;
                if (i14 == 0) {
                    AbstractC11267qe.m20542b(attestations);
                    SpacTransparencyReportDao spacTransparencyReportDao = (SpacTransparencyReportDao) this.f36396b;
                    c3387o0.f19028e = str;
                    c3387o0.f19027H = 1;
                    attestations = spacTransparencyReportDao.setAttestations(str, str2, c3387o0);
                    if (attestations == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c3387o0.f19028e;
                    AbstractC11267qe.m20542b(attestations);
                }
                AbstractC4012c.m11451c("SpacTransparencyReportLocalDataSource", "setAttestations - requestId: " + str + ", count: " + ((Number) attestations).intValue());
                return attestations;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: F */
    public Object m17786F(String str, AbstractC9529c abstractC9529c) {
        C3302d c3302d;
        if (abstractC9529c instanceof C3302d) {
            c3302d = (C3302d) abstractC9529c;
            int i11 = c3302d.f18830H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3302d.f18830H = i11 - Integer.MIN_VALUE;
            } else {
                c3302d = new C3302d(this, abstractC9529c);
            }
        } else {
            c3302d = new C3302d(this, abstractC9529c);
        }
        Object objDeleteByCheckpointDigest = c3302d.f18832f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3302d.f18830H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objDeleteByCheckpointDigest);
            AttestationDao attestationDao = (AttestationDao) this.f36396b;
            c3302d.f18831e = str;
            c3302d.f18830H = 1;
            objDeleteByCheckpointDigest = attestationDao.deleteByCheckpointDigest(str, c3302d);
            if (objDeleteByCheckpointDigest == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c3302d.f18831e;
            AbstractC11267qe.m20542b(objDeleteByCheckpointDigest);
        }
        AbstractC4012c.m11453e("AttestationLocalDataSource", "deleteByCheckpointDigest - digest: " + str + ", count: " + ((Number) objDeleteByCheckpointDigest).intValue());
        return objDeleteByCheckpointDigest;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: G */
    public Object m17787G(ArrayList arrayList, AbstractC9529c abstractC9529c) {
        C3380l c3380l;
        if (abstractC9529c instanceof C3380l) {
            c3380l = (C3380l) abstractC9529c;
            int i11 = c3380l.f19000s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3380l.f19000s = i11 - Integer.MIN_VALUE;
            } else {
                c3380l = new C3380l(this, abstractC9529c);
            }
        } else {
            c3380l = new C3380l(this, abstractC9529c);
        }
        Object objInsertAll = c3380l.f18998e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3380l.f19000s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objInsertAll);
            AttestationDao attestationDao = (AttestationDao) this.f36396b;
            c3380l.f19000s = 1;
            objInsertAll = attestationDao.insertAll(arrayList, c3380l);
            if (objInsertAll == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objInsertAll);
        }
        AbstractC4012c.m11451c("AttestationLocalDataSource", "insertAll - size: " + ((List) objInsertAll).size());
        return objInsertAll;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX INFO: renamed from: H */
    public Object m17788H(AbstractC9529c abstractC9529c) {
        C3300c c3300c;
        C3375i0 c3375i0;
        switch (this.f36395a) {
            case 7:
                if (abstractC9529c instanceof C3300c) {
                    c3300c = (C3300c) abstractC9529c;
                    int i11 = c3300c.f18825s;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c3300c.f18825s = i11 - Integer.MIN_VALUE;
                    } else {
                        c3300c = new C3300c(this, abstractC9529c);
                    }
                } else {
                    c3300c = new C3300c(this, abstractC9529c);
                }
                Object objDeleteAll = c3300c.f18823e;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = c3300c.f18825s;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(objDeleteAll);
                    AttestationDao attestationDao = (AttestationDao) this.f36396b;
                    c3300c.f18825s = 1;
                    objDeleteAll = attestationDao.deleteAll(c3300c);
                    if (objDeleteAll == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(objDeleteAll);
                }
                AbstractC4012c.m11451c("AttestationLocalDataSource", "deleteAll - count: " + ((Number) objDeleteAll).intValue());
                return objDeleteAll;
            default:
                if (abstractC9529c instanceof C3375i0) {
                    c3375i0 = (C3375i0) abstractC9529c;
                    int i13 = c3375i0.f18979s;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c3375i0.f18979s = i13 - Integer.MIN_VALUE;
                    } else {
                        c3375i0 = new C3375i0(this, abstractC9529c);
                    }
                } else {
                    c3375i0 = new C3375i0(this, abstractC9529c);
                }
                Object objClear = c3375i0.f18977e;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = c3375i0.f18979s;
                if (i14 == 0) {
                    AbstractC11267qe.m20542b(objClear);
                    SpacTransparencyReportDao spacTransparencyReportDao = (SpacTransparencyReportDao) this.f36396b;
                    c3375i0.f18979s = 1;
                    objClear = spacTransparencyReportDao.clear(c3375i0);
                    if (objClear == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(objClear);
                }
                AbstractC4012c.m11451c("SpacTransparencyReportLocalDataSource", "clear - count: " + ((Number) objClear).intValue());
                return objClear;
        }
    }

    /* JADX INFO: renamed from: I */
    public byte[] m17789I(byte[] bArr) {
        switch (this.f36395a) {
            case 15:
                C8822e c8822e = (C8822e) ((C4206c) this.f36396b).f21320b;
                Charset charset = StandardCharsets.UTF_8;
                return ((C8818a) c8822e.f3519b).m18064c(true, AbstractC8471a.m17564y(charset, "UTF_8", "", charset, "getBytes(...)"), bArr, bArr.length);
            default:
                C8822e c8822e2 = (C8822e) ((C4679l) this.f36396b).f22897b;
                Charset charset2 = StandardCharsets.UTF_8;
                return ((C8818a) c8822e2.f3519b).m18064c(true, AbstractC8471a.m17564y(charset2, "UTF_8", "", charset2, "getBytes(...)"), bArr, bArr.length);
        }
    }

    /* JADX INFO: renamed from: J */
    public void m17790J(int i11) {
        ((C0998f) this.f36396b).m2558m(i11);
    }

    /* JADX INFO: renamed from: K */
    public void m17791K(int... iArr) {
        C0998f c0998f = (C0998f) this.f36396b;
        c0998f.getClass();
        for (int i11 : iArr) {
            c0998f.m2558m(i11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: L */
    public Object m17792L(String str, String str2, long j11, int i11, long j12, long j13, AbstractC9529c abstractC9529c) {
        C3384n c3384n;
        if (abstractC9529c instanceof C3384n) {
            c3384n = (C3384n) abstractC9529c;
            int i12 = c3384n.f19016M;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c3384n.f19016M = i12 - Integer.MIN_VALUE;
            } else {
                c3384n = new C3384n(this, abstractC9529c);
            }
        } else {
            c3384n = new C3384n(this, abstractC9529c);
        }
        C3384n c3384n2 = c3384n;
        Object objReserveReuse = c3384n2.f19014H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c3384n2.f19016M;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(objReserveReuse);
            AttestationDao attestationDao = (AttestationDao) this.f36396b;
            c3384n2.f19017e = str;
            c3384n2.f19018f = str2;
            c3384n2.f19019s = i11;
            c3384n2.f19016M = 1;
            objReserveReuse = attestationDao.reserveReuse(str, str2, j11, i11, j12, j13, c3384n2);
            if (objReserveReuse == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = c3384n2.f19019s;
            str2 = c3384n2.f19018f;
            str = c3384n2.f19017e;
            AbstractC11267qe.m20542b(objReserveReuse);
        }
        int iIntValue = ((Number) objReserveReuse).intValue();
        StringBuilder sbM17555p = AbstractC8471a.m17555p("reserveReuse - model: ", str, ", keyId: ", str2, ", updatedRows=");
        sbM17555p.append(iIntValue);
        sbM17555p.append(", hardcap=");
        sbM17555p.append(i11);
        AbstractC4012c.m11451c("AttestationLocalDataSource", sbM17555p.toString());
        return objReserveReuse;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: M */
    public Object m17793M(String str, String str2, AbstractC9529c abstractC9529c) {
        C3370g c3370g;
        if (abstractC9529c instanceof C3370g) {
            c3370g = (C3370g) abstractC9529c;
            int i11 = c3370g.f18957L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3370g.f18957L = i11 - Integer.MIN_VALUE;
            } else {
                c3370g = new C3370g(this, abstractC9529c);
            }
        } else {
            c3370g = new C3370g(this, abstractC9529c);
        }
        Object objDeleteByModelAndNodeId = c3370g.f18960s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3370g.f18957L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objDeleteByModelAndNodeId);
            AttestationDao attestationDao = (AttestationDao) this.f36396b;
            c3370g.f18958e = str;
            c3370g.f18959f = str2;
            c3370g.f18957L = 1;
            objDeleteByModelAndNodeId = attestationDao.deleteByModelAndNodeId(str, str2, c3370g);
            if (objDeleteByModelAndNodeId == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = c3370g.f18959f;
            str = c3370g.f18958e;
            AbstractC11267qe.m20542b(objDeleteByModelAndNodeId);
        }
        int iIntValue = ((Number) objDeleteByModelAndNodeId).intValue();
        StringBuilder sbM17555p = AbstractC8471a.m17555p("deleteByModelAndNodeId - model: ", str, ", nodeId: ", str2, ", count: ");
        sbM17555p.append(iIntValue);
        AbstractC4012c.m11451c("AttestationLocalDataSource", sbM17555p.toString());
        return objDeleteByModelAndNodeId;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: N */
    public Object m17794N(String str, AbstractC9529c abstractC9529c) {
        C3366e c3366e;
        if (abstractC9529c instanceof C3366e) {
            c3366e = (C3366e) abstractC9529c;
            int i11 = c3366e.f18941H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3366e.f18941H = i11 - Integer.MIN_VALUE;
            } else {
                c3366e = new C3366e(this, abstractC9529c);
            }
        } else {
            c3366e = new C3366e(this, abstractC9529c);
        }
        Object objDeleteByModel = c3366e.f18943f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3366e.f18941H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objDeleteByModel);
            AttestationDao attestationDao = (AttestationDao) this.f36396b;
            c3366e.f18942e = str;
            c3366e.f18941H = 1;
            objDeleteByModel = attestationDao.deleteByModel(str, c3366e);
            if (objDeleteByModel == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c3366e.f18942e;
            AbstractC11267qe.m20542b(objDeleteByModel);
        }
        AbstractC4012c.m11451c("AttestationLocalDataSource", "deleteByModel - model: " + str + ", count: " + ((Number) objDeleteByModel).intValue());
        return objDeleteByModel;
    }

    /* JADX INFO: renamed from: O */
    public void m17795O(byte[] bArr) {
        int i11 = 0;
        while (true) {
            C0009b[] c0009bArr = (C0009b[]) this.f36396b;
            if (i11 >= c0009bArr.length) {
                return;
            }
            C0009b c0009b = c0009bArr[i11];
            int i12 = i11 << 8;
            int i13 = 0;
            while (true) {
                C0076d[] c0076dArr = (C0076d[]) c0009b.f33b;
                if (i13 < c0076dArr.length) {
                    C0076d c0076d = c0076dArr[i13];
                    short s5 = (short) (i12 + i13);
                    C4561e c4561e = (C4561e) c0076d.f180d;
                    c4561e.getClass();
                    C6489h0 c6489h0 = c4561e.f22455a;
                    byte[] bArr2 = new byte[842];
                    c6489h0.reset();
                    c6489h0.m14448k(0, bArr.length, bArr);
                    c6489h0.m14448k(0, 2, new byte[]{(byte) s5, (byte) (s5 >> 8)});
                    int i14 = 840;
                    c6489h0.mo14405r(0, 840, bArr2);
                    int iM194E = C0076d.m194E(c0076d, 0, 256, bArr2, 840);
                    while (iM194E < 256) {
                        int i15 = i14 % 3;
                        for (int i16 = 0; i16 < i15; i16++) {
                            bArr2[i16] = bArr2[(i14 - i15) + i16];
                        }
                        c6489h0.mo14405r(i15, 168, bArr2);
                        i14 = 168 + i15;
                        iM194E += C0076d.m194E(c0076d, iM194E, 256 - iM194E, bArr2, i14);
                    }
                    i13++;
                }
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m17796Q(C4208e c4208e, C0009b c0009b) {
        C0076d[] c0076dArr = (C0076d[]) c0009b.f33b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            C0009b[] c0009bArr = (C0009b[]) this.f36396b;
            if (i12 >= c0009bArr.length) {
                return;
            }
            C0076d c0076d = ((C0076d[]) c4208e.f21324b)[i12];
            C0009b c0009b2 = c0009bArr[i12];
            C4543i c4543i = (C4543i) c0076d.f179c;
            int[] iArr = new int[256];
            ((C4561e) c4543i.f22296h).getClass();
            C0076d c0076d2 = ((C0076d[]) c0009b2.f33b)[i11];
            C0076d c0076d3 = c0076dArr[i11];
            for (int i13 = i11; i13 < 256; i13++) {
                ((int[]) c0076d.f178b)[i13] = AbstractC4560d.m11995a(((long) ((int[]) c0076d2.f178b)[i13]) * ((long) ((int[]) c0076d3.f178b)[i13]));
            }
            for (int i14 = 1; i14 < c4543i.f22291c; i14++) {
                C0076d c0076d4 = ((C0076d[]) c0009b2.f33b)[i14];
                C0076d c0076d5 = c0076dArr[i14];
                for (int i15 = 0; i15 < 256; i15++) {
                    iArr[i15] = AbstractC4560d.m11995a(((long) ((int[]) c0076d4.f178b)[i15]) * ((long) ((int[]) c0076d5.f178b)[i15]));
                }
                for (int i16 = 0; i16 < 256; i16++) {
                    int[] iArr2 = (int[]) c0076d.f178b;
                    iArr2[i16] = iArr2[i16] + iArr[i16];
                }
            }
            i12++;
            i11 = 0;
        }
    }

    /* JADX INFO: renamed from: R */
    public void m17797R() {
        int i11 = 0;
        while (true) {
            C0009b[] c0009bArr = (C0009b[]) this.f36396b;
            if (i11 >= c0009bArr.length) {
                return;
            }
            C0009b c0009b = c0009bArr[i11];
            short[] sArr = (short[]) c0009b.f33b;
            int i12 = 1;
            for (int i13 = 128; i13 >= 2; i13 >>= 1) {
                int i14 = 0;
                while (i14 < 256) {
                    int i15 = i12 + 1;
                    short s5 = AbstractC5047e.f23775a[i12];
                    int i16 = i14;
                    while (i16 < i14 + i13) {
                        short s6 = sArr[i16];
                        int i17 = i16 + i13;
                        short sM12520b = AbstractC5047e.m12520b(sArr[i17] * s5);
                        sArr[i17] = (short) (s6 - sM12520b);
                        sArr[i16] = (short) (s6 + sM12520b);
                        i16++;
                    }
                    i14 = i16 + i13;
                    i12 = i15;
                }
            }
            c0009b.m27L();
            i11++;
        }
    }

    /* JADX INFO: renamed from: S */
    public void m17798S(byte[] bArr) {
        int i11 = 0;
        while (true) {
            C0009b[] c0009bArr = (C0009b[]) this.f36396b;
            if (i11 >= c0009bArr.length) {
                return;
            }
            int i12 = i11 * 384;
            short[] sArr = (short[]) c0009bArr[i11].f33b;
            for (int i13 = 0; i13 < 256; i13++) {
                short s5 = (short) (sArr[i13] - 3329);
                sArr[i13] = (short) (s5 + ((s5 >> 15) & 3329));
            }
            for (int i14 = 0; i14 < 128; i14++) {
                int i15 = i14 * 2;
                short s6 = sArr[i15];
                short s11 = sArr[i15 + 1];
                int i16 = (i14 * 3) + i12;
                bArr[i16] = (byte) s6;
                bArr[i16 + 1] = (byte) ((s6 >> 8) | (s11 << 4));
                bArr[i16 + 2] = (byte) (s11 >> 4);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: T */
    public void m17799T(int i11) {
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.f36396b;
        byteArrayOutputStream.write((i11 >>> 24) & ScoverState.TYPE_NFC_SMART_COVER);
        byteArrayOutputStream.write((i11 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER);
        byteArrayOutputStream.write((i11 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER);
        byteArrayOutputStream.write(i11 & ScoverState.TYPE_NFC_SMART_COVER);
    }

    /* JADX INFO: renamed from: U */
    public void m17800U(BigInteger bigInteger) {
        m17801V(bigInteger.toByteArray());
    }

    /* JADX INFO: renamed from: V */
    public void m17801V(byte[] bArr) {
        m17799T(bArr.length);
        try {
            ((ByteArrayOutputStream) this.f36396b).write(bArr);
        } catch (IOException e2) {
            throw new IllegalStateException(e2.getMessage(), e2);
        }
    }

    @Override // p044c4.InterfaceC1534e
    /* JADX INFO: renamed from: a */
    public boolean mo2039a() {
        return false;
    }

    @Override // p143f9.InterfaceC4677j
    public void accept(Object obj, Object obj2) {
        BinderC6335h binderC6335h = new BinderC6335h(0, (C1610h) obj2);
        C6334g c6334g = (C6334g) ((C6338k) obj).m3606q();
        C6328a c6328a = (C6328a) this.f36396b;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(c6334g.f37126i);
        AbstractC8926c.m18196d(parcelObtain, binderC6335h);
        AbstractC8926c.m18195c(parcelObtain, c6328a);
        c6334g.m18190m(parcelObtain, 1);
    }

    @Override // p044c4.InterfaceC1534e
    /* JADX INFO: renamed from: b */
    public int mo2040b() {
        return ((NestedScrollView) this.f36396b).computeVerticalScrollRange();
    }

    @Override // p202hx.InterfaceC5496g
    /* JADX INFO: renamed from: c */
    public C5495f mo2245c(C10469b classId) {
        C5495f c5495fMo2245c;
        AbstractC6405j.m14278f(classId, "classId");
        for (InterfaceC9197f0 interfaceC9197f0 : AbstractC9231w.m18482i((InterfaceC9204i0) this.f36396b, classId.f41880a)) {
            if ((interfaceC9197f0 instanceof C5897c) && (c5495fMo2245c = ((C5897c) interfaceC9197f0).f26487M.mo2245c(classId)) != null) {
                return c5495fMo2245c;
            }
        }
        return null;
    }

    @Override // p278l5.InterfaceC6610s
    /* JADX INFO: renamed from: d */
    public void mo14681d(boolean z9) {
        SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = (SeslDatePickerSpinnerLayout) this.f36396b;
        seslDatePickerSpinnerLayout.m1576d(z9);
        SeslNumberPicker seslNumberPicker = seslDatePickerSpinnerLayout.f2384V1;
        SeslNumberPicker seslNumberPicker2 = seslDatePickerSpinnerLayout.f2383Q;
        SeslNumberPicker seslNumberPicker3 = seslDatePickerSpinnerLayout.f2382M;
        if (seslDatePickerSpinnerLayout.f2385a == z9 || z9) {
            return;
        }
        if (seslNumberPicker3.f2405a.f2491k0) {
            seslNumberPicker3.setEditTextMode(false);
        }
        if (seslNumberPicker2.f2405a.f2491k0) {
            seslNumberPicker2.setEditTextMode(false);
        }
        if (seslNumberPicker.f2405a.f2491k0) {
            seslNumberPicker.setEditTextMode(false);
        }
    }

    @Override // p044c4.InterfaceC1534e
    /* JADX INFO: renamed from: f */
    public int mo2042f() {
        return ((NestedScrollView) this.f36396b).computeVerticalScrollExtent();
    }

    @Override // a10.InterfaceC0008a
    /* JADX INFO: renamed from: g */
    public void mo14g(long[] jArr) {
        long[] jArr2 = new long[4];
        AbstractC0124c0.m350b(((long[][]) this.f36396b)[((int) (jArr[3] >>> 56)) & ScoverState.TYPE_NFC_SMART_COVER], jArr2);
        for (int i11 = 30; i11 >= 0; i11--) {
            long j11 = jArr2[0];
            long j12 = jArr2[1];
            long j13 = jArr2[2];
            long j14 = jArr2[3];
            long j15 = j14 >>> 56;
            jArr2[0] = ((((j11 << 8) ^ j15) ^ (j15 << 2)) ^ (j15 << 5)) ^ (j15 << 10);
            jArr2[1] = (j12 << 8) | (j11 >>> 56);
            jArr2[2] = (j13 << 8) | (j12 >>> 56);
            jArr2[3] = (j14 << 8) | (j13 >>> 56);
            AbstractC0124c0.m349a(((long[][]) this.f36396b)[((int) (jArr[i11 >>> 3] >>> ((i11 & 7) << 3))) & ScoverState.TYPE_NFC_SMART_COVER], jArr2, jArr2);
        }
        AbstractC0124c0.m350b(jArr2, jArr);
    }

    @Override // p040c0.InterfaceC1303t
    public InterfaceC1268b0 get(int i11) {
        return (InterfaceC1268b0) this.f36396b;
    }

    @Override // p316n5.InterfaceC7484e
    /* JADX INFO: renamed from: h */
    public void mo14225h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // h00.InterfaceC5267z
    /* JADX INFO: renamed from: i */
    public AbstractC1333b mo11006i(ByteArrayInputStream byteArrayInputStream) throws IOException {
        C1357j c1357j = (C1357j) this.f36396b;
        int iBitLength = (c1357j.f5535b.bitLength() + 7) / 8;
        byte[] bArr = new byte[iBitLength];
        AbstractC10256s6.m19526c(byteArrayInputStream, bArr, 0, iBitLength);
        return new C1363l(new BigInteger(1, bArr), c1357j);
    }

    @Override // androidx.sqlite.SQLiteDriver
    /* JADX INFO: renamed from: j */
    public SQLiteConnection mo276j(String fileName) {
        AbstractC6405j.m14278f(fileName, "fileName");
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = (SupportSQLiteOpenHelper) this.f36396b;
        String databaseName = supportSQLiteOpenHelper.getDatabaseName();
        if (databaseName == null) {
            if (!fileName.equals(SQLiteDatabaseConfiguration.MEMORY_DB_PATH)) {
                throw new IllegalArgumentException(AbstractC2834b.m8493j("This driver is configured to open an in-memory database but a file-based named '", fileName, "' was requested.").toString());
            }
        } else if (!databaseName.equals(fileName) && !AbstractC12165o.m21665T('/', databaseName, databaseName).equals(AbstractC12165o.m21665T('/', fileName, fileName))) {
            throw new IllegalArgumentException(AbstractC2834b.m8494k("This driver is configured to open a database named '", supportSQLiteOpenHelper.getDatabaseName(), "' but '", fileName, "' was requested.").toString());
        }
        return new C5325a(supportSQLiteOpenHelper.getWritableDatabase());
    }

    @Override // p316n5.InterfaceC7484e
    /* JADX INFO: renamed from: k */
    public void mo14227k(int i11, Object obj) {
        String str;
        switch (i11) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i11 == 6 || i11 == 7 || i11 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f36396b).setResultCode(i11);
    }

    @Override // p044c4.InterfaceC1534e
    /* JADX INFO: renamed from: l */
    public boolean mo3411l() {
        return true;
    }

    @Override // p305m7.InterfaceC7225n
    /* JADX INFO: renamed from: m */
    public void mo43m(IInterface iInterface, BinderC7227p binderC7227p) {
        InterfaceC7214c iListenableWorkerImpl = (InterfaceC7214c) iInterface;
        AbstractC6405j.m14278f(iListenableWorkerImpl, "iListenableWorkerImpl");
        RemoteListenableDelegatingWorker remoteListenableDelegatingWorker = (RemoteListenableDelegatingWorker) this.f36396b;
        String strM22535a = remoteListenableDelegatingWorker.f48227b.f3444b.m22535a("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
        if (strM22535a == null) {
            throw new IllegalArgumentException("Need to specify a class name for the RemoteListenableWorker to delegate to.");
        }
        byte[] bArrM20385a = AbstractC11061fg.m20385a(new C7501g(strM22535a, remoteListenableDelegatingWorker.f3473f));
        AbstractC6405j.m14277e(bArrM20385a, "marshall(...)");
        iListenableWorkerImpl.mo15524h(binderC7227p, bArrM20385a);
    }

    @Override // ca.InterfaceC1604b
    /* JADX INFO: renamed from: n */
    public void mo3453n() {
        ((CountDownLatch) this.f36396b).countDown();
    }

    @Override // androidx.sqlite.SQLiteDriver
    /* JADX INFO: renamed from: o */
    public boolean mo280o() {
        return true;
    }

    @Override // ca.InterfaceC1607e
    public void onSuccess(Object obj) {
        ((CountDownLatch) this.f36396b).countDown();
    }

    @Override // ca.InterfaceC1606d
    /* JADX INFO: renamed from: p */
    public void mo2961p(Exception exc) {
        ((CountDownLatch) this.f36396b).countDown();
    }

    @Override // p044c4.InterfaceC1534e
    /* JADX INFO: renamed from: q */
    public int mo2043q() {
        return ((NestedScrollView) this.f36396b).computeVerticalScrollOffset();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: r */
    public Object m17802r(int i11, AbstractC9529c abstractC9529c) {
        C3377j0 c3377j0;
        if (abstractC9529c instanceof C3377j0) {
            c3377j0 = (C3377j0) abstractC9529c;
            int i12 = c3377j0.f18985H;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c3377j0.f18985H = i12 - Integer.MIN_VALUE;
            } else {
                c3377j0 = new C3377j0(this, abstractC9529c);
            }
        } else {
            c3377j0 = new C3377j0(this, abstractC9529c);
        }
        Object objDeleteExcessRecords = c3377j0.f18987f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c3377j0.f18985H;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(objDeleteExcessRecords);
            if (i11 <= 0) {
                return new Integer(0);
            }
            SpacTransparencyReportDao spacTransparencyReportDao = (SpacTransparencyReportDao) this.f36396b;
            c3377j0.f18986e = i11;
            c3377j0.f18985H = 1;
            objDeleteExcessRecords = spacTransparencyReportDao.deleteExcessRecords(i11, c3377j0);
            if (objDeleteExcessRecords == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = c3377j0.f18986e;
            AbstractC11267qe.m20542b(objDeleteExcessRecords);
        }
        int iIntValue = ((Number) objDeleteExcessRecords).intValue();
        if (iIntValue > 0) {
            AbstractC4012c.m11453e("SpacTransparencyReportLocalDataSource", AbstractC6317a.m14167k("Deleted ", " excess transparency report records (maxCount: ", ")", iIntValue, i11));
        }
        return objDeleteExcessRecords;
    }

    @Override // p083d4.InterfaceC3894m
    /* JADX INFO: renamed from: s */
    public C3896m1 mo49s(View view, C3896m1 c3896m1) {
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) this.f36396b;
        C3896m1 c3896m2 = collapsingToolbarLayout.getFitsSystemWindows() ? c3896m1 : null;
        if (!Objects.equals(collapsingToolbarLayout.f6973z2, c3896m2)) {
            collapsingToolbarLayout.f6973z2 = c3896m2;
            collapsingToolbarLayout.requestLayout();
        }
        return c3896m1.f20458a.mo11263c();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    @Override // p278l5.InterfaceC6612u
    /* JADX INFO: renamed from: t */
    public void mo50t(SeslNumberPicker seslNumberPicker, int i11, int i12) {
        C6605n0 c6605n0 = (C6605n0) this.f36396b;
        SeslNumberPicker seslNumberPicker2 = c6605n0.f28886k;
        if (!seslNumberPicker2.isEnabled()) {
            seslNumberPicker2.setEnabled(true);
        }
        int i13 = 0;
        if (c6605n0.f28901z) {
            c6605n0.f28901z = false;
            return;
        }
        boolean z9 = c6605n0.f28881f;
        if (z9 && i12 == 0) {
            return;
        }
        if (z9 || i12 != 1) {
            c6605n0.f28881f = i12 == 0;
            c6605n0.m14677j();
            c6605n0.m14672e();
            EditText editText = c6605n0.f28888m;
            EditText editText2 = c6605n0.f28887l;
            if (c6605n0.f28900y) {
                if (editText2 != null && editText2.hasFocus()) {
                    if (TextUtils.isEmpty(editText2.getText())) {
                        return;
                    }
                    int i14 = Integer.parseInt(String.valueOf(editText2.getText()));
                    if (c6605n0.f28880e) {
                        i13 = i14;
                    } else {
                        boolean z11 = c6605n0.f28881f;
                        if (!z11 && i14 != 12) {
                            i13 = i14 + 12;
                        } else if (!z11 || i14 != 12) {
                            i13 = i14;
                        }
                    }
                    c6605n0.m14673f(i13, true);
                    editText2.selectAll();
                }
                if (editText == null || !editText.hasFocus() || TextUtils.isEmpty(editText.getText())) {
                    return;
                }
                c6605n0.m14675h(Integer.parseInt(String.valueOf(editText.getText())));
                editText.selectAll();
            }
        }
    }

    public String toString() {
        switch (this.f36395a) {
            case 19:
                StringBuilder sb2 = new StringBuilder();
                String[] strArr = (String[]) this.f36396b;
                int length = strArr.length / 2;
                for (int i11 = 0; i11 < length; i11++) {
                    int i12 = i11 * 2;
                    String str = null;
                    sb2.append((i12 < 0 || i12 >= strArr.length) ? null : strArr[i12]);
                    sb2.append(": ");
                    int i13 = i12 + 1;
                    if (i13 >= 0 && i13 < strArr.length) {
                        str = strArr[i13];
                    }
                    sb2.append(str);
                    sb2.append("\n");
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    @Override // a10.InterfaceC0008a
    /* JADX INFO: renamed from: u */
    public void mo15u(long[] jArr) {
        long[][] jArr2 = (long[][]) this.f36396b;
        if (jArr2 == null) {
            this.f36396b = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 256, 4);
        } else {
            long[] jArr3 = jArr2[1];
            if (((jArr[0] ^ jArr3[0]) | (jArr[1] ^ jArr3[1]) | (jArr[2] ^ jArr3[2]) | (jArr[3] ^ jArr3[3])) == 0) {
                return;
            }
        }
        AbstractC0124c0.m350b(jArr, ((long[][]) this.f36396b)[1]);
        for (int i11 = 2; i11 < 256; i11 += 2) {
            long[][] jArr4 = (long[][]) this.f36396b;
            long[] jArr5 = jArr4[i11 >> 1];
            long[] jArr6 = jArr4[i11];
            long j11 = jArr5[0];
            long j12 = jArr5[1];
            long j13 = jArr5[2];
            long j14 = jArr5[3];
            jArr6[0] = (j11 << 1) ^ ((j14 >> 63) & 1061);
            jArr6[1] = (j12 << 1) | (j11 >>> 63);
            jArr6[2] = (j13 << 1) | (j12 >>> 63);
            jArr6[3] = (j14 << 1) | (j13 >>> 63);
            AbstractC0124c0.m349a(jArr6, jArr4[1], jArr4[i11 + 1]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: v */
    public Object m17803v(long j11, int i11, long j12, long j13, AbstractC9529c abstractC9529c) {
        C3372h c3372h;
        if (abstractC9529c instanceof C3372h) {
            c3372h = (C3372h) abstractC9529c;
            int i12 = c3372h.f18964H;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c3372h.f18964H = i12 - Integer.MIN_VALUE;
            } else {
                c3372h = new C3372h(this, abstractC9529c);
            }
        } else {
            c3372h = new C3372h(this, abstractC9529c);
        }
        C3372h c3372h2 = c3372h;
        Object objDeleteIneligible = c3372h2.f18966f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c3372h2.f18964H;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(objDeleteIneligible);
            AttestationDao attestationDao = (AttestationDao) this.f36396b;
            c3372h2.f18965e = j11;
            c3372h2.f18964H = 1;
            objDeleteIneligible = attestationDao.deleteIneligible(j11, i11, j12, j13, c3372h2);
            if (objDeleteIneligible == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = c3372h2.f18965e;
            AbstractC11267qe.m20542b(objDeleteIneligible);
        }
        AbstractC4012c.m11451c("AttestationLocalDataSource", "deleteIneligible - now: " + j11 + ", count: " + ((Number) objDeleteIneligible).intValue());
        return objDeleteIneligible;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: w */
    public Object m17804w(long j11, AbstractC9529c abstractC9529c) {
        C3379k0 c3379k0;
        if (abstractC9529c instanceof C3379k0) {
            c3379k0 = (C3379k0) abstractC9529c;
            int i11 = c3379k0.f18994H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3379k0.f18994H = i11 - Integer.MIN_VALUE;
            } else {
                c3379k0 = new C3379k0(this, abstractC9529c);
            }
        } else {
            c3379k0 = new C3379k0(this, abstractC9529c);
        }
        Object objDeleteOlderThan = c3379k0.f18996f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3379k0.f18994H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objDeleteOlderThan);
            SpacTransparencyReportDao spacTransparencyReportDao = (SpacTransparencyReportDao) this.f36396b;
            c3379k0.f18995e = j11;
            c3379k0.f18994H = 1;
            objDeleteOlderThan = spacTransparencyReportDao.deleteOlderThan(j11, c3379k0);
            if (objDeleteOlderThan == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = c3379k0.f18995e;
            AbstractC11267qe.m20542b(objDeleteOlderThan);
        }
        int iIntValue = ((Number) objDeleteOlderThan).intValue();
        if (iIntValue > 0) {
            AbstractC4012c.m11453e("SpacTransparencyReportLocalDataSource", "Deleted " + iIntValue + " transparency report records older than " + j11);
        }
        return objDeleteOlderThan;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: x */
    public Object m17805x(SpacTransparencyReportLogModel spacTransparencyReportLogModel, AbstractC9529c abstractC9529c) {
        C3381l0 c3381l0;
        if (abstractC9529c instanceof C3381l0) {
            c3381l0 = (C3381l0) abstractC9529c;
            int i11 = c3381l0.f19001H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3381l0.f19001H = i11 - Integer.MIN_VALUE;
            } else {
                c3381l0 = new C3381l0(this, abstractC9529c);
            }
        } else {
            c3381l0 = new C3381l0(this, abstractC9529c);
        }
        Object objInsert = c3381l0.f19003f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3381l0.f19001H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objInsert);
            SpacTransparencyReportDao spacTransparencyReportDao = (SpacTransparencyReportDao) this.f36396b;
            c3381l0.f19002e = spacTransparencyReportLogModel;
            c3381l0.f19001H = 1;
            objInsert = spacTransparencyReportDao.insert(spacTransparencyReportLogModel, c3381l0);
            if (objInsert == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            spacTransparencyReportLogModel = c3381l0.f19002e;
            AbstractC11267qe.m20542b(objInsert);
        }
        ((Number) objInsert).longValue();
        AbstractC4012c.m11451c("SpacTransparencyReportLocalDataSource", "insert - requestId: " + spacTransparencyReportLogModel.getRequestId());
        return objInsert;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: y */
    public Object m17806y(String str, long j11, int i11, AbstractC9529c abstractC9529c) {
        C3374i c3374i;
        if (abstractC9529c instanceof C3374i) {
            c3374i = (C3374i) abstractC9529c;
            int i12 = c3374i.f18973M;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c3374i.f18973M = i12 - Integer.MIN_VALUE;
            } else {
                c3374i = new C3374i(this, abstractC9529c);
            }
        } else {
            c3374i = new C3374i(this, abstractC9529c);
        }
        C3374i c3374i2 = c3374i;
        Object nonExpiredByModel = c3374i2.f18971H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c3374i2.f18973M;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(nonExpiredByModel);
            AttestationDao attestationDao = (AttestationDao) this.f36396b;
            c3374i2.f18974e = str;
            c3374i2.f18975f = j11;
            c3374i2.f18976s = i11;
            c3374i2.f18973M = 1;
            nonExpiredByModel = attestationDao.getNonExpiredByModel(str, j11, i11, c3374i2);
            if (nonExpiredByModel == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = c3374i2.f18976s;
            j11 = c3374i2.f18975f;
            str = c3374i2.f18974e;
            AbstractC11267qe.m20542b(nonExpiredByModel);
        }
        int size = ((List) nonExpiredByModel).size();
        StringBuilder sbM19445k = AbstractC10177l0.m19445k("getNonExpiredByModel - model: ", str, ", now: ", j11);
        sbM19445k.append(", limit: ");
        sbM19445k.append(i11);
        sbM19445k.append(", count: ");
        sbM19445k.append(size);
        AbstractC4012c.m11451c("AttestationLocalDataSource", sbM19445k.toString());
        return nonExpiredByModel;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: z */
    public Object m17807z(String str, long j11, String str2, int i11, AbstractC9529c abstractC9529c) {
        C3376j c3376j;
        if (abstractC9529c instanceof C3376j) {
            c3376j = (C3376j) abstractC9529c;
            int i12 = c3376j.f18981L;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c3376j.f18981L = i12 - Integer.MIN_VALUE;
            } else {
                c3376j = new C3376j(this, abstractC9529c);
            }
        } else {
            c3376j = new C3376j(this, abstractC9529c);
        }
        C3376j c3376j2 = c3376j;
        Object nonExpiredByModelPreferring = c3376j2.f18984s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c3376j2.f18981L;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(nonExpiredByModelPreferring);
            AttestationDao attestationDao = (AttestationDao) this.f36396b;
            c3376j2.f18982e = str;
            c3376j2.f18983f = str2;
            c3376j2.f18981L = 1;
            nonExpiredByModelPreferring = attestationDao.getNonExpiredByModelPreferring(str, j11, str2, i11, c3376j2);
            if (nonExpiredByModelPreferring == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = c3376j2.f18983f;
            str = c3376j2.f18982e;
            AbstractC11267qe.m20542b(nonExpiredByModelPreferring);
        }
        int size = ((List) nonExpiredByModelPreferring).size();
        StringBuilder sbM17555p = AbstractC8471a.m17555p("getNonExpiredByModelPreferring - model: ", str, ", preferredNodeId: ", str2, ", count: ");
        sbM17555p.append(size);
        AbstractC4012c.m11451c("AttestationLocalDataSource", sbM17555p.toString());
        return nonExpiredByModelPreferring;
    }

    public C8642l(int i11) {
        this.f36395a = 13;
        this.f36396b = new C0009b[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            ((C0009b[]) this.f36396b)[i12] = new C0009b(13);
        }
    }

    public /* synthetic */ C8642l(int i11, Object obj) {
        this.f36395a = i11;
        this.f36396b = obj;
    }

    public C8642l(C4543i c4543i) {
        this.f36395a = 11;
        int i11 = c4543i.f22290b;
        this.f36396b = new C0009b[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            ((C0009b[]) this.f36396b)[i12] = new C0009b(c4543i);
        }
    }

    public /* synthetic */ C8642l(C6337j c6337j, C6328a c6328a) {
        this.f36395a = 22;
        this.f36396b = c6328a;
    }

    public C8642l(AttestationDao attestationDao) {
        this.f36395a = 7;
        AbstractC6405j.m14278f(attestationDao, "attestationDao");
        this.f36396b = attestationDao;
    }

    public C8642l(SpacTransparencyReportDao dao) {
        this.f36395a = 8;
        AbstractC6405j.m14278f(dao, "dao");
        this.f36396b = dao;
    }

    public C8642l(SupportSQLiteOpenHelper openHelper) {
        this.f36395a = 14;
        AbstractC6405j.m14278f(openHelper, "openHelper");
        this.f36396b = openHelper;
    }

    public C8642l(EnumC0853u0 type) {
        this.f36395a = 3;
        AbstractC6405j.m14278f(type, "type");
        this.f36396b = new ArrayList(1);
    }

    public C8642l(C5699e c5699e) {
        this.f36395a = 19;
        ArrayList arrayList = c5699e.f25868a;
        this.f36396b = (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public C8642l(byte b9, int i11) {
        this.f36395a = i11;
        switch (i11) {
            case 6:
                this.f36396b = new CountDownLatch(1);
                break;
            case 21:
                this.f36396b = new ByteArrayOutputStream();
                break;
            case 26:
                this.f36396b = new C7039b();
                break;
            default:
                this.f36396b = new C0998f(1);
                break;
        }
    }
}
