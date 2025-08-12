package com.fasterxml.jackson.core.json.async;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.async.ByteArrayFeeder;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.base.ParserMinimalBase;
import com.fasterxml.jackson.core.io.CharTypes;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import com.fasterxml.jackson.core.util.TextBuffer;
import com.fasterxml.jackson.core.util.VersionUtil;
import com.google.android.gms.drive.ExecutionOptions;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.common.primitives.UnsignedBytes;
import java.io.OutputStream;

public class NonBlockingJsonParser extends NonBlockingJsonParserBase implements ByteArrayFeeder {
    protected static final int[] _icLatin1 = CharTypes.getInputCodeLatin1();
    private static final int[] _icUTF8 = CharTypes.getInputCodeUtf8();
    protected byte[] _inputBuffer = ParserMinimalBase.NO_BYTES;
    protected int _origBufferLen;

    public NonBlockingJsonParser(IOContext iOContext, int i2, ByteQuadsCanonicalizer byteQuadsCanonicalizer) {
        super(iOContext, i2, byteQuadsCanonicalizer);
    }

    private final int _decodeCharEscape() {
        return this._inputEnd - this._inputPtr < 5 ? _decodeSplitEscaped(0, -1) : _decodeFastCharEscape();
    }

    private final int _decodeFastCharEscape() {
        byte[] bArr = this._inputBuffer;
        int i2 = this._inputPtr;
        int i3 = i2 + 1;
        this._inputPtr = i3;
        byte b3 = bArr[i2];
        if (b3 == 34 || b3 == 47 || b3 == 92) {
            return (char) b3;
        }
        if (b3 == 98) {
            return 8;
        }
        if (b3 == 102) {
            return 12;
        }
        if (b3 == 110) {
            return 10;
        }
        if (b3 == 114) {
            return 13;
        }
        if (b3 == 116) {
            return 9;
        }
        if (b3 != 117) {
            return _handleUnrecognizedCharacterEscape((char) b3);
        }
        this._inputPtr = i2 + 2;
        byte b4 = bArr[i3];
        int charToHex = CharTypes.charToHex(b4);
        if (charToHex >= 0) {
            byte[] bArr2 = this._inputBuffer;
            int i4 = this._inputPtr;
            this._inputPtr = i4 + 1;
            b4 = bArr2[i4];
            int charToHex2 = CharTypes.charToHex(b4);
            if (charToHex2 >= 0) {
                int i5 = (charToHex << 4) | charToHex2;
                byte[] bArr3 = this._inputBuffer;
                int i6 = this._inputPtr;
                this._inputPtr = i6 + 1;
                byte b5 = bArr3[i6];
                int charToHex3 = CharTypes.charToHex(b5);
                if (charToHex3 >= 0) {
                    int i7 = (i5 << 4) | charToHex3;
                    byte[] bArr4 = this._inputBuffer;
                    int i8 = this._inputPtr;
                    this._inputPtr = i8 + 1;
                    b5 = bArr4[i8];
                    int charToHex4 = CharTypes.charToHex(b5);
                    if (charToHex4 >= 0) {
                        return (i7 << 4) | charToHex4;
                    }
                }
                b4 = b5;
            }
        }
        _reportUnexpectedChar(b4 & UnsignedBytes.MAX_VALUE, "expected a hex-digit for character escape sequence");
        return -1;
    }

    private int _decodeSplitEscaped(int i2, int i3) {
        int i4 = this._inputPtr;
        int i5 = this._inputEnd;
        if (i4 >= i5) {
            this._quoted32 = i2;
            this._quotedDigits = i3;
            return -1;
        }
        byte[] bArr = this._inputBuffer;
        int i6 = i4 + 1;
        this._inputPtr = i6;
        byte b3 = bArr[i4];
        if (i3 == -1) {
            if (b3 == 34 || b3 == 47 || b3 == 92) {
                return b3;
            }
            if (b3 == 98) {
                return 8;
            }
            if (b3 == 102) {
                return 12;
            }
            if (b3 == 110) {
                return 10;
            }
            if (b3 == 114) {
                return 13;
            }
            if (b3 == 116) {
                return 9;
            }
            if (b3 != 117) {
                return _handleUnrecognizedCharacterEscape((char) b3);
            }
            i3 = 0;
            if (i6 >= i5) {
                this._quotedDigits = 0;
                this._quoted32 = 0;
                return -1;
            }
            this._inputPtr = i4 + 2;
            b3 = bArr[i6];
        }
        byte b4 = b3 & UnsignedBytes.MAX_VALUE;
        while (true) {
            int charToHex = CharTypes.charToHex(b4);
            if (charToHex < 0) {
                _reportUnexpectedChar(b4, "expected a hex-digit for character escape sequence");
            }
            i2 = (i2 << 4) | charToHex;
            i3++;
            if (i3 == 4) {
                return i2;
            }
            int i7 = this._inputPtr;
            if (i7 >= this._inputEnd) {
                this._quotedDigits = i3;
                this._quoted32 = i2;
                return -1;
            }
            byte[] bArr2 = this._inputBuffer;
            this._inputPtr = i7 + 1;
            b4 = bArr2[i7] & UnsignedBytes.MAX_VALUE;
        }
    }

    private final boolean _decodeSplitMultiByte(int i2, int i3, boolean z2) {
        if (i3 == 1) {
            i2 = _decodeSplitEscaped(0, -1);
            if (i2 < 0) {
                this._minorState = 41;
                return false;
            }
        } else if (i3 != 2) {
            if (i3 == 3) {
                int i4 = i2 & 15;
                if (z2) {
                    byte[] bArr = this._inputBuffer;
                    int i5 = this._inputPtr;
                    this._inputPtr = i5 + 1;
                    return _decodeSplitUTF8_3(i4, 1, bArr[i5]);
                }
                this._minorState = 43;
                this._pending32 = i4;
                this._pendingBytes = 1;
                return false;
            } else if (i3 == 4) {
                int i6 = i2 & 7;
                if (z2) {
                    byte[] bArr2 = this._inputBuffer;
                    int i7 = this._inputPtr;
                    this._inputPtr = i7 + 1;
                    return _decodeSplitUTF8_4(i6, 1, bArr2[i7]);
                }
                this._pending32 = i6;
                this._pendingBytes = 1;
                this._minorState = 44;
                return false;
            } else if (i2 < 32) {
                _throwUnquotedSpace(i2, "string value");
            } else {
                _reportInvalidChar(i2);
            }
        } else if (z2) {
            byte[] bArr3 = this._inputBuffer;
            int i8 = this._inputPtr;
            this._inputPtr = i8 + 1;
            i2 = _decodeUTF8_2(i2, bArr3[i8]);
        } else {
            this._minorState = 42;
            this._pending32 = i2;
            return false;
        }
        this._textBuffer.append((char) i2);
        return true;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, byte], vars: [r6v0 ?, r6v1 ?, r6v5 ?]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:102)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:78)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:69)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:32)
        */
    private final boolean _decodeSplitUTF8_3(int r4, int r5, 
/*
Method generation error in method: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._decodeSplitUTF8_3(int, int, int):boolean, dex: classes.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v0 ?
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:157)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:129)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:313)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
    	at java.util.ArrayList.forEach(ArrayList.java:1259)
    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
    	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
    
*/

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, byte], vars: [r9v0 ?, r9v1 ?, r9v2 ?, r9v8 ?, r9v11 ?]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:102)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:78)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:69)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:32)
        */
    private final boolean _decodeSplitUTF8_4(int r7, int r8, 
/*
Method generation error in method: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._decodeSplitUTF8_4(int, int, int):boolean, dex: classes.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ?
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:157)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:129)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:313)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
    	at java.util.ArrayList.forEach(ArrayList.java:1259)
    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
    	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
    
*/

    private final int _decodeUTF8_2(int i2, int i3) {
        if ((i3 & 192) != 128) {
            _reportInvalidOther(i3 & 255, this._inputPtr);
        }
        return ((i2 & 31) << 6) | (i3 & 63);
    }

    private final int _decodeUTF8_3(int i2, int i3, int i4) {
        int i5 = i2 & 15;
        if ((i3 & 192) != 128) {
            _reportInvalidOther(i3 & 255, this._inputPtr);
        }
        int i6 = (i5 << 6) | (i3 & 63);
        if ((i4 & 192) != 128) {
            _reportInvalidOther(i4 & 255, this._inputPtr);
        }
        return (i6 << 6) | (i4 & 63);
    }

    private final int _decodeUTF8_4(int i2, int i3, int i4, int i5) {
        if ((i3 & 192) != 128) {
            _reportInvalidOther(i3 & 255, this._inputPtr);
        }
        int i6 = ((i2 & 7) << 6) | (i3 & 63);
        if ((i4 & 192) != 128) {
            _reportInvalidOther(i4 & 255, this._inputPtr);
        }
        int i7 = (i6 << 6) | (i4 & 63);
        if ((i5 & 192) != 128) {
            _reportInvalidOther(i5 & 255, this._inputPtr);
        }
        return ((i7 << 6) | (i5 & 63)) - ExecutionOptions.MAX_TRACKING_TAG_STRING_LENGTH;
    }

    private final String _fastParseName() {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i2 = this._inputPtr;
        int i3 = i2 + 1;
        byte b3 = bArr[i2] & UnsignedBytes.MAX_VALUE;
        if (iArr[b3] == 0) {
            int i4 = i2 + 2;
            byte b4 = bArr[i3] & UnsignedBytes.MAX_VALUE;
            if (iArr[b4] == 0) {
                byte b5 = b4 | (b3 << 8);
                int i5 = i2 + 3;
                byte b6 = bArr[i4] & UnsignedBytes.MAX_VALUE;
                if (iArr[b6] == 0) {
                    byte b7 = (b5 << 8) | b6;
                    int i6 = i2 + 4;
                    byte b8 = bArr[i5] & UnsignedBytes.MAX_VALUE;
                    if (iArr[b8] == 0) {
                        byte b9 = (b7 << 8) | b8;
                        int i7 = i2 + 5;
                        byte b10 = bArr[i6] & UnsignedBytes.MAX_VALUE;
                        if (iArr[b10] == 0) {
                            this._quad1 = b9;
                            return _parseMediumName(i7, b10);
                        } else if (b10 != 34) {
                            return null;
                        } else {
                            this._inputPtr = i7;
                            return _findName(b9, 4);
                        }
                    } else if (b8 != 34) {
                        return null;
                    } else {
                        this._inputPtr = i6;
                        return _findName(b7, 3);
                    }
                } else if (b6 != 34) {
                    return null;
                } else {
                    this._inputPtr = i5;
                    return _findName(b5, 2);
                }
            } else if (b4 != 34) {
                return null;
            } else {
                this._inputPtr = i4;
                return _findName(b3, 1);
            }
        } else if (b3 != 34) {
            return null;
        } else {
            this._inputPtr = i3;
            return "";
        }
    }

    private JsonToken _finishAposName(int i2, int i3, int i4) {
        int[] iArr = this._quadBuffer;
        int[] iArr2 = _icLatin1;
        while (true) {
            int i5 = this._inputPtr;
            if (i5 >= this._inputEnd) {
                this._quadLength = i2;
                this._pending32 = r10;
                this._pendingBytes = r11;
                this._minorState = 9;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i5 + 1;
            int i6 = bArr[i5] & UnsignedBytes.MAX_VALUE;
            if (i6 == 39) {
                if (r11 > 0) {
                    if (i2 >= iArr.length) {
                        iArr = ParserBase.growArrayBy(iArr, iArr.length);
                        this._quadBuffer = iArr;
                    }
                    iArr[i2] = NonBlockingJsonParserBase._padLastQuad(r10, r11);
                    i2++;
                } else if (i2 == 0) {
                    return _fieldComplete("");
                }
                String findName = this._symbols.findName(iArr, i2);
                if (findName == null) {
                    findName = _addName(iArr, i2, r11);
                }
                return _fieldComplete(findName);
            }
            if (!(i6 == 34 || iArr2[i6] == 0)) {
                if (i6 != 92) {
                    _throwUnquotedSpace(i6, "name");
                } else {
                    i6 = _decodeCharEscape();
                    if (i6 < 0) {
                        this._minorState = 8;
                        this._minorStateAfterSplit = 9;
                        this._quadLength = i2;
                        this._pending32 = r10;
                        this._pendingBytes = r11;
                        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                        this._currToken = jsonToken2;
                        return jsonToken2;
                    }
                }
                if (i6 > 127) {
                    int i7 = 0;
                    if (r11 >= 4) {
                        if (i2 >= iArr.length) {
                            iArr = ParserBase.growArrayBy(iArr, iArr.length);
                            this._quadBuffer = iArr;
                        }
                        iArr[i2] = r10;
                        i2++;
                        r10 = 0;
                        r11 = 0;
                    }
                    int i8 = r10 << 8;
                    if (i6 < 2048) {
                        r10 = i8 | (i6 >> 6) | 192;
                        r11++;
                    } else {
                        int i9 = i8 | (i6 >> 12) | 224;
                        int i10 = r11 + 1;
                        if (i10 >= 4) {
                            if (i2 >= iArr.length) {
                                iArr = ParserBase.growArrayBy(iArr, iArr.length);
                                this._quadBuffer = iArr;
                            }
                            iArr[i2] = i9;
                            i2++;
                            i10 = 0;
                        } else {
                            i7 = i9;
                        }
                        r10 = (i7 << 8) | ((i6 >> 6) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN;
                        r11 = i10 + 1;
                    }
                    i6 = (i6 & 63) | UserVerificationMethods.USER_VERIFY_PATTERN;
                }
            }
            if (r11 < 4) {
                i4 = r11 + 1;
                i3 = (r10 << 8) | i6;
            } else {
                if (i2 >= iArr.length) {
                    iArr = ParserBase.growArrayBy(iArr, iArr.length);
                    this._quadBuffer = iArr;
                }
                iArr[i2] = r10;
                i2++;
                i3 = i6;
                i4 = 1;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r8v0 */
    /* JADX WARNING: type inference failed for: r8v1, types: [int] */
    /* JADX WARNING: type inference failed for: r8v2 */
    /* JADX WARNING: type inference failed for: r8v4 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.fasterxml.jackson.core.JsonToken _finishAposString() {
        /*
            r13 = this;
            int[] r0 = _icUTF8
            byte[] r1 = r13._inputBuffer
            com.fasterxml.jackson.core.util.TextBuffer r2 = r13._textBuffer
            char[] r2 = r2.getBufferWithoutReset()
            com.fasterxml.jackson.core.util.TextBuffer r3 = r13._textBuffer
            int r3 = r3.getCurrentSegmentSize()
            int r4 = r13._inputPtr
            int r5 = r13._inputEnd
            int r5 = r5 + -5
        L_0x0016:
            int r6 = r13._inputEnd
            r7 = 45
            if (r4 < r6) goto L_0x002a
            r13._inputPtr = r4
            r13._minorState = r7
            com.fasterxml.jackson.core.util.TextBuffer r0 = r13._textBuffer
            r0.setCurrentLength(r3)
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r13._currToken = r0
            return r0
        L_0x002a:
            int r6 = r2.length
            r8 = 0
            if (r3 < r6) goto L_0x0035
            com.fasterxml.jackson.core.util.TextBuffer r2 = r13._textBuffer
            char[] r2 = r2.finishCurrentSegment()
            r3 = r8
        L_0x0035:
            int r6 = r13._inputEnd
            int r9 = r2.length
            int r9 = r9 - r3
            int r9 = r9 + r4
            int r6 = java.lang.Math.min(r6, r9)
        L_0x003e:
            if (r4 >= r6) goto L_0x0016
            int r9 = r4 + 1
            byte r10 = r1[r4]
            r10 = r10 & 255(0xff, float:3.57E-43)
            r11 = r0[r10]
            if (r11 == 0) goto L_0x00fa
            r12 = 34
            if (r10 == r12) goto L_0x00fa
            r6 = 1
            if (r9 < r5) goto L_0x007b
            r13._inputPtr = r9
            com.fasterxml.jackson.core.util.TextBuffer r2 = r13._textBuffer
            r2.setCurrentLength(r3)
            r2 = r0[r10]
            int r3 = r13._inputEnd
            if (r9 >= r3) goto L_0x005f
            r8 = r6
        L_0x005f:
            boolean r2 = r13._decodeSplitMultiByte(r10, r2, r8)
            if (r2 != 0) goto L_0x006c
            r13._minorStateAfterSplit = r7
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r13._currToken = r0
            return r0
        L_0x006c:
            com.fasterxml.jackson.core.util.TextBuffer r2 = r13._textBuffer
            char[] r2 = r2.getBufferWithoutReset()
            com.fasterxml.jackson.core.util.TextBuffer r3 = r13._textBuffer
            int r3 = r3.getCurrentSegmentSize()
            int r4 = r13._inputPtr
            goto L_0x0016
        L_0x007b:
            if (r11 == r6) goto L_0x00e0
            r6 = 2
            if (r11 == r6) goto L_0x00d5
            r6 = 3
            if (r11 == r6) goto L_0x00c6
            r6 = 4
            if (r11 == r6) goto L_0x0095
            r4 = 32
            if (r10 >= r4) goto L_0x0090
            java.lang.String r4 = "string value"
            r13._throwUnquotedSpace(r10, r4)
            goto L_0x0093
        L_0x0090:
            r13._reportInvalidChar(r10)
        L_0x0093:
            r4 = r9
            goto L_0x00e8
        L_0x0095:
            byte[] r6 = r13._inputBuffer
            int r7 = r4 + 2
            byte r9 = r6[r9]
            int r11 = r4 + 3
            byte r7 = r6[r7]
            int r4 = r4 + 4
            byte r6 = r6[r11]
            int r6 = r13._decodeUTF8_4(r10, r9, r7, r6)
            int r7 = r3 + 1
            int r9 = r6 >> 10
            r10 = 55296(0xd800, float:7.7486E-41)
            r9 = r9 | r10
            char r9 = (char) r9
            r2[r3] = r9
            int r3 = r2.length
            if (r7 < r3) goto L_0x00bd
            com.fasterxml.jackson.core.util.TextBuffer r2 = r13._textBuffer
            char[] r2 = r2.finishCurrentSegment()
            r3 = r8
            goto L_0x00be
        L_0x00bd:
            r3 = r7
        L_0x00be:
            r6 = r6 & 1023(0x3ff, float:1.434E-42)
            r7 = 56320(0xdc00, float:7.8921E-41)
            r10 = r6 | r7
            goto L_0x00e8
        L_0x00c6:
            byte[] r6 = r13._inputBuffer
            int r7 = r4 + 2
            byte r9 = r6[r9]
            int r4 = r4 + 3
            byte r6 = r6[r7]
            int r10 = r13._decodeUTF8_3(r10, r9, r6)
            goto L_0x00e8
        L_0x00d5:
            byte[] r6 = r13._inputBuffer
            int r4 = r4 + 2
            byte r6 = r6[r9]
            int r10 = r13._decodeUTF8_2(r10, r6)
            goto L_0x00e8
        L_0x00e0:
            r13._inputPtr = r9
            int r10 = r13._decodeFastCharEscape()
            int r4 = r13._inputPtr
        L_0x00e8:
            int r6 = r2.length
            if (r3 < r6) goto L_0x00f2
            com.fasterxml.jackson.core.util.TextBuffer r2 = r13._textBuffer
            char[] r2 = r2.finishCurrentSegment()
            goto L_0x00f3
        L_0x00f2:
            r8 = r3
        L_0x00f3:
            int r3 = r8 + 1
            char r6 = (char) r10
            r2[r8] = r6
            goto L_0x0016
        L_0x00fa:
            r4 = 39
            if (r10 != r4) goto L_0x010c
            r13._inputPtr = r9
            com.fasterxml.jackson.core.util.TextBuffer r0 = r13._textBuffer
            r0.setCurrentLength(r3)
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_STRING
            com.fasterxml.jackson.core.JsonToken r0 = r13._valueComplete(r0)
            return r0
        L_0x010c:
            int r4 = r3 + 1
            char r10 = (char) r10
            r2[r3] = r10
            r3 = r4
            r4 = r9
            goto L_0x003e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._finishAposString():com.fasterxml.jackson.core.JsonToken");
    }

    private final JsonToken _finishBOM(int i2) {
        Integer valueOf;
        String str;
        while (true) {
            int i3 = this._inputPtr;
            if (i3 < this._inputEnd) {
                byte[] bArr = this._inputBuffer;
                this._inputPtr = i3 + 1;
                byte b3 = bArr[i3] & UnsignedBytes.MAX_VALUE;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            this._currInputProcessed -= 3;
                            return _startDocument(b3);
                        }
                    } else if (b3 != 191) {
                        valueOf = Integer.valueOf(b3);
                        str = "Unexpected byte 0x%02x following 0xEF 0xBB; should get 0xBF as third byte of UTF-8 BOM";
                    }
                    i2++;
                } else if (b3 != 187) {
                    valueOf = Integer.valueOf(b3);
                    str = "Unexpected byte 0x%02x following 0xEF; should get 0xBB as second byte UTF-8 BOM";
                } else {
                    i2++;
                }
                _reportError(str, valueOf);
                i2++;
            } else {
                this._pending32 = i2;
                this._minorState = 1;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
        }
    }

    private final JsonToken _finishCComment(int i2, boolean z2) {
        while (true) {
            int i3 = this._inputPtr;
            if (i3 >= this._inputEnd) {
                this._minorState = z2 ? 52 : 53;
                this._pending32 = i2;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            int i4 = i3 + 1;
            this._inputPtr = i4;
            byte b3 = bArr[i3] & UnsignedBytes.MAX_VALUE;
            if (b3 < 32) {
                if (b3 == 10) {
                    this._currInputRow++;
                } else if (b3 == 13) {
                    this._currInputRowAlt++;
                } else if (b3 != 9) {
                    _throwInvalidSpace(b3);
                }
                this._currInputRowStart = i4;
            } else if (b3 == 42) {
                z2 = true;
            } else if (b3 == 47 && z2) {
                return _startAfterComment(i2);
            }
            z2 = false;
        }
    }

    private final JsonToken _finishCppComment(int i2) {
        int i3;
        while (true) {
            int i4 = this._inputPtr;
            if (i4 >= this._inputEnd) {
                this._minorState = 54;
                this._pending32 = i2;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            i3 = i4 + 1;
            this._inputPtr = i3;
            byte b3 = bArr[i4] & UnsignedBytes.MAX_VALUE;
            if (b3 < 32) {
                if (b3 == 10) {
                    this._currInputRow++;
                    break;
                } else if (b3 == 13) {
                    this._currInputRowAlt++;
                    break;
                } else if (b3 != 9) {
                    _throwInvalidSpace(b3);
                }
            }
        }
        this._currInputRowStart = i3;
        return _startAfterComment(i2);
    }

    private final JsonToken _finishHashComment(int i2) {
        int i3;
        if (!JsonParser.Feature.ALLOW_YAML_COMMENTS.enabledIn(this._features)) {
            _reportUnexpectedChar(35, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_YAML_COMMENTS' not enabled for parser)");
        }
        while (true) {
            int i4 = this._inputPtr;
            if (i4 >= this._inputEnd) {
                this._minorState = 55;
                this._pending32 = i2;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            i3 = i4 + 1;
            this._inputPtr = i3;
            byte b3 = bArr[i4] & UnsignedBytes.MAX_VALUE;
            if (b3 < 32) {
                if (b3 == 10) {
                    this._currInputRow++;
                    break;
                } else if (b3 == 13) {
                    this._currInputRowAlt++;
                    break;
                } else if (b3 != 9) {
                    _throwInvalidSpace(b3);
                }
            }
        }
        this._currInputRowStart = i3;
        return _startAfterComment(i2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r8v0 */
    /* JADX WARNING: type inference failed for: r8v1, types: [int] */
    /* JADX WARNING: type inference failed for: r8v2 */
    /* JADX WARNING: type inference failed for: r8v4 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.fasterxml.jackson.core.JsonToken _finishRegularString() {
        /*
            r12 = this;
            int[] r0 = _icUTF8
            byte[] r1 = r12._inputBuffer
            com.fasterxml.jackson.core.util.TextBuffer r2 = r12._textBuffer
            char[] r2 = r2.getBufferWithoutReset()
            com.fasterxml.jackson.core.util.TextBuffer r3 = r12._textBuffer
            int r3 = r3.getCurrentSegmentSize()
            int r4 = r12._inputPtr
            int r5 = r12._inputEnd
            int r5 = r5 + -5
        L_0x0016:
            int r6 = r12._inputEnd
            r7 = 40
            if (r4 < r6) goto L_0x002a
            r12._inputPtr = r4
            r12._minorState = r7
            com.fasterxml.jackson.core.util.TextBuffer r0 = r12._textBuffer
            r0.setCurrentLength(r3)
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r12._currToken = r0
            return r0
        L_0x002a:
            int r6 = r2.length
            r8 = 0
            if (r3 < r6) goto L_0x0035
            com.fasterxml.jackson.core.util.TextBuffer r2 = r12._textBuffer
            char[] r2 = r2.finishCurrentSegment()
            r3 = r8
        L_0x0035:
            int r6 = r12._inputEnd
            int r9 = r2.length
            int r9 = r9 - r3
            int r9 = r9 + r4
            int r6 = java.lang.Math.min(r6, r9)
        L_0x003e:
            if (r4 >= r6) goto L_0x0016
            int r9 = r4 + 1
            byte r10 = r1[r4]
            r10 = r10 & 255(0xff, float:3.57E-43)
            r11 = r0[r10]
            if (r11 == 0) goto L_0x0108
            r6 = 34
            if (r10 != r6) goto L_0x005c
            r12._inputPtr = r9
            com.fasterxml.jackson.core.util.TextBuffer r0 = r12._textBuffer
            r0.setCurrentLength(r3)
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_STRING
            com.fasterxml.jackson.core.JsonToken r0 = r12._valueComplete(r0)
            return r0
        L_0x005c:
            r6 = 1
            if (r9 < r5) goto L_0x0089
            r12._inputPtr = r9
            com.fasterxml.jackson.core.util.TextBuffer r2 = r12._textBuffer
            r2.setCurrentLength(r3)
            r2 = r0[r10]
            int r3 = r12._inputEnd
            if (r9 >= r3) goto L_0x006d
            r8 = r6
        L_0x006d:
            boolean r2 = r12._decodeSplitMultiByte(r10, r2, r8)
            if (r2 != 0) goto L_0x007a
            r12._minorStateAfterSplit = r7
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r12._currToken = r0
            return r0
        L_0x007a:
            com.fasterxml.jackson.core.util.TextBuffer r2 = r12._textBuffer
            char[] r2 = r2.getBufferWithoutReset()
            com.fasterxml.jackson.core.util.TextBuffer r3 = r12._textBuffer
            int r3 = r3.getCurrentSegmentSize()
            int r4 = r12._inputPtr
            goto L_0x0016
        L_0x0089:
            if (r11 == r6) goto L_0x00ee
            r6 = 2
            if (r11 == r6) goto L_0x00e3
            r6 = 3
            if (r11 == r6) goto L_0x00d4
            r6 = 4
            if (r11 == r6) goto L_0x00a3
            r4 = 32
            if (r10 >= r4) goto L_0x009e
            java.lang.String r4 = "string value"
            r12._throwUnquotedSpace(r10, r4)
            goto L_0x00a1
        L_0x009e:
            r12._reportInvalidChar(r10)
        L_0x00a1:
            r4 = r9
            goto L_0x00f6
        L_0x00a3:
            byte[] r6 = r12._inputBuffer
            int r7 = r4 + 2
            byte r9 = r6[r9]
            int r11 = r4 + 3
            byte r7 = r6[r7]
            int r4 = r4 + 4
            byte r6 = r6[r11]
            int r6 = r12._decodeUTF8_4(r10, r9, r7, r6)
            int r7 = r3 + 1
            int r9 = r6 >> 10
            r10 = 55296(0xd800, float:7.7486E-41)
            r9 = r9 | r10
            char r9 = (char) r9
            r2[r3] = r9
            int r3 = r2.length
            if (r7 < r3) goto L_0x00cb
            com.fasterxml.jackson.core.util.TextBuffer r2 = r12._textBuffer
            char[] r2 = r2.finishCurrentSegment()
            r3 = r8
            goto L_0x00cc
        L_0x00cb:
            r3 = r7
        L_0x00cc:
            r6 = r6 & 1023(0x3ff, float:1.434E-42)
            r7 = 56320(0xdc00, float:7.8921E-41)
            r10 = r6 | r7
            goto L_0x00f6
        L_0x00d4:
            byte[] r6 = r12._inputBuffer
            int r7 = r4 + 2
            byte r9 = r6[r9]
            int r4 = r4 + 3
            byte r6 = r6[r7]
            int r10 = r12._decodeUTF8_3(r10, r9, r6)
            goto L_0x00f6
        L_0x00e3:
            byte[] r6 = r12._inputBuffer
            int r4 = r4 + 2
            byte r6 = r6[r9]
            int r10 = r12._decodeUTF8_2(r10, r6)
            goto L_0x00f6
        L_0x00ee:
            r12._inputPtr = r9
            int r10 = r12._decodeFastCharEscape()
            int r4 = r12._inputPtr
        L_0x00f6:
            int r6 = r2.length
            if (r3 < r6) goto L_0x0100
            com.fasterxml.jackson.core.util.TextBuffer r2 = r12._textBuffer
            char[] r2 = r2.finishCurrentSegment()
            goto L_0x0101
        L_0x0100:
            r8 = r3
        L_0x0101:
            int r3 = r8 + 1
            char r6 = (char) r10
            r2[r8] = r6
            goto L_0x0016
        L_0x0108:
            int r4 = r3 + 1
            char r10 = (char) r10
            r2[r3] = r10
            r3 = r4
            r4 = r9
            goto L_0x003e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._finishRegularString():com.fasterxml.jackson.core.JsonToken");
    }

    private JsonToken _finishUnquotedName(int i2, int i3, int i4) {
        int[] iArr = this._quadBuffer;
        int[] inputCodeUtf8JsNames = CharTypes.getInputCodeUtf8JsNames();
        while (true) {
            int i5 = this._inputPtr;
            if (i5 >= this._inputEnd) {
                this._quadLength = i2;
                this._pending32 = i3;
                this._pendingBytes = i4;
                this._minorState = 10;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte b3 = this._inputBuffer[i5] & UnsignedBytes.MAX_VALUE;
            if (inputCodeUtf8JsNames[b3] != 0) {
                if (i4 > 0) {
                    if (i2 >= iArr.length) {
                        iArr = ParserBase.growArrayBy(iArr, iArr.length);
                        this._quadBuffer = iArr;
                    }
                    iArr[i2] = i3;
                    i2++;
                }
                String findName = this._symbols.findName(iArr, i2);
                if (findName == null) {
                    findName = _addName(iArr, i2, i4);
                }
                return _fieldComplete(findName);
            }
            this._inputPtr = i5 + 1;
            if (i4 < 4) {
                i4++;
                i3 = (i3 << 8) | b3;
            } else {
                if (i2 >= iArr.length) {
                    iArr = ParserBase.growArrayBy(iArr, iArr.length);
                    this._quadBuffer = iArr;
                }
                iArr[i2] = i3;
                i3 = b3;
                i4 = 1;
                i2++;
            }
        }
    }

    private JsonToken _handleOddName(int i2) {
        if (i2 != 35) {
            if (i2 != 39) {
                if (i2 == 47) {
                    return _startSlashComment(4);
                }
                if (i2 == 93) {
                    return _closeArrayScope();
                }
            } else if (isEnabled(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
                return _finishAposName(0, 0, 0);
            }
        } else if (JsonParser.Feature.ALLOW_YAML_COMMENTS.enabledIn(this._features)) {
            return _finishHashComment(4);
        }
        if (!isEnabled(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES)) {
            _reportUnexpectedChar((char) i2, "was expecting double-quote to start field name");
        }
        if (CharTypes.getInputCodeUtf8JsNames()[i2] != 0) {
            _reportUnexpectedChar(i2, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        return _finishUnquotedName(0, i2, 1);
    }

    private final JsonToken _parseEscapedName(int i2, int i3, int i4) {
        int i5;
        int[] iArr = this._quadBuffer;
        int[] iArr2 = _icLatin1;
        while (true) {
            int i6 = this._inputPtr;
            if (i6 >= this._inputEnd) {
                this._quadLength = i2;
                this._pending32 = i3;
                this._pendingBytes = i4;
                this._minorState = 7;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i6 + 1;
            int i7 = bArr[i6] & UnsignedBytes.MAX_VALUE;
            if (iArr2[i7] == 0) {
                if (i4 >= 4) {
                    if (i2 >= iArr.length) {
                        int[] growArrayBy = ParserBase.growArrayBy(iArr, iArr.length);
                        this._quadBuffer = growArrayBy;
                        iArr = growArrayBy;
                    }
                    i5 = i2 + 1;
                    iArr[i2] = i3;
                    i2 = i5;
                    i3 = i7;
                    i4 = 1;
                }
            } else if (i7 == 34) {
                if (i4 > 0) {
                    if (i2 >= iArr.length) {
                        iArr = ParserBase.growArrayBy(iArr, iArr.length);
                        this._quadBuffer = iArr;
                    }
                    iArr[i2] = NonBlockingJsonParserBase._padLastQuad(i3, i4);
                    i2++;
                } else if (i2 == 0) {
                    return _fieldComplete("");
                }
                String findName = this._symbols.findName(iArr, i2);
                if (findName == null) {
                    findName = _addName(iArr, i2, i4);
                }
                return _fieldComplete(findName);
            } else {
                if (i7 != 92) {
                    _throwUnquotedSpace(i7, "name");
                } else {
                    i7 = _decodeCharEscape();
                    if (i7 < 0) {
                        this._minorState = 8;
                        this._minorStateAfterSplit = 7;
                        this._quadLength = i2;
                        this._pending32 = i3;
                        this._pendingBytes = i4;
                        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                        this._currToken = jsonToken2;
                        return jsonToken2;
                    }
                }
                if (i2 >= iArr.length) {
                    iArr = ParserBase.growArrayBy(iArr, iArr.length);
                    this._quadBuffer = iArr;
                }
                if (i7 > 127) {
                    int i8 = 0;
                    if (i4 >= 4) {
                        iArr[i2] = i3;
                        i2++;
                        i3 = 0;
                        i4 = 0;
                    }
                    int i9 = i3 << 8;
                    if (i7 < 2048) {
                        r10 = i9 | (i7 >> 6) | 192;
                        r11 = i4 + 1;
                    } else {
                        int i10 = i9 | (i7 >> 12) | 224;
                        int i11 = i4 + 1;
                        if (i11 >= 4) {
                            iArr[i2] = i10;
                            i2++;
                            i11 = 0;
                        } else {
                            i8 = i10;
                        }
                        r10 = (i8 << 8) | ((i7 >> 6) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN;
                        r11 = i11 + 1;
                    }
                    i7 = (i7 & 63) | UserVerificationMethods.USER_VERIFY_PATTERN;
                }
                if (i4 >= 4) {
                    i5 = i2 + 1;
                    iArr[i2] = i3;
                    i2 = i5;
                    i3 = i7;
                    i4 = 1;
                }
            }
            i4++;
            i3 = (i3 << 8) | i7;
        }
    }

    private final String _parseMediumName(int i2, int i3) {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i4 = i2 + 1;
        byte b3 = bArr[i2] & UnsignedBytes.MAX_VALUE;
        if (iArr[b3] == 0) {
            byte b4 = (i3 << 8) | b3;
            int i5 = i2 + 2;
            byte b5 = bArr[i4] & UnsignedBytes.MAX_VALUE;
            if (iArr[b5] == 0) {
                byte b6 = (b4 << 8) | b5;
                int i6 = i2 + 3;
                byte b7 = bArr[i5] & UnsignedBytes.MAX_VALUE;
                if (iArr[b7] == 0) {
                    byte b8 = (b6 << 8) | b7;
                    int i7 = i2 + 4;
                    byte b9 = bArr[i6] & UnsignedBytes.MAX_VALUE;
                    if (iArr[b9] == 0) {
                        return _parseMediumName2(i7, b9, b8);
                    }
                    if (b9 != 34) {
                        return null;
                    }
                    this._inputPtr = i7;
                    return _findName(this._quad1, b8, 4);
                } else if (b7 != 34) {
                    return null;
                } else {
                    this._inputPtr = i6;
                    return _findName(this._quad1, b6, 3);
                }
            } else if (b5 != 34) {
                return null;
            } else {
                this._inputPtr = i5;
                return _findName(this._quad1, b4, 2);
            }
        } else if (b3 != 34) {
            return null;
        } else {
            this._inputPtr = i4;
            return _findName(this._quad1, i3, 1);
        }
    }

    private final String _parseMediumName2(int i2, int i3, int i4) {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i5 = i2 + 1;
        byte b3 = bArr[i2] & UnsignedBytes.MAX_VALUE;
        if (iArr[b3] == 0) {
            byte b4 = (i3 << 8) | b3;
            int i6 = i2 + 2;
            byte b5 = bArr[i5] & UnsignedBytes.MAX_VALUE;
            if (iArr[b5] == 0) {
                byte b6 = (b4 << 8) | b5;
                int i7 = i2 + 3;
                byte b7 = bArr[i6] & UnsignedBytes.MAX_VALUE;
                if (iArr[b7] == 0) {
                    byte b8 = (b6 << 8) | b7;
                    int i8 = i2 + 4;
                    if ((bArr[i7] & UnsignedBytes.MAX_VALUE) != 34) {
                        return null;
                    }
                    this._inputPtr = i8;
                    return _findName(this._quad1, i4, b8, 4);
                } else if (b7 != 34) {
                    return null;
                } else {
                    this._inputPtr = i7;
                    return _findName(this._quad1, i4, b6, 3);
                }
            } else if (b5 != 34) {
                return null;
            } else {
                this._inputPtr = i6;
                return _findName(this._quad1, i4, b4, 2);
            }
        } else if (b3 != 34) {
            return null;
        } else {
            this._inputPtr = i5;
            return _findName(this._quad1, i4, i3, 1);
        }
    }

    private final int _skipWS(int i2) {
        do {
            if (i2 != 32) {
                if (i2 == 10) {
                    this._currInputRow++;
                } else if (i2 == 13) {
                    this._currInputRowAlt++;
                } else if (i2 != 9) {
                    _throwInvalidSpace(i2);
                }
                this._currInputRowStart = this._inputPtr;
            }
            int i3 = this._inputPtr;
            if (i3 >= this._inputEnd) {
                this._currToken = JsonToken.NOT_AVAILABLE;
                return 0;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i3 + 1;
            i2 = bArr[i3] & UnsignedBytes.MAX_VALUE;
        } while (i2 <= 32);
        return i2;
    }

    private final JsonToken _startAfterComment(int i2) {
        int i3 = this._inputPtr;
        if (i3 >= this._inputEnd) {
            this._minorState = i2;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i3 + 1;
        byte b3 = bArr[i3] & UnsignedBytes.MAX_VALUE;
        if (i2 == 4) {
            return _startFieldName(b3);
        }
        if (i2 == 5) {
            return _startFieldNameAfterComma(b3);
        }
        switch (i2) {
            case 12:
                return _startValue(b3);
            case 13:
                return _startValueExpectComma(b3);
            case 14:
                return _startValueExpectColon(b3);
            case 15:
                return _startValueAfterComma(b3);
            default:
                VersionUtil.throwInternal();
                return null;
        }
    }

    private final JsonToken _startDocument(int i2) {
        byte b3 = i2 & UnsignedBytes.MAX_VALUE;
        if (b3 == 239 && this._minorState != 1) {
            return _finishBOM(1);
        }
        while (b3 <= 32) {
            if (b3 != 32) {
                if (b3 == 10) {
                    this._currInputRow++;
                } else if (b3 == 13) {
                    this._currInputRowAlt++;
                } else if (b3 != 9) {
                    _throwInvalidSpace(b3);
                }
                this._currInputRowStart = this._inputPtr;
            }
            int i3 = this._inputPtr;
            if (i3 >= this._inputEnd) {
                this._minorState = 3;
                if (this._closed) {
                    return null;
                }
                return this._endOfInput ? _eofAsNextToken() : JsonToken.NOT_AVAILABLE;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i3 + 1;
            b3 = bArr[i3] & UnsignedBytes.MAX_VALUE;
        }
        return _startValue(b3);
    }

    private final JsonToken _startFieldName(int i2) {
        String _fastParseName;
        if (i2 > 32 || (i2 = _skipWS(i2)) > 0) {
            _updateTokenLocation();
            return i2 != 34 ? i2 == 125 ? _closeObjectScope() : _handleOddName(i2) : (this._inputPtr + 13 > this._inputEnd || (_fastParseName = _fastParseName()) == null) ? _parseEscapedName(0, 0, 0) : _fieldComplete(_fastParseName);
        }
        this._minorState = 4;
        return this._currToken;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.fasterxml.jackson.core.JsonToken _startFieldNameAfterComma(int r5) {
        /*
            r4 = this;
            r0 = 5
            r1 = 32
            if (r5 > r1) goto L_0x0010
            int r5 = r4._skipWS(r5)
            if (r5 > 0) goto L_0x0010
            r4._minorState = r0
            com.fasterxml.jackson.core.JsonToken r5 = r4._currToken
            return r5
        L_0x0010:
            r2 = 44
            r3 = 125(0x7d, float:1.75E-43)
            if (r5 == r2) goto L_0x004b
            if (r5 != r3) goto L_0x001d
            com.fasterxml.jackson.core.JsonToken r5 = r4._closeObjectScope()
            return r5
        L_0x001d:
            r2 = 35
            if (r5 != r2) goto L_0x0026
            com.fasterxml.jackson.core.JsonToken r5 = r4._finishHashComment(r0)
            return r5
        L_0x0026:
            r2 = 47
            if (r5 != r2) goto L_0x002f
            com.fasterxml.jackson.core.JsonToken r5 = r4._startSlashComment(r0)
            return r5
        L_0x002f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "was expecting comma to separate "
            r0.<init>(r2)
            com.fasterxml.jackson.core.json.JsonReadContext r2 = r4._parsingContext
            java.lang.String r2 = r2.typeDesc()
            r0.append(r2)
            java.lang.String r2 = " entries"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r4._reportUnexpectedChar(r5, r0)
        L_0x004b:
            int r5 = r4._inputPtr
            int r0 = r4._inputEnd
            r2 = 4
            if (r5 < r0) goto L_0x0059
            r4._minorState = r2
            com.fasterxml.jackson.core.JsonToken r5 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r4._currToken = r5
            return r5
        L_0x0059:
            byte[] r0 = r4._inputBuffer
            byte r0 = r0[r5]
            int r5 = r5 + 1
            r4._inputPtr = r5
            if (r0 > r1) goto L_0x006e
            int r0 = r4._skipWS(r0)
            if (r0 > 0) goto L_0x006e
            r4._minorState = r2
            com.fasterxml.jackson.core.JsonToken r5 = r4._currToken
            return r5
        L_0x006e:
            r4._updateTokenLocation()
            r5 = 34
            if (r0 == r5) goto L_0x008b
            if (r0 != r3) goto L_0x0086
            com.fasterxml.jackson.core.JsonParser$Feature r5 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_TRAILING_COMMA
            int r1 = r4._features
            boolean r5 = r5.enabledIn(r1)
            if (r5 == 0) goto L_0x0086
            com.fasterxml.jackson.core.JsonToken r5 = r4._closeObjectScope()
            return r5
        L_0x0086:
            com.fasterxml.jackson.core.JsonToken r5 = r4._handleOddName(r0)
            return r5
        L_0x008b:
            int r5 = r4._inputPtr
            int r5 = r5 + 13
            int r0 = r4._inputEnd
            if (r5 > r0) goto L_0x009e
            java.lang.String r5 = r4._fastParseName()
            if (r5 == 0) goto L_0x009e
            com.fasterxml.jackson.core.JsonToken r5 = r4._fieldComplete(r5)
            return r5
        L_0x009e:
            r5 = 0
            com.fasterxml.jackson.core.JsonToken r5 = r4._parseEscapedName(r5, r5, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._startFieldNameAfterComma(int):com.fasterxml.jackson.core.JsonToken");
    }

    private final JsonToken _startSlashComment(int i2) {
        if (!JsonParser.Feature.ALLOW_COMMENTS.enabledIn(this._features)) {
            _reportUnexpectedChar(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        int i3 = this._inputPtr;
        if (i3 >= this._inputEnd) {
            this._pending32 = i2;
            this._minorState = 51;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this._inputBuffer;
        this._inputPtr = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 == 42) {
            return _finishCComment(i2, false);
        }
        if (b3 == 47) {
            return _finishCppComment(i2);
        }
        _reportUnexpectedChar(b3 & UnsignedBytes.MAX_VALUE, "was expecting either '*' or '/' for a comment");
        return null;
    }

    private final JsonToken _startValue(int i2) {
        if (i2 > 32 || (i2 = _skipWS(i2)) > 0) {
            _updateTokenLocation();
            if (i2 == 34) {
                return _startString();
            }
            if (i2 == 35) {
                return _finishHashComment(12);
            }
            if (i2 == 45) {
                return _startNegativeNumber();
            }
            if (i2 == 91) {
                return _startArrayScope();
            }
            if (i2 == 93) {
                return _closeArrayScope();
            }
            if (i2 == 102) {
                return _startFalseToken();
            }
            if (i2 == 110) {
                return _startNullToken();
            }
            if (i2 == 116) {
                return _startTrueToken();
            }
            if (i2 == 123) {
                return _startObjectScope();
            }
            if (i2 == 125) {
                return _closeObjectScope();
            }
            switch (i2) {
                case 47:
                    return _startSlashComment(12);
                case 48:
                    return _startNumberLeadingZero();
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    return _startPositiveNumber(i2);
                default:
                    return _startUnexpectedValue(false, i2);
            }
        } else {
            this._minorState = 12;
            return this._currToken;
        }
    }

    private final JsonToken _startValueAfterComma(int i2) {
        if (i2 > 32 || (i2 = _skipWS(i2)) > 0) {
            _updateTokenLocation();
            if (i2 == 34) {
                return _startString();
            }
            if (i2 == 35) {
                return _finishHashComment(15);
            }
            if (i2 == 45) {
                return _startNegativeNumber();
            }
            if (i2 == 91) {
                return _startArrayScope();
            }
            if (i2 != 93) {
                if (i2 == 102) {
                    return _startFalseToken();
                }
                if (i2 == 110) {
                    return _startNullToken();
                }
                if (i2 == 116) {
                    return _startTrueToken();
                }
                if (i2 == 123) {
                    return _startObjectScope();
                }
                if (i2 != 125) {
                    switch (i2) {
                        case 47:
                            return _startSlashComment(15);
                        case 48:
                            return _startNumberLeadingZero();
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                            return _startPositiveNumber(i2);
                    }
                } else if (isEnabled(JsonParser.Feature.ALLOW_TRAILING_COMMA)) {
                    return _closeObjectScope();
                }
            } else if (isEnabled(JsonParser.Feature.ALLOW_TRAILING_COMMA)) {
                return _closeArrayScope();
            }
            return _startUnexpectedValue(true, i2);
        }
        this._minorState = 15;
        return this._currToken;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.fasterxml.jackson.core.JsonToken _startValueExpectColon(int r5) {
        /*
            r4 = this;
            r0 = 14
            r1 = 32
            if (r5 > r1) goto L_0x0011
            int r5 = r4._skipWS(r5)
            if (r5 > 0) goto L_0x0011
            r4._minorState = r0
            com.fasterxml.jackson.core.JsonToken r5 = r4._currToken
            return r5
        L_0x0011:
            r2 = 58
            r3 = 35
            if (r5 == r2) goto L_0x002c
            r2 = 47
            if (r5 != r2) goto L_0x0020
            com.fasterxml.jackson.core.JsonToken r5 = r4._startSlashComment(r0)
            return r5
        L_0x0020:
            if (r5 != r3) goto L_0x0027
            com.fasterxml.jackson.core.JsonToken r5 = r4._finishHashComment(r0)
            return r5
        L_0x0027:
            java.lang.String r0 = "was expecting a colon to separate field name and value"
            r4._reportUnexpectedChar(r5, r0)
        L_0x002c:
            int r5 = r4._inputPtr
            int r0 = r4._inputEnd
            r2 = 12
            if (r5 < r0) goto L_0x003b
            r4._minorState = r2
            com.fasterxml.jackson.core.JsonToken r5 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r4._currToken = r5
            return r5
        L_0x003b:
            byte[] r0 = r4._inputBuffer
            byte r0 = r0[r5]
            int r5 = r5 + 1
            r4._inputPtr = r5
            if (r0 > r1) goto L_0x0050
            int r0 = r4._skipWS(r0)
            if (r0 > 0) goto L_0x0050
            r4._minorState = r2
            com.fasterxml.jackson.core.JsonToken r5 = r4._currToken
            return r5
        L_0x0050:
            r4._updateTokenLocation()
            r5 = 34
            if (r0 != r5) goto L_0x005c
            com.fasterxml.jackson.core.JsonToken r5 = r4._startString()
            return r5
        L_0x005c:
            if (r0 == r3) goto L_0x00ac
            r5 = 45
            if (r0 == r5) goto L_0x00a7
            r5 = 91
            if (r0 == r5) goto L_0x00a2
            r5 = 102(0x66, float:1.43E-43)
            if (r0 == r5) goto L_0x009d
            r5 = 110(0x6e, float:1.54E-43)
            if (r0 == r5) goto L_0x0098
            r5 = 116(0x74, float:1.63E-43)
            if (r0 == r5) goto L_0x0093
            r5 = 123(0x7b, float:1.72E-43)
            if (r0 == r5) goto L_0x008e
            switch(r0) {
                case 47: goto L_0x0089;
                case 48: goto L_0x0084;
                case 49: goto L_0x007f;
                case 50: goto L_0x007f;
                case 51: goto L_0x007f;
                case 52: goto L_0x007f;
                case 53: goto L_0x007f;
                case 54: goto L_0x007f;
                case 55: goto L_0x007f;
                case 56: goto L_0x007f;
                case 57: goto L_0x007f;
                default: goto L_0x0079;
            }
        L_0x0079:
            r5 = 0
            com.fasterxml.jackson.core.JsonToken r5 = r4._startUnexpectedValue(r5, r0)
            return r5
        L_0x007f:
            com.fasterxml.jackson.core.JsonToken r5 = r4._startPositiveNumber(r0)
            return r5
        L_0x0084:
            com.fasterxml.jackson.core.JsonToken r5 = r4._startNumberLeadingZero()
            return r5
        L_0x0089:
            com.fasterxml.jackson.core.JsonToken r5 = r4._startSlashComment(r2)
            return r5
        L_0x008e:
            com.fasterxml.jackson.core.JsonToken r5 = r4._startObjectScope()
            return r5
        L_0x0093:
            com.fasterxml.jackson.core.JsonToken r5 = r4._startTrueToken()
            return r5
        L_0x0098:
            com.fasterxml.jackson.core.JsonToken r5 = r4._startNullToken()
            return r5
        L_0x009d:
            com.fasterxml.jackson.core.JsonToken r5 = r4._startFalseToken()
            return r5
        L_0x00a2:
            com.fasterxml.jackson.core.JsonToken r5 = r4._startArrayScope()
            return r5
        L_0x00a7:
            com.fasterxml.jackson.core.JsonToken r5 = r4._startNegativeNumber()
            return r5
        L_0x00ac:
            com.fasterxml.jackson.core.JsonToken r5 = r4._finishHashComment(r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._startValueExpectColon(int):com.fasterxml.jackson.core.JsonToken");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.fasterxml.jackson.core.JsonToken _startValueExpectComma(int r8) {
        /*
            r7 = this;
            r0 = 13
            r1 = 32
            if (r8 > r1) goto L_0x0011
            int r8 = r7._skipWS(r8)
            if (r8 > 0) goto L_0x0011
            r7._minorState = r0
            com.fasterxml.jackson.core.JsonToken r8 = r7._currToken
            return r8
        L_0x0011:
            r2 = 44
            r3 = 35
            r4 = 125(0x7d, float:1.75E-43)
            r5 = 93
            if (r8 == r2) goto L_0x0055
            if (r8 != r5) goto L_0x0022
            com.fasterxml.jackson.core.JsonToken r8 = r7._closeArrayScope()
            return r8
        L_0x0022:
            if (r8 != r4) goto L_0x0029
            com.fasterxml.jackson.core.JsonToken r8 = r7._closeObjectScope()
            return r8
        L_0x0029:
            r2 = 47
            if (r8 != r2) goto L_0x0032
            com.fasterxml.jackson.core.JsonToken r8 = r7._startSlashComment(r0)
            return r8
        L_0x0032:
            if (r8 != r3) goto L_0x0039
            com.fasterxml.jackson.core.JsonToken r8 = r7._finishHashComment(r0)
            return r8
        L_0x0039:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "was expecting comma to separate "
            r0.<init>(r2)
            com.fasterxml.jackson.core.json.JsonReadContext r2 = r7._parsingContext
            java.lang.String r2 = r2.typeDesc()
            r0.append(r2)
            java.lang.String r2 = " entries"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r7._reportUnexpectedChar(r8, r0)
        L_0x0055:
            int r8 = r7._inputPtr
            int r0 = r7._inputEnd
            r2 = 15
            if (r8 < r0) goto L_0x0064
            r7._minorState = r2
            com.fasterxml.jackson.core.JsonToken r8 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r7._currToken = r8
            return r8
        L_0x0064:
            byte[] r0 = r7._inputBuffer
            byte r0 = r0[r8]
            r6 = 1
            int r8 = r8 + r6
            r7._inputPtr = r8
            if (r0 > r1) goto L_0x0079
            int r0 = r7._skipWS(r0)
            if (r0 > 0) goto L_0x0079
            r7._minorState = r2
            com.fasterxml.jackson.core.JsonToken r8 = r7._currToken
            return r8
        L_0x0079:
            r7._updateTokenLocation()
            r8 = 34
            if (r0 != r8) goto L_0x0085
            com.fasterxml.jackson.core.JsonToken r8 = r7._startString()
            return r8
        L_0x0085:
            if (r0 == r3) goto L_0x00f3
            r8 = 45
            if (r0 == r8) goto L_0x00ee
            r8 = 91
            if (r0 == r8) goto L_0x00e9
            if (r0 == r5) goto L_0x00d7
            r8 = 102(0x66, float:1.43E-43)
            if (r0 == r8) goto L_0x00d2
            r8 = 110(0x6e, float:1.54E-43)
            if (r0 == r8) goto L_0x00cd
            r8 = 116(0x74, float:1.63E-43)
            if (r0 == r8) goto L_0x00c8
            r8 = 123(0x7b, float:1.72E-43)
            if (r0 == r8) goto L_0x00c3
            if (r0 == r4) goto L_0x00b6
            switch(r0) {
                case 47: goto L_0x00b1;
                case 48: goto L_0x00ac;
                case 49: goto L_0x00a7;
                case 50: goto L_0x00a7;
                case 51: goto L_0x00a7;
                case 52: goto L_0x00a7;
                case 53: goto L_0x00a7;
                case 54: goto L_0x00a7;
                case 55: goto L_0x00a7;
                case 56: goto L_0x00a7;
                case 57: goto L_0x00a7;
                default: goto L_0x00a6;
            }
        L_0x00a6:
            goto L_0x00e4
        L_0x00a7:
            com.fasterxml.jackson.core.JsonToken r8 = r7._startPositiveNumber(r0)
            return r8
        L_0x00ac:
            com.fasterxml.jackson.core.JsonToken r8 = r7._startNumberLeadingZero()
            return r8
        L_0x00b1:
            com.fasterxml.jackson.core.JsonToken r8 = r7._startSlashComment(r2)
            return r8
        L_0x00b6:
            com.fasterxml.jackson.core.JsonParser$Feature r8 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_TRAILING_COMMA
            boolean r8 = r7.isEnabled(r8)
            if (r8 == 0) goto L_0x00e4
            com.fasterxml.jackson.core.JsonToken r8 = r7._closeObjectScope()
            return r8
        L_0x00c3:
            com.fasterxml.jackson.core.JsonToken r8 = r7._startObjectScope()
            return r8
        L_0x00c8:
            com.fasterxml.jackson.core.JsonToken r8 = r7._startTrueToken()
            return r8
        L_0x00cd:
            com.fasterxml.jackson.core.JsonToken r8 = r7._startNullToken()
            return r8
        L_0x00d2:
            com.fasterxml.jackson.core.JsonToken r8 = r7._startFalseToken()
            return r8
        L_0x00d7:
            com.fasterxml.jackson.core.JsonParser$Feature r8 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_TRAILING_COMMA
            boolean r8 = r7.isEnabled(r8)
            if (r8 == 0) goto L_0x00e4
            com.fasterxml.jackson.core.JsonToken r8 = r7._closeArrayScope()
            return r8
        L_0x00e4:
            com.fasterxml.jackson.core.JsonToken r8 = r7._startUnexpectedValue(r6, r0)
            return r8
        L_0x00e9:
            com.fasterxml.jackson.core.JsonToken r8 = r7._startArrayScope()
            return r8
        L_0x00ee:
            com.fasterxml.jackson.core.JsonToken r8 = r7._startNegativeNumber()
            return r8
        L_0x00f3:
            com.fasterxml.jackson.core.JsonToken r8 = r7._finishHashComment(r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._startValueExpectComma(int):com.fasterxml.jackson.core.JsonToken");
    }

    public char _decodeEscaped() {
        VersionUtil.throwInternal();
        return ' ';
    }

    public JsonToken _finishErrorToken() {
        do {
            int i2 = this._inputPtr;
            if (i2 < this._inputEnd) {
                byte[] bArr = this._inputBuffer;
                this._inputPtr = i2 + 1;
                char c3 = (char) bArr[i2];
                if (!Character.isJavaIdentifierPart(c3)) {
                    break;
                }
                this._textBuffer.append(c3);
            } else {
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
        } while (this._textBuffer.size() < 256);
        return _reportErrorToken(this._textBuffer.contentsAsString());
    }

    public JsonToken _finishErrorTokenWithEOF() {
        return _reportErrorToken(this._textBuffer.contentsAsString());
    }

    public final JsonToken _finishFieldWithEscape() {
        int i2;
        int i3;
        int _decodeSplitEscaped = _decodeSplitEscaped(this._quoted32, this._quotedDigits);
        if (_decodeSplitEscaped < 0) {
            this._minorState = 8;
            return JsonToken.NOT_AVAILABLE;
        }
        int i4 = this._quadLength;
        int[] iArr = this._quadBuffer;
        if (i4 >= iArr.length) {
            this._quadBuffer = ParserBase.growArrayBy(iArr, 32);
        }
        int i5 = this._pending32;
        int i6 = this._pendingBytes;
        int i7 = 1;
        if (_decodeSplitEscaped > 127) {
            int i8 = 0;
            if (i6 >= 4) {
                int[] iArr2 = this._quadBuffer;
                int i9 = this._quadLength;
                this._quadLength = i9 + 1;
                iArr2[i9] = i5;
                i5 = 0;
                i6 = 0;
            }
            int i10 = i5 << 8;
            if (_decodeSplitEscaped < 2048) {
                i3 = (_decodeSplitEscaped >> 6) | 192;
            } else {
                int i11 = i10 | (_decodeSplitEscaped >> 12) | 224;
                i2++;
                if (i2 >= 4) {
                    int[] iArr3 = this._quadBuffer;
                    int i12 = this._quadLength;
                    this._quadLength = i12 + 1;
                    iArr3[i12] = i11;
                    i2 = 0;
                } else {
                    i8 = i11;
                }
                i10 = i8 << 8;
                i3 = ((_decodeSplitEscaped >> 6) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN;
            }
            i5 = i10 | i3;
            i6 = i2 + 1;
            _decodeSplitEscaped = (_decodeSplitEscaped & 63) | UserVerificationMethods.USER_VERIFY_PATTERN;
        }
        if (i6 < 4) {
            i7 = 1 + i6;
            _decodeSplitEscaped |= i5 << 8;
        } else {
            int[] iArr4 = this._quadBuffer;
            int i13 = this._quadLength;
            this._quadLength = i13 + 1;
            iArr4[i13] = i5;
        }
        return this._minorStateAfterSplit == 9 ? _finishAposName(this._quadLength, _decodeSplitEscaped, i7) : _parseEscapedName(this._quadLength, _decodeSplitEscaped, i7);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, byte], vars: [r6v0 ?, r6v1 ?, r6v2 ?, r6v6 ?, r6v9 ?]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:102)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:78)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:69)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:32)
        */
    public com.fasterxml.jackson.core.JsonToken _finishFloatExponent(boolean r5, 
/*
Method generation error in method: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._finishFloatExponent(boolean, int):com.fasterxml.jackson.core.JsonToken, dex: classes.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v0 ?
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:157)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:129)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:313)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
    	at java.util.ArrayList.forEach(ArrayList.java:1259)
    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
    	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
    
*/

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.core.JsonToken _finishFloatFraction() {
        /*
            r6 = this;
            int r0 = r6._fractLength
            com.fasterxml.jackson.core.util.TextBuffer r1 = r6._textBuffer
            char[] r1 = r1.getBufferWithoutReset()
            com.fasterxml.jackson.core.util.TextBuffer r2 = r6._textBuffer
            int r2 = r2.getCurrentSegmentSize()
        L_0x000e:
            byte[] r3 = r6._inputBuffer
            int r4 = r6._inputPtr
            int r5 = r4 + 1
            r6._inputPtr = r5
            byte r3 = r3[r4]
            r4 = 48
            if (r3 < r4) goto L_0x0042
            r4 = 57
            if (r3 > r4) goto L_0x0042
            int r0 = r0 + 1
            int r4 = r1.length
            if (r2 < r4) goto L_0x002b
            com.fasterxml.jackson.core.util.TextBuffer r1 = r6._textBuffer
            char[] r1 = r1.expandCurrentSegment()
        L_0x002b:
            int r4 = r2 + 1
            char r3 = (char) r3
            r1[r2] = r3
            int r2 = r6._inputPtr
            int r3 = r6._inputEnd
            if (r2 < r3) goto L_0x0040
            com.fasterxml.jackson.core.util.TextBuffer r1 = r6._textBuffer
            r1.setCurrentLength(r4)
            r6._fractLength = r0
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            return r0
        L_0x0040:
            r2 = r4
            goto L_0x000e
        L_0x0042:
            if (r0 != 0) goto L_0x0049
            java.lang.String r1 = "Decimal point not followed by a digit"
            r6.reportUnexpectedNumberChar(r3, r1)
        L_0x0049:
            r6._fractLength = r0
            com.fasterxml.jackson.core.util.TextBuffer r0 = r6._textBuffer
            r0.setCurrentLength(r2)
            r0 = 101(0x65, float:1.42E-43)
            r1 = 0
            r4 = 1
            if (r3 == r0) goto L_0x006e
            r0 = 69
            if (r3 != r0) goto L_0x005b
            goto L_0x006e
        L_0x005b:
            int r0 = r6._inputPtr
            int r0 = r0 - r4
            r6._inputPtr = r0
            com.fasterxml.jackson.core.util.TextBuffer r0 = r6._textBuffer
            r0.setCurrentLength(r2)
            r6._expLength = r1
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT
            com.fasterxml.jackson.core.JsonToken r0 = r6._valueComplete(r0)
            return r0
        L_0x006e:
            com.fasterxml.jackson.core.util.TextBuffer r0 = r6._textBuffer
            char r2 = (char) r3
            r0.append(r2)
            r6._expLength = r1
            int r0 = r6._inputPtr
            int r1 = r6._inputEnd
            if (r0 < r1) goto L_0x0083
            r0 = 31
            r6._minorState = r0
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            return r0
        L_0x0083:
            r1 = 32
            r6._minorState = r1
            byte[] r1 = r6._inputBuffer
            int r2 = r0 + 1
            r6._inputPtr = r2
            byte r0 = r1[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            com.fasterxml.jackson.core.JsonToken r0 = r6._finishFloatExponent(r4, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._finishFloatFraction():com.fasterxml.jackson.core.JsonToken");
    }

    public JsonToken _finishKeywordToken(String str, int i2, JsonToken jsonToken) {
        int length = str.length();
        while (true) {
            int i3 = this._inputPtr;
            if (i3 >= this._inputEnd) {
                this._pending32 = i2;
                JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken2;
                return jsonToken2;
            }
            byte b3 = this._inputBuffer[i3];
            if (i2 == length) {
                if (b3 < 48 || b3 == 93 || b3 == 125) {
                    return _valueComplete(jsonToken);
                }
            } else if (b3 != str.charAt(i2)) {
                break;
            } else {
                i2++;
                this._inputPtr++;
            }
        }
        this._minorState = 50;
        this._textBuffer.resetWithCopy(str, 0, i2);
        return _finishErrorToken();
    }

    public JsonToken _finishKeywordTokenWithEOF(String str, int i2, JsonToken jsonToken) {
        if (i2 == str.length()) {
            this._currToken = jsonToken;
            return jsonToken;
        }
        this._textBuffer.resetWithCopy(str, 0, i2);
        return _finishErrorTokenWithEOF();
    }

    public JsonToken _finishNonStdToken(int i2, int i3) {
        String _nonStdToken = _nonStdToken(i2);
        int length = _nonStdToken.length();
        while (true) {
            int i4 = this._inputPtr;
            if (i4 >= this._inputEnd) {
                this._nonStdTokenType = i2;
                this._pending32 = i3;
                this._minorState = 19;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte b3 = this._inputBuffer[i4];
            if (i3 == length) {
                if (b3 < 48 || b3 == 93 || b3 == 125) {
                    return _valueNonStdNumberComplete(i2);
                }
            } else if (b3 != _nonStdToken.charAt(i3)) {
                break;
            } else {
                i3++;
                this._inputPtr++;
            }
        }
        this._minorState = 50;
        this._textBuffer.resetWithCopy(_nonStdToken, 0, i3);
        return _finishErrorToken();
    }

    public JsonToken _finishNonStdTokenWithEOF(int i2, int i3) {
        String _nonStdToken = _nonStdToken(i2);
        if (i3 == _nonStdToken.length()) {
            return _valueNonStdNumberComplete(i2);
        }
        this._textBuffer.resetWithCopy(_nonStdToken, 0, i3);
        return _finishErrorTokenWithEOF();
    }

    public JsonToken _finishNumberIntegralPart(char[] cArr, int i2) {
        int i3 = this._numberNegative ? -1 : 0;
        while (true) {
            int i4 = this._inputPtr;
            if (i4 >= this._inputEnd) {
                this._minorState = 26;
                this._textBuffer.setCurrentLength(i2);
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte b3 = this._inputBuffer[i4] & UnsignedBytes.MAX_VALUE;
            if (b3 < 48) {
                if (b3 == 46) {
                    this._intLength = i3 + i2;
                    this._inputPtr = i4 + 1;
                    return _startFloat(cArr, i2, b3);
                }
            } else if (b3 <= 57) {
                this._inputPtr = i4 + 1;
                if (i2 >= cArr.length) {
                    cArr = this._textBuffer.expandCurrentSegment();
                }
                cArr[i2] = (char) b3;
                i2++;
            } else if (b3 == 101 || b3 == 69) {
                this._intLength = i3 + i2;
                this._inputPtr = i4 + 1;
                return _startFloat(cArr, i2, b3);
            }
        }
        this._intLength = i3 + i2;
        this._textBuffer.setCurrentLength(i2);
        return _valueComplete(JsonToken.VALUE_NUMBER_INT);
    }

    public JsonToken _finishNumberLeadingNegZeroes() {
        byte b3;
        do {
            int i2 = this._inputPtr;
            if (i2 >= this._inputEnd) {
                this._minorState = 25;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i2 + 1;
            b3 = bArr[i2] & UnsignedBytes.MAX_VALUE;
            if (b3 < 48) {
                if (b3 == 46) {
                    char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                    emptyAndGetCurrentSegment[0] = '-';
                    emptyAndGetCurrentSegment[1] = '0';
                    this._intLength = 1;
                    return _startFloat(emptyAndGetCurrentSegment, 2, b3);
                }
            } else if (b3 > 57) {
                if (b3 == 101 || b3 == 69) {
                    char[] emptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
                    emptyAndGetCurrentSegment2[0] = '-';
                    emptyAndGetCurrentSegment2[1] = '0';
                    this._intLength = 1;
                    return _startFloat(emptyAndGetCurrentSegment2, 2, b3);
                } else if (!(b3 == 93 || b3 == 125)) {
                    reportUnexpectedNumberChar(b3, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                }
            } else if (!isEnabled(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS)) {
                reportInvalidNumber("Leading zeroes not allowed");
                continue;
            }
            this._inputPtr--;
            return _valueCompleteInt(0, "0");
        } while (b3 == 48);
        char[] emptyAndGetCurrentSegment3 = this._textBuffer.emptyAndGetCurrentSegment();
        emptyAndGetCurrentSegment3[0] = '-';
        emptyAndGetCurrentSegment3[1] = (char) b3;
        this._intLength = 1;
        return _finishNumberIntegralPart(emptyAndGetCurrentSegment3, 2);
    }

    public JsonToken _finishNumberLeadingZeroes() {
        byte b3;
        do {
            int i2 = this._inputPtr;
            if (i2 >= this._inputEnd) {
                this._minorState = 24;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this._currToken = jsonToken;
                return jsonToken;
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i2 + 1;
            b3 = bArr[i2] & UnsignedBytes.MAX_VALUE;
            if (b3 < 48) {
                if (b3 == 46) {
                    char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                    emptyAndGetCurrentSegment[0] = '0';
                    this._intLength = 1;
                    return _startFloat(emptyAndGetCurrentSegment, 1, b3);
                }
            } else if (b3 > 57) {
                if (b3 == 101 || b3 == 69) {
                    char[] emptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
                    emptyAndGetCurrentSegment2[0] = '0';
                    this._intLength = 1;
                    return _startFloat(emptyAndGetCurrentSegment2, 1, b3);
                } else if (!(b3 == 93 || b3 == 125)) {
                    reportUnexpectedNumberChar(b3, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                }
            } else if (!isEnabled(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS)) {
                reportInvalidNumber("Leading zeroes not allowed");
                continue;
            }
            this._inputPtr--;
            return _valueCompleteInt(0, "0");
        } while (b3 == 48);
        char[] emptyAndGetCurrentSegment3 = this._textBuffer.emptyAndGetCurrentSegment();
        emptyAndGetCurrentSegment3[0] = (char) b3;
        this._intLength = 1;
        return _finishNumberIntegralPart(emptyAndGetCurrentSegment3, 1);
    }

    public JsonToken _finishNumberMinus(int i2) {
        if (i2 > 48) {
            if (i2 > 57) {
                if (i2 == 73) {
                    return _finishNonStdToken(3, 2);
                }
            }
            char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
            emptyAndGetCurrentSegment[0] = '-';
            emptyAndGetCurrentSegment[1] = (char) i2;
            this._intLength = 1;
            return _finishNumberIntegralPart(emptyAndGetCurrentSegment, 2);
        } else if (i2 == 48) {
            return _finishNumberLeadingNegZeroes();
        }
        reportUnexpectedNumberChar(i2, "expected digit (0-9) to follow minus sign, for valid numeric value");
        char[] emptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
        emptyAndGetCurrentSegment2[0] = '-';
        emptyAndGetCurrentSegment2[1] = (char) i2;
        this._intLength = 1;
        return _finishNumberIntegralPart(emptyAndGetCurrentSegment2, 2);
    }

    public final JsonToken _finishToken() {
        int i2 = this._minorState;
        if (i2 == 1) {
            return _finishBOM(this._pending32);
        }
        if (i2 == 4) {
            byte[] bArr = this._inputBuffer;
            int i3 = this._inputPtr;
            this._inputPtr = i3 + 1;
            return _startFieldName(bArr[i3] & UnsignedBytes.MAX_VALUE);
        } else if (i2 != 5) {
            switch (i2) {
                case 7:
                    return _parseEscapedName(this._quadLength, this._pending32, this._pendingBytes);
                case 8:
                    return _finishFieldWithEscape();
                case 9:
                    return _finishAposName(this._quadLength, this._pending32, this._pendingBytes);
                case 10:
                    return _finishUnquotedName(this._quadLength, this._pending32, this._pendingBytes);
                default:
                    switch (i2) {
                        case 12:
                            byte[] bArr2 = this._inputBuffer;
                            int i4 = this._inputPtr;
                            this._inputPtr = i4 + 1;
                            return _startValue(bArr2[i4] & UnsignedBytes.MAX_VALUE);
                        case 13:
                            byte[] bArr3 = this._inputBuffer;
                            int i5 = this._inputPtr;
                            this._inputPtr = i5 + 1;
                            return _startValueExpectComma(bArr3[i5] & UnsignedBytes.MAX_VALUE);
                        case 14:
                            byte[] bArr4 = this._inputBuffer;
                            int i6 = this._inputPtr;
                            this._inputPtr = i6 + 1;
                            return _startValueExpectColon(bArr4[i6] & UnsignedBytes.MAX_VALUE);
                        case 15:
                            byte[] bArr5 = this._inputBuffer;
                            int i7 = this._inputPtr;
                            this._inputPtr = i7 + 1;
                            return _startValueAfterComma(bArr5[i7] & UnsignedBytes.MAX_VALUE);
                        case 16:
                            return _finishKeywordToken("null", this._pending32, JsonToken.VALUE_NULL);
                        case 17:
                            return _finishKeywordToken("true", this._pending32, JsonToken.VALUE_TRUE);
                        case 18:
                            return _finishKeywordToken("false", this._pending32, JsonToken.VALUE_FALSE);
                        case 19:
                            return _finishNonStdToken(this._nonStdTokenType, this._pending32);
                        default:
                            switch (i2) {
                                case 23:
                                    byte[] bArr6 = this._inputBuffer;
                                    int i8 = this._inputPtr;
                                    this._inputPtr = i8 + 1;
                                    return _finishNumberMinus(bArr6[i8] & UnsignedBytes.MAX_VALUE);
                                case 24:
                                    return _finishNumberLeadingZeroes();
                                case 25:
                                    return _finishNumberLeadingNegZeroes();
                                case 26:
                                    return _finishNumberIntegralPart(this._textBuffer.getBufferWithoutReset(), this._textBuffer.getCurrentSegmentSize());
                                default:
                                    switch (i2) {
                                        case 30:
                                            return _finishFloatFraction();
                                        case 31:
                                            byte[] bArr7 = this._inputBuffer;
                                            int i9 = this._inputPtr;
                                            this._inputPtr = i9 + 1;
                                            return _finishFloatExponent(true, bArr7[i9] & UnsignedBytes.MAX_VALUE);
                                        case 32:
                                            byte[] bArr8 = this._inputBuffer;
                                            int i10 = this._inputPtr;
                                            this._inputPtr = i10 + 1;
                                            return _finishFloatExponent(false, bArr8[i10] & UnsignedBytes.MAX_VALUE);
                                        default:
                                            switch (i2) {
                                                case 40:
                                                    return _finishRegularString();
                                                case 41:
                                                    int _decodeSplitEscaped = _decodeSplitEscaped(this._quoted32, this._quotedDigits);
                                                    if (_decodeSplitEscaped < 0) {
                                                        return JsonToken.NOT_AVAILABLE;
                                                    }
                                                    this._textBuffer.append((char) _decodeSplitEscaped);
                                                    return this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                                case 42:
                                                    TextBuffer textBuffer = this._textBuffer;
                                                    int i11 = this._pending32;
                                                    byte[] bArr9 = this._inputBuffer;
                                                    int i12 = this._inputPtr;
                                                    this._inputPtr = i12 + 1;
                                                    textBuffer.append((char) _decodeUTF8_2(i11, bArr9[i12]));
                                                    return this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                                case 43:
                                                    int i13 = this._pending32;
                                                    int i14 = this._pendingBytes;
                                                    byte[] bArr10 = this._inputBuffer;
                                                    int i15 = this._inputPtr;
                                                    this._inputPtr = i15 + 1;
                                                    return !_decodeSplitUTF8_3(i13, i14, bArr10[i15]) ? JsonToken.NOT_AVAILABLE : this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                                case 44:
                                                    int i16 = this._pending32;
                                                    int i17 = this._pendingBytes;
                                                    byte[] bArr11 = this._inputBuffer;
                                                    int i18 = this._inputPtr;
                                                    this._inputPtr = i18 + 1;
                                                    return !_decodeSplitUTF8_4(i16, i17, bArr11[i18]) ? JsonToken.NOT_AVAILABLE : this._minorStateAfterSplit == 45 ? _finishAposString() : _finishRegularString();
                                                case 45:
                                                    return _finishAposString();
                                                default:
                                                    switch (i2) {
                                                        case 50:
                                                            return _finishErrorToken();
                                                        case 51:
                                                            return _startSlashComment(this._pending32);
                                                        case 52:
                                                            return _finishCComment(this._pending32, true);
                                                        case 53:
                                                            return _finishCComment(this._pending32, false);
                                                        case 54:
                                                            return _finishCppComment(this._pending32);
                                                        case 55:
                                                            return _finishHashComment(this._pending32);
                                                        default:
                                                            VersionUtil.throwInternal();
                                                            return null;
                                                    }
                                            }
                                    }
                            }
                    }
            }
        } else {
            byte[] bArr12 = this._inputBuffer;
            int i19 = this._inputPtr;
            this._inputPtr = i19 + 1;
            return _startFieldNameAfterComma(bArr12[i19] & UnsignedBytes.MAX_VALUE);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0038, code lost:
        _reportInvalidEOF(": was expecting closing '*/' for comment", com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0043, code lost:
        return _eofAsNextToken();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004c, code lost:
        return _valueComplete(com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.fasterxml.jackson.core.JsonToken _finishTokenWithEOF() {
        /*
            r4 = this;
            com.fasterxml.jackson.core.JsonToken r0 = r4._currToken
            int r1 = r4._minorState
            r2 = 3
            if (r1 == r2) goto L_0x009d
            r2 = 12
            if (r1 == r2) goto L_0x0098
            r2 = 50
            if (r1 == r2) goto L_0x0093
            switch(r1) {
                case 16: goto L_0x0088;
                case 17: goto L_0x007d;
                case 18: goto L_0x0072;
                case 19: goto L_0x0069;
                default: goto L_0x0012;
            }
        L_0x0012:
            r2 = 0
            switch(r1) {
                case 24: goto L_0x0062;
                case 25: goto L_0x0062;
                case 26: goto L_0x004d;
                default: goto L_0x0016;
            }
        L_0x0016:
            switch(r1) {
                case 30: goto L_0x0044;
                case 31: goto L_0x0031;
                case 32: goto L_0x0046;
                default: goto L_0x0019;
            }
        L_0x0019:
            switch(r1) {
                case 52: goto L_0x0038;
                case 53: goto L_0x0038;
                case 54: goto L_0x003f;
                case 55: goto L_0x003f;
                default: goto L_0x001c;
            }
        L_0x001c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = ": was expecting rest of token (internal state: "
            r1.<init>(r2)
            int r2 = r4._minorState
            java.lang.String r3 = ")"
            java.lang.String r1 = com.google.common.math.a.i(r1, r2, r3)
            com.fasterxml.jackson.core.JsonToken r2 = r4._currToken
            r4._reportInvalidEOF(r1, r2)
            return r0
        L_0x0031:
            java.lang.String r0 = ": was expecting fraction after exponent marker"
            com.fasterxml.jackson.core.JsonToken r1 = com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT
            r4._reportInvalidEOF(r0, r1)
        L_0x0038:
            java.lang.String r0 = ": was expecting closing '*/' for comment"
            com.fasterxml.jackson.core.JsonToken r1 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r4._reportInvalidEOF(r0, r1)
        L_0x003f:
            com.fasterxml.jackson.core.JsonToken r0 = r4._eofAsNextToken()
            return r0
        L_0x0044:
            r4._expLength = r2
        L_0x0046:
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT
            com.fasterxml.jackson.core.JsonToken r0 = r4._valueComplete(r0)
            return r0
        L_0x004d:
            com.fasterxml.jackson.core.util.TextBuffer r0 = r4._textBuffer
            int r0 = r0.getCurrentSegmentSize()
            boolean r1 = r4._numberNegative
            if (r1 == 0) goto L_0x0059
            int r0 = r0 + -1
        L_0x0059:
            r4._intLength = r0
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT
            com.fasterxml.jackson.core.JsonToken r0 = r4._valueComplete(r0)
            return r0
        L_0x0062:
            java.lang.String r0 = "0"
            com.fasterxml.jackson.core.JsonToken r0 = r4._valueCompleteInt(r2, r0)
            return r0
        L_0x0069:
            int r0 = r4._nonStdTokenType
            int r1 = r4._pending32
            com.fasterxml.jackson.core.JsonToken r0 = r4._finishNonStdTokenWithEOF(r0, r1)
            return r0
        L_0x0072:
            int r0 = r4._pending32
            com.fasterxml.jackson.core.JsonToken r1 = com.fasterxml.jackson.core.JsonToken.VALUE_FALSE
            java.lang.String r2 = "false"
            com.fasterxml.jackson.core.JsonToken r0 = r4._finishKeywordTokenWithEOF(r2, r0, r1)
            return r0
        L_0x007d:
            int r0 = r4._pending32
            com.fasterxml.jackson.core.JsonToken r1 = com.fasterxml.jackson.core.JsonToken.VALUE_TRUE
            java.lang.String r2 = "true"
            com.fasterxml.jackson.core.JsonToken r0 = r4._finishKeywordTokenWithEOF(r2, r0, r1)
            return r0
        L_0x0088:
            int r0 = r4._pending32
            com.fasterxml.jackson.core.JsonToken r1 = com.fasterxml.jackson.core.JsonToken.VALUE_NULL
            java.lang.String r2 = "null"
            com.fasterxml.jackson.core.JsonToken r0 = r4._finishKeywordTokenWithEOF(r2, r0, r1)
            return r0
        L_0x0093:
            com.fasterxml.jackson.core.JsonToken r0 = r4._finishErrorTokenWithEOF()
            return r0
        L_0x0098:
            com.fasterxml.jackson.core.JsonToken r0 = r4._eofAsNextToken()
            return r0
        L_0x009d:
            com.fasterxml.jackson.core.JsonToken r0 = r4._eofAsNextToken()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._finishTokenWithEOF():com.fasterxml.jackson.core.JsonToken");
    }

    public JsonToken _reportErrorToken(String str) {
        _reportError("Unrecognized token '%s': was expecting %s", this._textBuffer.contentsAsString(), "'null', 'true' or 'false'");
        return JsonToken.NOT_AVAILABLE;
    }

    public JsonToken _startAposString() {
        int i2 = this._inputPtr;
        char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = _icUTF8;
        int min = Math.min(this._inputEnd, emptyAndGetCurrentSegment.length + i2);
        byte[] bArr = this._inputBuffer;
        int i3 = 0;
        while (i2 < min) {
            byte b3 = bArr[i2] & UnsignedBytes.MAX_VALUE;
            if (b3 == 39) {
                this._inputPtr = i2 + 1;
                this._textBuffer.setCurrentLength(i3);
                return _valueComplete(JsonToken.VALUE_STRING);
            } else if (iArr[b3] != 0) {
                break;
            } else {
                i2++;
                emptyAndGetCurrentSegment[i3] = (char) b3;
                i3++;
            }
        }
        this._textBuffer.setCurrentLength(i3);
        this._inputPtr = i2;
        return _finishAposString();
    }

    public JsonToken _startFalseToken() {
        byte b3;
        int i2 = this._inputPtr;
        if (i2 + 4 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i3 = i2 + 1;
            if (bArr[i2] == 97) {
                int i4 = i2 + 2;
                if (bArr[i3] == 108) {
                    int i5 = i2 + 3;
                    if (bArr[i4] == 115) {
                        int i6 = i2 + 4;
                        if (bArr[i5] == 101 && ((b3 = bArr[i6] & UnsignedBytes.MAX_VALUE) < 48 || b3 == 93 || b3 == 125)) {
                            this._inputPtr = i6;
                            return _valueComplete(JsonToken.VALUE_FALSE);
                        }
                    }
                }
            }
        }
        this._minorState = 18;
        return _finishKeywordToken("false", 1, JsonToken.VALUE_FALSE);
    }

    /* JADX WARNING: Removed duplicated region for block: B:57:0x00fb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.core.JsonToken _startFloat(char[] r7, int r8, int r9) {
        /*
            r6 = this;
            r0 = 57
            r1 = 48
            r2 = 0
            r3 = 46
            if (r9 != r3) goto L_0x0057
            int r9 = r7.length
            if (r8 < r9) goto L_0x0012
            com.fasterxml.jackson.core.util.TextBuffer r7 = r6._textBuffer
            char[] r7 = r7.expandCurrentSegment()
        L_0x0012:
            int r9 = r8 + 1
            r7[r8] = r3
            r8 = r9
            r9 = r2
        L_0x0018:
            int r3 = r6._inputPtr
            int r4 = r6._inputEnd
            if (r3 < r4) goto L_0x002e
            com.fasterxml.jackson.core.util.TextBuffer r7 = r6._textBuffer
            r7.setCurrentLength(r8)
            r7 = 30
            r6._minorState = r7
            r6._fractLength = r9
            com.fasterxml.jackson.core.JsonToken r7 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r6._currToken = r7
            return r7
        L_0x002e:
            byte[] r4 = r6._inputBuffer
            int r5 = r3 + 1
            r6._inputPtr = r5
            byte r3 = r4[r3]
            if (r3 < r1) goto L_0x004d
            if (r3 <= r0) goto L_0x003b
            goto L_0x004d
        L_0x003b:
            int r4 = r7.length
            if (r8 < r4) goto L_0x0044
            com.fasterxml.jackson.core.util.TextBuffer r7 = r6._textBuffer
            char[] r7 = r7.expandCurrentSegment()
        L_0x0044:
            int r4 = r8 + 1
            char r3 = (char) r3
            r7[r8] = r3
            int r9 = r9 + 1
            r8 = r4
            goto L_0x0018
        L_0x004d:
            r3 = r3 & 255(0xff, float:3.57E-43)
            if (r9 != 0) goto L_0x0059
            java.lang.String r4 = "Decimal point not followed by a digit"
            r6.reportUnexpectedNumberChar(r3, r4)
            goto L_0x0059
        L_0x0057:
            r3 = r9
            r9 = r2
        L_0x0059:
            r6._fractLength = r9
            r9 = 101(0x65, float:1.42E-43)
            if (r3 == r9) goto L_0x0063
            r9 = 69
            if (r3 != r9) goto L_0x0100
        L_0x0063:
            int r9 = r7.length
            if (r8 < r9) goto L_0x006c
            com.fasterxml.jackson.core.util.TextBuffer r7 = r6._textBuffer
            char[] r7 = r7.expandCurrentSegment()
        L_0x006c:
            int r9 = r8 + 1
            char r3 = (char) r3
            r7[r8] = r3
            int r3 = r6._inputPtr
            int r4 = r6._inputEnd
            if (r3 < r4) goto L_0x0087
            com.fasterxml.jackson.core.util.TextBuffer r7 = r6._textBuffer
            r7.setCurrentLength(r9)
            r7 = 31
            r6._minorState = r7
            r6._expLength = r2
            com.fasterxml.jackson.core.JsonToken r7 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r6._currToken = r7
            return r7
        L_0x0087:
            byte[] r4 = r6._inputBuffer
            int r5 = r3 + 1
            r6._inputPtr = r5
            byte r3 = r4[r3]
            r4 = 45
            r5 = 32
            if (r3 == r4) goto L_0x009c
            r4 = 43
            if (r3 != r4) goto L_0x009a
            goto L_0x009c
        L_0x009a:
            r8 = r9
            goto L_0x00c6
        L_0x009c:
            int r4 = r7.length
            if (r9 < r4) goto L_0x00a5
            com.fasterxml.jackson.core.util.TextBuffer r7 = r6._textBuffer
            char[] r7 = r7.expandCurrentSegment()
        L_0x00a5:
            int r8 = r8 + 2
            char r3 = (char) r3
            r7[r9] = r3
            int r9 = r6._inputPtr
            int r3 = r6._inputEnd
            if (r9 < r3) goto L_0x00be
            com.fasterxml.jackson.core.util.TextBuffer r7 = r6._textBuffer
            r7.setCurrentLength(r8)
            r6._minorState = r5
            r6._expLength = r2
            com.fasterxml.jackson.core.JsonToken r7 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r6._currToken = r7
            return r7
        L_0x00be:
            byte[] r3 = r6._inputBuffer
            int r4 = r9 + 1
            r6._inputPtr = r4
            byte r3 = r3[r9]
        L_0x00c6:
            if (r3 < r1) goto L_0x00f7
            if (r3 > r0) goto L_0x00f7
            int r2 = r2 + 1
            int r9 = r7.length
            if (r8 < r9) goto L_0x00d5
            com.fasterxml.jackson.core.util.TextBuffer r7 = r6._textBuffer
            char[] r7 = r7.expandCurrentSegment()
        L_0x00d5:
            int r9 = r8 + 1
            char r3 = (char) r3
            r7[r8] = r3
            int r8 = r6._inputPtr
            int r3 = r6._inputEnd
            if (r8 < r3) goto L_0x00ee
            com.fasterxml.jackson.core.util.TextBuffer r7 = r6._textBuffer
            r7.setCurrentLength(r9)
            r6._minorState = r5
            r6._expLength = r2
            com.fasterxml.jackson.core.JsonToken r7 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r6._currToken = r7
            return r7
        L_0x00ee:
            byte[] r3 = r6._inputBuffer
            int r4 = r8 + 1
            r6._inputPtr = r4
            byte r3 = r3[r8]
            goto L_0x009a
        L_0x00f7:
            r7 = r3 & 255(0xff, float:3.57E-43)
            if (r2 != 0) goto L_0x0100
            java.lang.String r9 = "Exponent indicator not followed by a digit"
            r6.reportUnexpectedNumberChar(r7, r9)
        L_0x0100:
            int r7 = r6._inputPtr
            int r7 = r7 + -1
            r6._inputPtr = r7
            com.fasterxml.jackson.core.util.TextBuffer r7 = r6._textBuffer
            r7.setCurrentLength(r8)
            r6._expLength = r2
            com.fasterxml.jackson.core.JsonToken r7 = com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT
            com.fasterxml.jackson.core.JsonToken r7 = r6._valueComplete(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._startFloat(char[], int, int):com.fasterxml.jackson.core.JsonToken");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0060  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.core.JsonToken _startNegativeNumber() {
        /*
            r8 = this;
            r0 = 1
            r8._numberNegative = r0
            int r1 = r8._inputPtr
            int r2 = r8._inputEnd
            if (r1 < r2) goto L_0x0012
            r0 = 23
            r8._minorState = r0
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r8._currToken = r0
            return r0
        L_0x0012:
            byte[] r2 = r8._inputBuffer
            int r3 = r1 + 1
            r8._inputPtr = r3
            byte r1 = r2[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = 57
            java.lang.String r3 = "expected digit (0-9) to follow minus sign, for valid numeric value"
            r4 = 2
            r5 = 48
            if (r1 > r5) goto L_0x0030
            if (r1 != r5) goto L_0x002c
            com.fasterxml.jackson.core.JsonToken r0 = r8._finishNumberLeadingNegZeroes()
            return r0
        L_0x002c:
            r8.reportUnexpectedNumberChar(r1, r3)
            goto L_0x003c
        L_0x0030:
            if (r1 <= r2) goto L_0x003c
            r6 = 73
            if (r1 != r6) goto L_0x002c
            r0 = 3
            com.fasterxml.jackson.core.JsonToken r0 = r8._finishNonStdToken(r0, r4)
            return r0
        L_0x003c:
            com.fasterxml.jackson.core.util.TextBuffer r3 = r8._textBuffer
            char[] r3 = r3.emptyAndGetCurrentSegment()
            r6 = 0
            r7 = 45
            r3[r6] = r7
            char r1 = (char) r1
            r3[r0] = r1
            int r1 = r8._inputPtr
            int r6 = r8._inputEnd
            r7 = 26
            if (r1 < r6) goto L_0x0060
            r8._minorState = r7
            com.fasterxml.jackson.core.util.TextBuffer r1 = r8._textBuffer
            r1.setCurrentLength(r4)
            r8._intLength = r0
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r8._currToken = r0
            return r0
        L_0x0060:
            byte[] r6 = r8._inputBuffer
            byte r1 = r6[r1]
        L_0x0064:
            if (r1 >= r5) goto L_0x0078
            r2 = 46
            if (r1 != r2) goto L_0x0083
            int r2 = r4 + -1
            r8._intLength = r2
            int r2 = r8._inputPtr
            int r2 = r2 + r0
            r8._inputPtr = r2
            com.fasterxml.jackson.core.JsonToken r0 = r8._startFloat(r3, r4, r1)
            return r0
        L_0x0078:
            if (r1 <= r2) goto L_0x00a1
            r2 = 101(0x65, float:1.42E-43)
            if (r1 == r2) goto L_0x0093
            r2 = 69
            if (r1 != r2) goto L_0x0083
            goto L_0x0093
        L_0x0083:
            int r0 = r4 + -1
            r8._intLength = r0
            com.fasterxml.jackson.core.util.TextBuffer r0 = r8._textBuffer
            r0.setCurrentLength(r4)
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT
            com.fasterxml.jackson.core.JsonToken r0 = r8._valueComplete(r0)
            return r0
        L_0x0093:
            int r2 = r4 + -1
            r8._intLength = r2
            int r2 = r8._inputPtr
            int r2 = r2 + r0
            r8._inputPtr = r2
            com.fasterxml.jackson.core.JsonToken r0 = r8._startFloat(r3, r4, r1)
            return r0
        L_0x00a1:
            int r6 = r3.length
            if (r4 < r6) goto L_0x00aa
            com.fasterxml.jackson.core.util.TextBuffer r3 = r8._textBuffer
            char[] r3 = r3.expandCurrentSegment()
        L_0x00aa:
            int r6 = r4 + 1
            char r1 = (char) r1
            r3[r4] = r1
            int r1 = r8._inputPtr
            int r1 = r1 + r0
            r8._inputPtr = r1
            int r4 = r8._inputEnd
            if (r1 < r4) goto L_0x00c4
            r8._minorState = r7
            com.fasterxml.jackson.core.util.TextBuffer r0 = r8._textBuffer
            r0.setCurrentLength(r6)
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE
            r8._currToken = r0
            return r0
        L_0x00c4:
            byte[] r4 = r8._inputBuffer
            byte r1 = r4[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r4 = r6
            goto L_0x0064
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._startNegativeNumber():com.fasterxml.jackson.core.JsonToken");
    }

    public JsonToken _startNullToken() {
        byte b3;
        int i2 = this._inputPtr;
        if (i2 + 3 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i3 = i2 + 1;
            if (bArr[i2] == 117) {
                int i4 = i2 + 2;
                if (bArr[i3] == 108) {
                    int i5 = i2 + 3;
                    if (bArr[i4] == 108 && ((b3 = bArr[i5] & UnsignedBytes.MAX_VALUE) < 48 || b3 == 93 || b3 == 125)) {
                        this._inputPtr = i5;
                        return _valueComplete(JsonToken.VALUE_NULL);
                    }
                }
            }
        }
        this._minorState = 16;
        return _finishKeywordToken("null", 1, JsonToken.VALUE_NULL);
    }

    public JsonToken _startNumberLeadingZero() {
        int i2 = this._inputPtr;
        if (i2 >= this._inputEnd) {
            this._minorState = 24;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        int i3 = i2 + 1;
        byte b3 = this._inputBuffer[i2] & UnsignedBytes.MAX_VALUE;
        if (b3 < 48) {
            if (b3 == 46) {
                this._inputPtr = i3;
                this._intLength = 1;
                char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
                emptyAndGetCurrentSegment[0] = '0';
                return _startFloat(emptyAndGetCurrentSegment, 1, b3);
            }
        } else if (b3 <= 57) {
            return _finishNumberLeadingZeroes();
        } else {
            if (b3 == 101 || b3 == 69) {
                this._inputPtr = i3;
                this._intLength = 1;
                char[] emptyAndGetCurrentSegment2 = this._textBuffer.emptyAndGetCurrentSegment();
                emptyAndGetCurrentSegment2[0] = '0';
                return _startFloat(emptyAndGetCurrentSegment2, 1, b3);
            } else if (!(b3 == 93 || b3 == 125)) {
                reportUnexpectedNumberChar(b3, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
            }
        }
        return _valueCompleteInt(0, "0");
    }

    public JsonToken _startPositiveNumber(int i2) {
        this._numberNegative = false;
        char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        emptyAndGetCurrentSegment[0] = (char) i2;
        int i3 = this._inputPtr;
        if (i3 >= this._inputEnd) {
            this._minorState = 26;
            this._textBuffer.setCurrentLength(1);
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this._currToken = jsonToken;
            return jsonToken;
        }
        byte b3 = this._inputBuffer[i3] & UnsignedBytes.MAX_VALUE;
        int i4 = 1;
        while (true) {
            if (b3 < 48) {
                if (b3 == 46) {
                    this._intLength = i4;
                    this._inputPtr++;
                    return _startFloat(emptyAndGetCurrentSegment, i4, b3);
                }
            } else if (b3 <= 57) {
                if (i4 >= emptyAndGetCurrentSegment.length) {
                    emptyAndGetCurrentSegment = this._textBuffer.expandCurrentSegment();
                }
                int i5 = i4 + 1;
                emptyAndGetCurrentSegment[i4] = (char) b3;
                int i6 = this._inputPtr + 1;
                this._inputPtr = i6;
                if (i6 >= this._inputEnd) {
                    this._minorState = 26;
                    this._textBuffer.setCurrentLength(i5);
                    JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                    this._currToken = jsonToken2;
                    return jsonToken2;
                }
                b3 = this._inputBuffer[i6] & UnsignedBytes.MAX_VALUE;
                i4 = i5;
            } else if (b3 == 101 || b3 == 69) {
                this._intLength = i4;
                this._inputPtr++;
                return _startFloat(emptyAndGetCurrentSegment, i4, b3);
            }
        }
        this._intLength = i4;
        this._textBuffer.setCurrentLength(i4);
        return _valueComplete(JsonToken.VALUE_NUMBER_INT);
    }

    public JsonToken _startString() {
        int i2 = this._inputPtr;
        char[] emptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = _icUTF8;
        int min = Math.min(this._inputEnd, emptyAndGetCurrentSegment.length + i2);
        byte[] bArr = this._inputBuffer;
        int i3 = 0;
        while (true) {
            if (i2 >= min) {
                break;
            }
            byte b3 = bArr[i2] & UnsignedBytes.MAX_VALUE;
            if (iArr[b3] == 0) {
                i2++;
                emptyAndGetCurrentSegment[i3] = (char) b3;
                i3++;
            } else if (b3 == 34) {
                this._inputPtr = i2 + 1;
                this._textBuffer.setCurrentLength(i3);
                return _valueComplete(JsonToken.VALUE_STRING);
            }
        }
        this._textBuffer.setCurrentLength(i3);
        this._inputPtr = i2;
        return _finishRegularString();
    }

    public JsonToken _startTrueToken() {
        byte b3;
        int i2 = this._inputPtr;
        if (i2 + 3 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i3 = i2 + 1;
            if (bArr[i2] == 114) {
                int i4 = i2 + 2;
                if (bArr[i3] == 117) {
                    int i5 = i2 + 3;
                    if (bArr[i4] == 101 && ((b3 = bArr[i5] & UnsignedBytes.MAX_VALUE) < 48 || b3 == 93 || b3 == 125)) {
                        this._inputPtr = i5;
                        return _valueComplete(JsonToken.VALUE_TRUE);
                    }
                }
            }
        }
        this._minorState = 17;
        return _finishKeywordToken("true", 1, JsonToken.VALUE_TRUE);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001b, code lost:
        if (r3 != 44) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002a, code lost:
        if (r1._parsingContext.inArray() == false) goto L_0x0059;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.core.JsonToken _startUnexpectedValue(boolean r2, int r3) {
        /*
            r1 = this;
            r2 = 39
            if (r3 == r2) goto L_0x004c
            r2 = 73
            r0 = 1
            if (r3 == r2) goto L_0x0047
            r2 = 78
            if (r3 == r2) goto L_0x0041
            r2 = 93
            if (r3 == r2) goto L_0x0024
            r2 = 125(0x7d, float:1.75E-43)
            if (r3 == r2) goto L_0x0059
            r2 = 43
            if (r3 == r2) goto L_0x001e
            r2 = 44
            if (r3 == r2) goto L_0x002d
            goto L_0x0059
        L_0x001e:
            r2 = 2
            com.fasterxml.jackson.core.JsonToken r2 = r1._finishNonStdToken(r2, r0)
            return r2
        L_0x0024:
            com.fasterxml.jackson.core.json.JsonReadContext r2 = r1._parsingContext
            boolean r2 = r2.inArray()
            if (r2 != 0) goto L_0x002d
            goto L_0x0059
        L_0x002d:
            com.fasterxml.jackson.core.JsonParser$Feature r2 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_MISSING_VALUES
            boolean r2 = r1.isEnabled(r2)
            if (r2 == 0) goto L_0x0059
            int r2 = r1._inputPtr
            int r2 = r2 - r0
            r1._inputPtr = r2
            com.fasterxml.jackson.core.JsonToken r2 = com.fasterxml.jackson.core.JsonToken.VALUE_NULL
            com.fasterxml.jackson.core.JsonToken r2 = r1._valueComplete(r2)
            return r2
        L_0x0041:
            r2 = 0
            com.fasterxml.jackson.core.JsonToken r2 = r1._finishNonStdToken(r2, r0)
            return r2
        L_0x0047:
            com.fasterxml.jackson.core.JsonToken r2 = r1._finishNonStdToken(r0, r0)
            return r2
        L_0x004c:
            com.fasterxml.jackson.core.JsonParser$Feature r2 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_SINGLE_QUOTES
            boolean r2 = r1.isEnabled(r2)
            if (r2 == 0) goto L_0x0059
            com.fasterxml.jackson.core.JsonToken r2 = r1._startAposString()
            return r2
        L_0x0059:
            java.lang.String r2 = "expected a valid value (number, String, array, object, 'true', 'false' or 'null')"
            r1._reportUnexpectedChar(r3, r2)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._startUnexpectedValue(boolean, int):com.fasterxml.jackson.core.JsonToken");
    }

    public void endOfInput() {
        this._endOfInput = true;
    }

    public void feedInput(byte[] bArr, int i2, int i3) {
        int i4 = this._inputPtr;
        int i5 = this._inputEnd;
        if (i4 < i5) {
            _reportError("Still have %d undecoded bytes, should not call 'feedInput'", Integer.valueOf(i5 - i4));
        }
        if (i3 < i2) {
            _reportError("Input end (%d) may not be before start (%d)", Integer.valueOf(i3), Integer.valueOf(i2));
        }
        if (this._endOfInput) {
            _reportError("Already closed, can not feed more input");
        }
        this._currInputProcessed += (long) this._origBufferLen;
        this._currInputRowStart = i2 - (this._inputEnd - this._currInputRowStart);
        this._currBufferStart = i2;
        this._inputBuffer = bArr;
        this._inputPtr = i2;
        this._inputEnd = i3;
        this._origBufferLen = i3 - i2;
    }

    public ByteArrayFeeder getNonBlockingInputFeeder() {
        return this;
    }

    public final boolean needMoreInput() {
        return this._inputPtr >= this._inputEnd && !this._endOfInput;
    }

    public JsonToken nextToken() {
        int i2 = this._inputPtr;
        if (i2 >= this._inputEnd) {
            if (this._closed) {
                return null;
            }
            return this._endOfInput ? this._currToken == JsonToken.NOT_AVAILABLE ? _finishTokenWithEOF() : _eofAsNextToken() : JsonToken.NOT_AVAILABLE;
        } else if (this._currToken == JsonToken.NOT_AVAILABLE) {
            return _finishToken();
        } else {
            this._numTypesValid = 0;
            this._tokenInputTotal = this._currInputProcessed + ((long) i2);
            this._binaryValue = null;
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i2 + 1;
            byte b3 = bArr[i2] & UnsignedBytes.MAX_VALUE;
            switch (this._majorState) {
                case 0:
                    return _startDocument(b3);
                case 1:
                    return _startValue(b3);
                case 2:
                    return _startFieldName(b3);
                case 3:
                    return _startFieldNameAfterComma(b3);
                case 4:
                    return _startValueExpectColon(b3);
                case 5:
                    return _startValue(b3);
                case 6:
                    return _startValueExpectComma(b3);
                default:
                    VersionUtil.throwInternal();
                    return null;
            }
        }
    }

    public int releaseBuffered(OutputStream outputStream) {
        int i2 = this._inputEnd;
        int i3 = this._inputPtr;
        int i4 = i2 - i3;
        if (i4 > 0) {
            outputStream.write(this._inputBuffer, i3, i4);
        }
        return i4;
    }
}
