package com.samsung.android.motionphoto.utils.p066ex;

import android.util.Log;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
public class HEIFParser {
    private static final String TAG = "HEIFParser";
    InputStream mData;
    Vector<Integer> mXMPMetadataIDs = new Vector<>();
    Vector<ItemReference> referenceList = new Vector<>();
    Vector<ItemLocation> locationList = new Vector<>();
    int mCoverImageID = -1;
    long mXMPOffset = -1;
    long mXMPSize = -1;
    int mVersion = 0;
    int mFlags = 0;
    long mOffset = 0;
    long mFileSize = 0;
    int mRemainChunkSize = 0;
    int mFoundiinfChunk = 0;
    int mFoundpitmChunk = 0;
    int mFoundirefChunk = 0;
    int mFoundilocChunk = 0;

    public class ItemLocation {
        public long base_offset;
        public int construction_method;
        public long itemID;
        public long length;
        public long offset;

        public ItemLocation() {
        }
    }

    public class ItemReference {
        int itemID;
        Vector<Integer> referenceItems = new Vector<>();

        public ItemReference() {
        }
    }

    private long byte2toUInt32(byte[] bArr) {
        int i11 = bArr[0];
        if (i11 < 0) {
            i11 += 256;
        }
        long j11 = i11;
        int i12 = bArr[1];
        if (i12 < 0) {
            i12 += 256;
        }
        long j12 = i12;
        int i13 = bArr[2];
        if (i13 < 0) {
            i13 += 256;
        }
        long j13 = i13;
        int i14 = bArr[3];
        if (i14 < 0) {
            i14 += 256;
        }
        return (j11 << 24) + (j12 << 16) + (j13 << 8) + ((long) i14);
    }

    private int bytetoUInt16(byte[] bArr) {
        int i11 = bArr[0];
        if (i11 < 0) {
            i11 += 256;
        }
        int i12 = bArr[1];
        if (i12 < 0) {
            i12 += 256;
        }
        return (i11 << 8) + i12;
    }

    private int parseFullBoxHeader() {
        byte[] bArr = new byte[4];
        try {
            if (this.mData.read(bArr, 0, 4) != 4) {
                return -1;
            }
            this.mOffset += 4;
            this.mVersion = ((int) byte2toUInt32(bArr)) >> 24;
            return 0;
        } catch (Exception unused) {
            return -1;
        }
    }

    private int parseIinfBox() {
        int i11 = -1;
        if (parseFullBoxHeader() != 0) {
            return -1;
        }
        this.mRemainChunkSize -= 4;
        byte[] bArr = new byte[4];
        int i12 = this.mVersion == 0 ? 2 : 4;
        try {
            if (this.mData.read(bArr, 0, i12) != i12) {
                return -1;
            }
            this.mOffset += (long) i12;
            this.mRemainChunkSize -= i12;
            int iBytetoUInt16 = i12 == 2 ? bytetoUInt16(bArr) : (int) byte2toUInt32(bArr);
            int i13 = 0;
            while (i13 < iBytetoUInt16) {
                try {
                    if (this.mData.read(bArr, 0, 4) != 4) {
                        return i11;
                    }
                    long jByte2toUInt32 = byte2toUInt32(bArr);
                    this.mOffset += 4;
                    this.mRemainChunkSize = (int) (((long) this.mRemainChunkSize) - jByte2toUInt32);
                    try {
                        if (this.mData.read(bArr, 0, 4) != 4) {
                            return i11;
                        }
                        this.mOffset += 4;
                        long j11 = jByte2toUInt32 - 8;
                        int i14 = i11;
                        if (!new String(bArr).equals("infe")) {
                            this.mOffset += j11;
                            try {
                                this.mData.skip(j11);
                            } catch (Exception e2) {
                                Log.e(TAG, "Exception: " + e2.toString());
                                return i14;
                            }
                        } else {
                            if (parseFullBoxHeader() != 0) {
                                return i14;
                            }
                            long j12 = jByte2toUInt32 - 12;
                            int i15 = this.mVersion;
                            if (i15 < 2) {
                                return i14;
                            }
                            int i16 = i15 == 2 ? 2 : 4;
                            try {
                                if (this.mData.read(bArr, 0, i16) != i16) {
                                    return i14;
                                }
                                long j13 = i16;
                                this.mOffset += j13;
                                long j14 = j12 - j13;
                                int iBytetoUInt17 = i16 == 2 ? bytetoUInt16(bArr) : (int) byte2toUInt32(bArr);
                                this.mOffset += 2;
                                try {
                                    this.mData.skip(2L);
                                    try {
                                        if (this.mData.read(bArr, 0, 4) != 4) {
                                            return i14;
                                        }
                                        this.mOffset += 4;
                                        long j15 = j14 - 6;
                                        if (new String(bArr).equals("mime")) {
                                            this.mXMPMetadataIDs.add(Integer.valueOf(iBytetoUInt17));
                                            this.mOffset += j15;
                                        } else {
                                            this.mOffset += j15;
                                        }
                                        try {
                                            this.mData.skip(j15);
                                        } catch (Exception e11) {
                                            Log.e(TAG, "Exception: " + e11.toString());
                                            return i14;
                                        }
                                    } catch (Exception unused) {
                                    }
                                } catch (Exception e12) {
                                    Log.e(TAG, "Exception: " + e12.toString());
                                    return i14;
                                }
                            } catch (Exception unused2) {
                            }
                        }
                        i13++;
                        i11 = i14;
                    } catch (Exception unused3) {
                        return i11;
                    }
                } catch (Exception unused4) {
                    return i11;
                }
            }
            this.mFoundiinfChunk = 1;
            Log.i(TAG, "Found iinf Chunk");
            return 0;
        } catch (Exception unused5) {
            return -1;
        }
    }

    private int parseIlocBox() {
        byte[] bArr = new byte[4];
        if (parseFullBoxHeader() != 0 || this.mVersion > 2) {
            return -1;
        }
        try {
            int i11 = 0;
            int i12 = this.mData.read(bArr, 0, 1);
            byte b9 = bArr[0];
            if (i12 != 1) {
                return -1;
            }
            this.mOffset++;
            int i13 = b9 & 15;
            int i14 = b9 >> 4;
            try {
                int i15 = this.mData.read(bArr, 0, 1);
                byte b11 = bArr[0];
                if (i15 != 1) {
                    return -1;
                }
                this.mOffset++;
                int i16 = this.mVersion;
                int i17 = (i16 == 0 || i16 == 1) ? b11 & 15 : 0;
                int i18 = b11 >> 4;
                int i19 = i16 < 2 ? 2 : 4;
                try {
                    if (this.mData.read(bArr, 0, i19) != i19) {
                        return -1;
                    }
                    long j11 = i19;
                    this.mOffset += j11;
                    int iBytetoUInt16 = i19 == 2 ? bytetoUInt16(bArr) : (int) byte2toUInt32(bArr);
                    long jBytetoUInt16 = 0;
                    int i21 = 0;
                    while (i21 < iBytetoUInt16) {
                        try {
                            if (this.mData.read(bArr, i11, i19) != i19) {
                                return -1;
                            }
                            int i22 = i14;
                            this.mOffset += j11;
                            int iBytetoUInt17 = i19 == 2 ? bytetoUInt16(bArr) : (int) byte2toUInt32(bArr);
                            int i23 = this.mVersion;
                            int i24 = iBytetoUInt16;
                            long j12 = 2;
                            if (i23 == 1 || i23 == 2) {
                                this.mOffset += 2;
                                try {
                                    this.mData.skip(2L);
                                    j12 = 2;
                                } catch (Exception e2) {
                                    Log.e(TAG, "Exception: " + e2.toString());
                                    return -1;
                                }
                            }
                            this.mOffset += j12;
                            try {
                                this.mData.skip(j12);
                                if (i18 > 0) {
                                    try {
                                        int i25 = this.mData.read(bArr, 0, i18);
                                        jBytetoUInt16 = i19 == 2 ? bytetoUInt16(bArr) : byte2toUInt32(bArr);
                                        if (i25 != i18) {
                                            return -1;
                                        }
                                        this.mOffset += (long) i18;
                                    } catch (Exception unused) {
                                        return -1;
                                    }
                                }
                                try {
                                    int i26 = this.mData.read(bArr, 0, 2);
                                    int iBytetoUInt18 = bytetoUInt16(bArr);
                                    if (i26 != 2) {
                                        return -1;
                                    }
                                    this.mOffset += 2;
                                    if (iBytetoUInt18 != 1) {
                                        return -1;
                                    }
                                    int i27 = this.mData.read(bArr, 0, i17);
                                    byte2toUInt32(bArr);
                                    if (i27 != i17) {
                                        return -1;
                                    }
                                    this.mOffset += (long) i17;
                                    int i28 = this.mData.read(bArr, 0, i22);
                                    int i29 = i21;
                                    long jByte2toUInt32 = byte2toUInt32(bArr);
                                    if (i28 != i22) {
                                        return -1;
                                    }
                                    this.mOffset += (long) i22;
                                    int i31 = this.mData.read(bArr, 0, i13);
                                    int i32 = iBytetoUInt17;
                                    long jByte2toUInt33 = byte2toUInt32(bArr);
                                    if (i31 != i13) {
                                        return -1;
                                    }
                                    int i33 = i19;
                                    this.mOffset += (long) i13;
                                    ItemLocation itemLocation = new ItemLocation();
                                    itemLocation.base_offset = jBytetoUInt16;
                                    itemLocation.itemID = i32;
                                    itemLocation.offset = jByte2toUInt32;
                                    itemLocation.length = jByte2toUInt33;
                                    this.locationList.add(itemLocation);
                                    i21 = i29 + 1;
                                    i14 = i22;
                                    iBytetoUInt16 = i24;
                                    bArr = bArr;
                                    i19 = i33;
                                    i13 = i13;
                                    i11 = 0;
                                } catch (Exception unused2) {
                                    return -1;
                                }
                            } catch (Exception e11) {
                                Log.e(TAG, "Exception: " + e11.toString());
                                return -1;
                            }
                        } catch (Exception unused3) {
                        }
                    }
                    this.mFoundilocChunk = 1;
                    Log.i(TAG, "Found iloc Chunk");
                    return 0;
                } catch (Exception unused4) {
                    return -1;
                }
            } catch (Exception unused5) {
                return -1;
            }
        } catch (Exception unused6) {
            return -1;
        }
    }

    private int parseIrefBox(long j11) {
        int i11 = 4;
        byte[] bArr = new byte[4];
        int i12 = -1;
        if (parseFullBoxHeader() != 0) {
            return -1;
        }
        long j12 = 4;
        long j13 = j11 - 4;
        int i13 = this.mVersion == 0 ? 2 : 4;
        while (j13 > 0) {
            try {
                if (this.mData.read(bArr, 0, i11) != i11) {
                    return i12;
                }
                long jByte2toUInt32 = byte2toUInt32(bArr);
                int i14 = i12;
                long j14 = j12;
                this.mOffset += j14;
                try {
                    if (this.mData.read(bArr, 0, i11) != i11) {
                        return i14;
                    }
                    this.mOffset += j14;
                    long j15 = j13 - 8;
                    if (new String(bArr).equals("cdsc")) {
                        try {
                            if (this.mData.read(bArr, 0, i13) != i13) {
                                return i14;
                            }
                            long j16 = i13;
                            this.mOffset += j16;
                            long j17 = j15 - j16;
                            int iBytetoUInt16 = i13 == 2 ? bytetoUInt16(bArr) : (int) byte2toUInt32(bArr);
                            this.mOffset += 2;
                            long j18 = j17 - 2;
                            if (this.mData.read(bArr, 0, 2) != 2 || this.mData.read(bArr, 0, i13) != i13) {
                                return i14;
                            }
                            this.mOffset += j16;
                            j13 = j18 - j16;
                            int iBytetoUInt17 = i13 == 2 ? bytetoUInt16(bArr) : (int) byte2toUInt32(bArr);
                            ItemReference itemReference = new ItemReference();
                            itemReference.itemID = iBytetoUInt16;
                            itemReference.referenceItems.add(Integer.valueOf(iBytetoUInt17));
                            this.referenceList.add(itemReference);
                        } catch (Exception unused) {
                            return i14;
                        }
                    } else {
                        long j19 = jByte2toUInt32 - 8;
                        this.mOffset += j19;
                        j13 = j15 - j19;
                        try {
                            this.mData.skip(j19);
                        } catch (Exception e2) {
                            Log.e(TAG, "Exception: " + e2.toString());
                            return i14;
                        }
                    }
                    i12 = i14;
                    j12 = j14;
                    bArr = bArr;
                    i11 = 4;
                } catch (Exception unused2) {
                }
            } catch (Exception unused3) {
                return i12;
            }
        }
        int i15 = i12;
        if (j13 < 0) {
            return i15;
        }
        this.mFoundirefChunk = 1;
        Log.i(TAG, "Found iref Chunk");
        return 0;
    }

    private int parsePitmBox() {
        byte[] bArr = new byte[4];
        if (parseFullBoxHeader() != 0) {
            return -1;
        }
        this.mRemainChunkSize -= 4;
        int i11 = this.mVersion == 0 ? 2 : 4;
        try {
            if (this.mData.read(bArr, 0, i11) != i11) {
                return -1;
            }
            this.mOffset += (long) i11;
            this.mRemainChunkSize -= i11;
            if (i11 == 2) {
                this.mCoverImageID = bytetoUInt16(bArr);
            } else {
                this.mCoverImageID = (int) byte2toUInt32(bArr);
            }
            this.mFoundpitmChunk = 1;
            return 0;
        } catch (Exception unused) {
            return -1;
        }
    }

    public MotionPhotoVideoUtils.XMPInformation getCoverImageXMPOffsetAndSize(InputStream inputStream) throws IOException {
        this.mData = inputStream;
        byte[] bArr = new byte[4];
        while (true) {
            if (this.mFoundiinfChunk == 1 && this.mFoundpitmChunk == 1 && this.mFoundirefChunk == 1 && this.mFoundilocChunk == 1) {
                if (this.mXMPMetadataIDs.size() == 0) {
                    return null;
                }
                for (int i11 = 0; i11 < this.referenceList.size(); i11++) {
                    ItemReference itemReference = this.referenceList.get(i11);
                    int iIntValue = itemReference.referenceItems.get(0).intValue();
                    int i12 = itemReference.itemID;
                    if (iIntValue == this.mCoverImageID && this.mXMPMetadataIDs.contains(Integer.valueOf(i12))) {
                        for (int i13 = 0; i13 < this.locationList.size(); i13++) {
                            ItemLocation itemLocation = this.locationList.get(i13);
                            if (itemLocation.itemID == i12) {
                                FileInputStream fileInputStream = (FileInputStream) inputStream;
                                byte[] bArr2 = new byte[(int) itemLocation.length];
                                fileInputStream.getChannel().position(itemLocation.base_offset + itemLocation.offset);
                                fileInputStream.read(bArr2, 0, (int) itemLocation.length);
                                return new MotionPhotoVideoUtils.XMPInformation(itemLocation.base_offset + itemLocation.offset, itemLocation.length, bArr2);
                            }
                        }
                    }
                }
                return null;
            }
            try {
                if (this.mData.read(bArr, 0, 4) != 4) {
                    return null;
                }
                this.mOffset += 4;
                long jByte2toUInt32 = byte2toUInt32(bArr);
                try {
                    if (this.mData.read(bArr, 0, 4) != 4) {
                        return null;
                    }
                    this.mOffset += 4;
                    long j11 = jByte2toUInt32 - 8;
                    String str = new String(bArr);
                    if (str.equals("iinf")) {
                        parseIinfBox();
                    } else if (str.equals("iref")) {
                        parseIrefBox(j11);
                    } else if (str.equals("pitm")) {
                        parsePitmBox();
                    } else if (str.equals("iloc")) {
                        parseIlocBox();
                    } else if (str.equals("meta")) {
                        this.mOffset += 4;
                        try {
                            this.mData.skip(4L);
                        } catch (Exception e2) {
                            Log.e(TAG, "Exception: " + e2.toString());
                            return null;
                        }
                    } else {
                        try {
                            this.mData.skip(j11);
                            this.mOffset += j11;
                        } catch (Exception e11) {
                            Log.e(TAG, "Exception: " + e11.toString());
                            return null;
                        }
                    }
                } catch (Exception unused) {
                    Log.i(TAG, "read fail");
                    return null;
                }
            } catch (Exception unused2) {
            }
        }
    }

    public long getVideoOffset(InputStream inputStream) throws IOException {
        long jAvailable = inputStream.available();
        byte[] bArr = new byte[4];
        long j11 = 0;
        while (jAvailable > j11) {
            try {
                if (inputStream.read(bArr, 0, 4) != 4) {
                    return 0L;
                }
                long jByte2toUInt32 = byte2toUInt32(bArr);
                try {
                    if (inputStream.read(bArr, 0, 4) != 4) {
                        return 0L;
                    }
                    long j12 = j11 + 8;
                    long j13 = jByte2toUInt32 - 8;
                    String str = new String(bArr);
                    if (str.equals("mpvd")) {
                        Log.i(TAG, "Found mpvd:)");
                        return j12;
                    }
                    Log.i(TAG, "parsing-- ".concat(str));
                    try {
                        inputStream.skip(j13);
                        j11 = j12 + j13;
                    } catch (Exception e2) {
                        Log.e(TAG, "Exception: " + e2.toString());
                        return 0L;
                    }
                } catch (Exception unused) {
                    Log.i(TAG, "read fail");
                    return 0L;
                }
            } catch (Exception unused2) {
            }
        }
        StringBuilder sbM169u = AbstractC0073a.m169u(jAvailable, "///Finished parsing, filesize:", " offset:");
        sbM169u.append(j11);
        Log.i(TAG, sbM169u.toString());
        return 0L;
    }
}
