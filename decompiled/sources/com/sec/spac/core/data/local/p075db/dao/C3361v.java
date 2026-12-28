package com.sec.spac.core.data.local.p075db.dao;

import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditableEvent;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.MultiAddEventActivity;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.BarcodeType;
import com.samsung.android.app.smartcapture.solution.solutionadapter.barcode.MlKitBarcodeExtractor;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.C7339v;
import mu.C7341x;
import p156fu.C4887a;
import p423rd.C8949a;
import q00.AbstractC8471a;
import sd.InterfaceC9451a;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.v */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3361v implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18922a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f18923b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18924c;

    public /* synthetic */ C3361v(int i11, int i12, Object obj) {
        this.f18922a = i12;
        this.f18924c = obj;
        this.f18923b = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BarcodeType barcodeType;
        int i11 = this.f18922a;
        Unit unit = Unit.f28134a;
        int i12 = 0;
        Object obj2 = this.f18924c;
        int i13 = this.f18923b;
        switch (i11) {
            case 0:
                return ((SpacTransparencyReportDao_Impl) obj2).lambda$deleteExcessRecords$1(i13, (Continuation) obj);
            case 1:
                int i14 = PipelineDelegate.f16513j;
                AbstractC6405j.m14278f((Integer) obj, "it");
                ((PipelineDelegate) obj2).f16516c.mo6511c(AbstractC8471a.m17545f(i13, "Output pipeline is null, bitmap:"), new Object[0]);
                return new ConcurrentHashMap();
            case 2:
                MultiAddEventActivity multiAddEventActivity = (MultiAddEventActivity) obj2;
                EditableEvent it = (EditableEvent) obj;
                MultiAddEventActivity.Companion companion = MultiAddEventActivity.f10294A2;
                AbstractC6405j.m14278f(it, "it");
                ArrayList arrayList = multiAddEventActivity.f10296t2;
                arrayList.set(i13, EditableEvent.copy$default(it, null, null, null, 0L, 0L, false, ((EditableEvent) arrayList.get(i13)).getSelected(), 63, null));
                multiAddEventActivity.m5576D(i13);
                return unit;
            default:
                C4887a c4887a = (C4887a) obj2;
                List<C8949a> list = (List) obj;
                int i15 = MlKitBarcodeExtractor.f16973b;
                if (list != null && (!list.isEmpty())) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (C8949a c8949a : list) {
                        if (c8949a != null) {
                            InterfaceC9451a interfaceC9451a = c8949a.f37250a;
                            Point[] pointArr = c8949a.f37252c;
                            Rect rect = c8949a.f37251b;
                            String strMo17192g = interfaceC9451a.mo17192g();
                            Log.m6501a("MlKitBarcodeExtractor", "boundary:: " + rect);
                            int format = interfaceC9451a.getFormat();
                            if (format > 4096 || format == 0) {
                                format = -1;
                            }
                            if (format == 1) {
                                barcodeType = BarcodeType.CODE_128;
                            } else if (format != 2) {
                                switch (format) {
                                    case 4:
                                        barcodeType = BarcodeType.CODE_93;
                                        break;
                                    case 8:
                                        barcodeType = BarcodeType.CODABAR;
                                        break;
                                    case 16:
                                        barcodeType = BarcodeType.DATA_MATRIX;
                                        break;
                                    case 32:
                                        barcodeType = BarcodeType.EAN_13;
                                        break;
                                    case 64:
                                        barcodeType = BarcodeType.EAN_8;
                                        break;
                                    case 128:
                                        barcodeType = BarcodeType.ITF;
                                        break;
                                    case 256:
                                        barcodeType = BarcodeType.QR_CODE;
                                        break;
                                    case 512:
                                        barcodeType = BarcodeType.UPC_A;
                                        break;
                                    case SpenSettingSelectionInfo.FIND_TYPE_FORMULA /* 1024 */:
                                        barcodeType = BarcodeType.UPC_E;
                                        break;
                                    case SpenSettingSelectionInfo.FIND_TYPE_TABLE /* 2048 */:
                                        barcodeType = BarcodeType.PDF_417;
                                        break;
                                    case SpenSettingSelectionInfo.FIND_TYPE_WEB /* 4096 */:
                                        barcodeType = BarcodeType.AZTEC;
                                        break;
                                    default:
                                        barcodeType = BarcodeType.UNKNOWN;
                                        break;
                                }
                            } else {
                                barcodeType = BarcodeType.CODE_39;
                            }
                            BarcodeType barcodeType2 = barcodeType;
                            List listM15681O = C7339v.f30921a;
                            if (i13 == 1 && i12 < 5) {
                                i12++;
                                if (strMo17192g != null) {
                                    BarcodeEntity barcodeEntity = rect != null ? new BarcodeEntity(rect, pointArr != null ? AbstractC7329l.m15681O(pointArr) : listM15681O, strMo17192g, barcodeType2, null, 226) : null;
                                    if (barcodeEntity != null) {
                                        linkedHashSet.add(barcodeEntity);
                                    }
                                }
                            }
                            if (strMo17192g != null && strMo17192g.length() != 0 && rect != null) {
                                if (pointArr != null) {
                                    listM15681O = AbstractC7329l.m15681O(pointArr);
                                }
                                linkedHashSet.add(new BarcodeEntity(rect, listM15681O, strMo17192g, barcodeType2, null, 226));
                            }
                        }
                    }
                    if (!c4887a.m12343a()) {
                        c4887a.m12345c(linkedHashSet);
                    }
                } else if (!c4887a.m12343a()) {
                    c4887a.m12345c(C7341x.f30923a);
                }
                return unit;
        }
    }

    public /* synthetic */ C3361v(int i11, C4887a c4887a) {
        this.f18922a = 3;
        this.f18923b = i11;
        this.f18924c = c4887a;
    }
}
