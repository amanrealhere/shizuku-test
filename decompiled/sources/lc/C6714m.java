package lc;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.TreeMap;
import p342oc.C7872t;
import p392qc.C8561b;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: lc.m */
/* JADX INFO: loaded from: classes.dex */
public final class C6714m extends AbstractC6716o {
    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: a */
    public final void mo14818a(C6703f c6703f) {
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: b */
    public final EnumC6718q mo14819b() {
        return EnumC6718q.TYPE_HEADER_ITEM;
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: c */
    public final int mo14823c() {
        return 112;
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: d */
    public final void mo14824d(C6703f c6703f, C8561b c8561b) {
        int iM14840b = c6703f.f29275c.m14840b();
        C6726y c6726y = c6703f.f29273a;
        C6726y c6726y2 = c6703f.f29275c;
        int iM14840b2 = c6726y.m14840b();
        int iM14840b3 = c6726y2.m14840b();
        c6726y2.m14843f();
        int i11 = (iM14840b3 + c6726y2.f29311i) - iM14840b2;
        String strM8493j = AbstractC2834b.m8493j("dex\n", "035", "\u0000");
        if (c8561b.m17661d()) {
            c8561b.m17659b(8, "magic: " + new C7872t(strM8493j).m16613f());
            c8561b.m17659b(4, "checksum");
            c8561b.m17659b(20, "signature");
            int i12 = c6703f.f29287o;
            if (i12 < 0) {
                throw new RuntimeException("file size not yet known");
            }
            c8561b.m17659b(4, "file_size:       ".concat(AbstractC11828o6.m21130c(i12)));
            c8561b.m17659b(4, "header_size:     ".concat(AbstractC11828o6.m21130c(112)));
            c8561b.m17659b(4, "endian_tag:      ".concat(AbstractC11828o6.m21130c(305419896)));
            c8561b.m17659b(4, "link_size:       0");
            c8561b.m17659b(4, "link_off:        0");
            c8561b.m17659b(4, "map_off:         ".concat(AbstractC11828o6.m21130c(iM14840b)));
        }
        for (int i13 = 0; i13 < 8; i13++) {
            c8561b.m17665i(strM8493j.charAt(i13));
        }
        c8561b.m17670n(24);
        int i14 = c6703f.f29287o;
        if (i14 < 0) {
            throw new RuntimeException("file size not yet known");
        }
        c8561b.m17666j(i14);
        c8561b.m17666j(112);
        c8561b.m17666j(305419896);
        c8561b.m17670n(8);
        c8561b.m17666j(iM14840b);
        C6696b0 c6696b0 = c6703f.f29277e;
        c6696b0.m14843f();
        int size = ((TreeMap) c6696b0.f29249g).size();
        int iM14840b4 = size == 0 ? 0 : c6696b0.m14840b();
        if (c8561b.m17661d()) {
            c8561b.m17659b(4, "string_ids_size: ".concat(AbstractC11828o6.m21130c(size)));
            c8561b.m17659b(4, "string_ids_off:  ".concat(AbstractC11828o6.m21130c(iM14840b4)));
        }
        c8561b.m17666j(size);
        c8561b.m17666j(iM14840b4);
        C6696b0 c6696b1 = c6703f.f29278f;
        c6696b1.m14843f();
        int size2 = ((TreeMap) c6696b1.f29249g).size();
        int iM14840b5 = size2 == 0 ? 0 : c6696b1.m14840b();
        if (size2 > 65536) {
            throw new UnsupportedOperationException("too many type ids");
        }
        if (c8561b.m17661d()) {
            c8561b.m17659b(4, "type_ids_size:   ".concat(AbstractC11828o6.m21130c(size2)));
            c8561b.m17659b(4, "type_ids_off:    ".concat(AbstractC11828o6.m21130c(iM14840b5)));
        }
        c8561b.m17666j(size2);
        c8561b.m17666j(iM14840b5);
        C6696b0 c6696b2 = c6703f.f29279g;
        c6696b2.m14843f();
        int size3 = ((TreeMap) c6696b2.f29249g).size();
        int iM14840b6 = size3 == 0 ? 0 : c6696b2.m14840b();
        if (size3 > 65536) {
            throw new UnsupportedOperationException("too many proto ids");
        }
        if (c8561b.m17661d()) {
            c8561b.m17659b(4, "proto_ids_size:  ".concat(AbstractC11828o6.m21130c(size3)));
            c8561b.m17659b(4, "proto_ids_off:   ".concat(AbstractC11828o6.m21130c(iM14840b6)));
        }
        c8561b.m17666j(size3);
        c8561b.m17666j(iM14840b6);
        C6713l c6713l = c6703f.f29280h;
        c6713l.m14843f();
        int size4 = c6713l.f29297f.size();
        int iM14840b7 = size4 == 0 ? 0 : c6713l.m14840b();
        if (c8561b.m17661d()) {
            c8561b.m17659b(4, "field_ids_size:  ".concat(AbstractC11828o6.m21130c(size4)));
            c8561b.m17659b(4, "field_ids_off:   ".concat(AbstractC11828o6.m21130c(iM14840b7)));
        }
        c8561b.m17666j(size4);
        c8561b.m17666j(iM14840b7);
        C6723v c6723v = c6703f.f29281i;
        c6723v.m14843f();
        int size5 = c6723v.f29305f.size();
        int iM14840b8 = size5 == 0 ? 0 : c6723v.m14840b();
        if (c8561b.m17661d()) {
            c8561b.m17659b(4, "method_ids_size: ".concat(AbstractC11828o6.m21130c(size5)));
            c8561b.m17659b(4, "method_ids_off:  ".concat(AbstractC11828o6.m21130c(iM14840b8)));
        }
        c8561b.m17666j(size5);
        c8561b.m17666j(iM14840b8);
        C6699d c6699d = c6703f.f29282j;
        c6699d.m14843f();
        int size6 = c6699d.f29263f.size();
        int iM14840b9 = size6 != 0 ? c6699d.m14840b() : 0;
        if (c8561b.m17661d()) {
            c8561b.m17659b(4, "class_defs_size: ".concat(AbstractC11828o6.m21130c(size6)));
            c8561b.m17659b(4, "class_defs_off:  ".concat(AbstractC11828o6.m21130c(iM14840b9)));
        }
        c8561b.m17666j(size6);
        c8561b.m17666j(iM14840b9);
        if (c8561b.m17661d()) {
            c8561b.m17659b(4, "data_size:       ".concat(AbstractC11828o6.m21130c(i11)));
            c8561b.m17659b(4, "data_off:        ".concat(AbstractC11828o6.m21130c(iM14840b2)));
        }
        c8561b.m17666j(i11);
        c8561b.m17666j(iM14840b2);
    }
}
