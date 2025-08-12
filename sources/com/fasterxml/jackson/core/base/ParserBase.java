package com.fasterxml.jackson.core.base;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.io.NumberInput;
import com.fasterxml.jackson.core.json.DupDetector;
import com.fasterxml.jackson.core.json.JsonReadContext;
import com.fasterxml.jackson.core.json.PackageVersion;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.TextBuffer;
import com.google.common.math.a;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;

public abstract class ParserBase extends ParserMinimalBase {
    protected byte[] _binaryValue;
    protected ByteArrayBuilder _byteArrayBuilder;
    protected boolean _closed;
    protected long _currInputProcessed;
    protected int _currInputRow = 1;
    protected int _currInputRowStart;
    protected int _expLength;
    protected int _fractLength;
    protected int _inputEnd;
    protected int _inputPtr;
    protected int _intLength;
    protected final IOContext _ioContext;
    protected boolean _nameCopied;
    protected char[] _nameCopyBuffer;
    protected JsonToken _nextToken;
    protected int _numTypesValid = 0;
    protected BigDecimal _numberBigDecimal;
    protected BigInteger _numberBigInt;
    protected double _numberDouble;
    protected int _numberInt;
    protected long _numberLong;
    protected boolean _numberNegative;
    protected JsonReadContext _parsingContext;
    protected final TextBuffer _textBuffer;
    protected int _tokenInputCol;
    protected int _tokenInputRow = 1;
    protected long _tokenInputTotal;

    public ParserBase(IOContext iOContext, int i2) {
        super(i2);
        this._ioContext = iOContext;
        this._textBuffer = iOContext.constructTextBuffer();
        this._parsingContext = JsonReadContext.createRootContext(JsonParser.Feature.STRICT_DUPLICATE_DETECTION.enabledIn(i2) ? DupDetector.rootDetector((JsonParser) this) : null);
    }

    private void _parseSlowFloat(int i2) {
        if (i2 == 16) {
            try {
                this._numberBigDecimal = this._textBuffer.contentsAsDecimal();
                this._numTypesValid = 16;
            } catch (NumberFormatException e2) {
                _wrapError("Malformed numeric value (" + _longNumberDesc(this._textBuffer.contentsAsString()) + ")", e2);
            }
        } else {
            this._numberDouble = this._textBuffer.contentsAsDouble();
            this._numTypesValid = 8;
        }
    }

    private void _parseSlowInt(int i2) {
        String contentsAsString = this._textBuffer.contentsAsString();
        try {
            int i3 = this._intLength;
            char[] textBuffer = this._textBuffer.getTextBuffer();
            int textOffset = this._textBuffer.getTextOffset();
            boolean z2 = this._numberNegative;
            if (z2) {
                textOffset++;
            }
            if (NumberInput.inLongRange(textBuffer, textOffset, i3, z2)) {
                this._numberLong = Long.parseLong(contentsAsString);
                this._numTypesValid = 2;
                return;
            }
            if (i2 == 1 || i2 == 2) {
                _reportTooLongInt(i2, contentsAsString);
            }
            if (i2 != 8) {
                if (i2 != 32) {
                    this._numberBigInt = new BigInteger(contentsAsString);
                    this._numTypesValid = 4;
                    return;
                }
            }
            this._numberDouble = NumberInput.parseDouble(contentsAsString);
            this._numTypesValid = 8;
        } catch (NumberFormatException e2) {
            _wrapError("Malformed numeric value (" + _longNumberDesc(contentsAsString) + ")", e2);
        }
    }

    public static int[] growArrayBy(int[] iArr, int i2) {
        return iArr == null ? new int[i2] : Arrays.copyOf(iArr, iArr.length + i2);
    }

    public void _checkStdFeatureChanges(int i2, int i3) {
        JsonReadContext jsonReadContext;
        DupDetector dupDetector;
        int mask = JsonParser.Feature.STRICT_DUPLICATE_DETECTION.getMask();
        if ((i3 & mask) != 0 && (i2 & mask) != 0) {
            if (this._parsingContext.getDupDetector() == null) {
                jsonReadContext = this._parsingContext;
                dupDetector = DupDetector.rootDetector((JsonParser) this);
            } else {
                jsonReadContext = this._parsingContext;
                dupDetector = null;
            }
            this._parsingContext = jsonReadContext.withDupDetector(dupDetector);
        }
    }

    public abstract void _closeInput();

    public final int _decodeBase64Escape(Base64Variant base64Variant, char c3, int i2) {
        if (c3 == '\\') {
            char _decodeEscaped = _decodeEscaped();
            if (_decodeEscaped <= ' ' && i2 == 0) {
                return -1;
            }
            int decodeBase64Char = base64Variant.decodeBase64Char(_decodeEscaped);
            if (decodeBase64Char >= 0 || (decodeBase64Char == -2 && i2 >= 2)) {
                return decodeBase64Char;
            }
            throw reportInvalidBase64Char(base64Variant, _decodeEscaped, i2);
        }
        throw reportInvalidBase64Char(base64Variant, c3, i2);
    }

    public char _decodeEscaped() {
        throw new UnsupportedOperationException();
    }

    public final int _eofAsNextChar() {
        _handleEOF();
        return -1;
    }

    public void _finishString() {
    }

    public ByteArrayBuilder _getByteArrayBuilder() {
        ByteArrayBuilder byteArrayBuilder = this._byteArrayBuilder;
        if (byteArrayBuilder == null) {
            this._byteArrayBuilder = new ByteArrayBuilder();
        } else {
            byteArrayBuilder.reset();
        }
        return this._byteArrayBuilder;
    }

    public Object _getSourceReference() {
        if (JsonParser.Feature.INCLUDE_SOURCE_IN_LOCATION.enabledIn(this._features)) {
            return this._ioContext.getSourceReference();
        }
        return null;
    }

    public void _handleBase64MissingPadding(Base64Variant base64Variant) {
        _reportError(base64Variant.missingPaddingMessage());
    }

    public void _handleEOF() {
        if (!this._parsingContext.inRoot()) {
            _reportInvalidEOF(String.format(": expected close marker for %s (start marker at %s)", new Object[]{this._parsingContext.inArray() ? "Array" : "Object", this._parsingContext.getStartLocation(_getSourceReference())}), (JsonToken) null);
        }
    }

    public int _parseIntValue() {
        if (this._currToken != JsonToken.VALUE_NUMBER_INT || this._intLength > 9) {
            _parseNumericValue(1);
            if ((this._numTypesValid & 1) == 0) {
                convertNumberToInt();
            }
            return this._numberInt;
        }
        int contentsAsInt = this._textBuffer.contentsAsInt(this._numberNegative);
        this._numberInt = contentsAsInt;
        this._numTypesValid = 1;
        return contentsAsInt;
    }

    public void _parseNumericValue(int i2) {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT) {
            int i3 = this._intLength;
            if (i3 <= 9) {
                this._numberInt = this._textBuffer.contentsAsInt(this._numberNegative);
                this._numTypesValid = 1;
            } else if (i3 <= 18) {
                long contentsAsLong = this._textBuffer.contentsAsLong(this._numberNegative);
                if (i3 == 10) {
                    if (this._numberNegative) {
                        if (contentsAsLong >= -2147483648L) {
                            this._numberInt = (int) contentsAsLong;
                            this._numTypesValid = 1;
                            return;
                        }
                    } else if (contentsAsLong <= 2147483647L) {
                        this._numberInt = (int) contentsAsLong;
                        this._numTypesValid = 1;
                        return;
                    }
                }
                this._numberLong = contentsAsLong;
                this._numTypesValid = 2;
            } else {
                _parseSlowInt(i2);
            }
        } else if (jsonToken == JsonToken.VALUE_NUMBER_FLOAT) {
            _parseSlowFloat(i2);
        } else {
            _reportError("Current token (%s) not numeric, can not use numeric value accessors", jsonToken);
        }
    }

    public void _releaseBuffers() {
        this._textBuffer.releaseBuffers();
        char[] cArr = this._nameCopyBuffer;
        if (cArr != null) {
            this._nameCopyBuffer = null;
            this._ioContext.releaseNameCopyBuffer(cArr);
        }
    }

    public void _reportMismatchedEndMarker(int i2, char c3) {
        JsonReadContext parsingContext = getParsingContext();
        _reportError(String.format("Unexpected close marker '%s': expected '%c' (for %s starting at %s)", new Object[]{Character.valueOf((char) i2), Character.valueOf(c3), parsingContext.typeDesc(), parsingContext.getStartLocation(_getSourceReference())}));
    }

    public void _reportTooLongInt(int i2, String str) {
        _reportError("Numeric value (%s) out of range of %s", _longIntegerDesc(str), i2 == 2 ? "long" : "int");
    }

    public void close() {
        if (!this._closed) {
            this._inputPtr = Math.max(this._inputPtr, this._inputEnd);
            this._closed = true;
            try {
                _closeInput();
            } finally {
                _releaseBuffers();
            }
        }
    }

    public void convertNumberToBigDecimal() {
        long j2;
        BigDecimal valueOf;
        int i2 = this._numTypesValid;
        if ((i2 & 8) != 0) {
            valueOf = NumberInput.parseBigDecimal(getText());
        } else if ((i2 & 4) != 0) {
            valueOf = new BigDecimal(this._numberBigInt);
        } else {
            if ((i2 & 2) != 0) {
                j2 = this._numberLong;
            } else if ((i2 & 1) != 0) {
                j2 = (long) this._numberInt;
            } else {
                _throwInternal();
                this._numTypesValid |= 16;
            }
            valueOf = BigDecimal.valueOf(j2);
        }
        this._numberBigDecimal = valueOf;
        this._numTypesValid |= 16;
    }

    public void convertNumberToBigInteger() {
        BigDecimal valueOf;
        long j2;
        BigInteger valueOf2;
        int i2 = this._numTypesValid;
        if ((i2 & 16) != 0) {
            valueOf = this._numberBigDecimal;
        } else {
            if ((i2 & 2) != 0) {
                j2 = this._numberLong;
            } else if ((i2 & 1) != 0) {
                j2 = (long) this._numberInt;
            } else if ((i2 & 8) != 0) {
                valueOf = BigDecimal.valueOf(this._numberDouble);
            } else {
                _throwInternal();
                this._numTypesValid |= 4;
            }
            valueOf2 = BigInteger.valueOf(j2);
            this._numberBigInt = valueOf2;
            this._numTypesValid |= 4;
        }
        valueOf2 = valueOf.toBigInteger();
        this._numberBigInt = valueOf2;
        this._numTypesValid |= 4;
    }

    public void convertNumberToDouble() {
        double d2;
        int i2 = this._numTypesValid;
        if ((i2 & 16) != 0) {
            d2 = this._numberBigDecimal.doubleValue();
        } else if ((i2 & 4) != 0) {
            d2 = this._numberBigInt.doubleValue();
        } else if ((i2 & 2) != 0) {
            d2 = (double) this._numberLong;
        } else if ((i2 & 1) != 0) {
            d2 = (double) this._numberInt;
        } else {
            _throwInternal();
            this._numTypesValid |= 8;
        }
        this._numberDouble = d2;
        this._numTypesValid |= 8;
    }

    public void convertNumberToInt() {
        int intValue;
        int i2 = this._numTypesValid;
        if ((i2 & 2) != 0) {
            long j2 = this._numberLong;
            int i3 = (int) j2;
            if (((long) i3) != j2) {
                _reportError("Numeric value (" + getText() + ") out of range of int");
            }
            this._numberInt = i3;
        } else {
            if ((i2 & 4) != 0) {
                if (ParserMinimalBase.BI_MIN_INT.compareTo(this._numberBigInt) > 0 || ParserMinimalBase.BI_MAX_INT.compareTo(this._numberBigInt) < 0) {
                    reportOverflowInt();
                }
                intValue = this._numberBigInt.intValue();
            } else if ((i2 & 8) != 0) {
                double d2 = this._numberDouble;
                if (d2 < -2.147483648E9d || d2 > 2.147483647E9d) {
                    reportOverflowInt();
                }
                intValue = (int) this._numberDouble;
            } else if ((i2 & 16) != 0) {
                if (ParserMinimalBase.BD_MIN_INT.compareTo(this._numberBigDecimal) > 0 || ParserMinimalBase.BD_MAX_INT.compareTo(this._numberBigDecimal) < 0) {
                    reportOverflowInt();
                }
                intValue = this._numberBigDecimal.intValue();
            } else {
                _throwInternal();
            }
            this._numberInt = intValue;
        }
        this._numTypesValid |= 1;
    }

    public void convertNumberToLong() {
        long longValue;
        int i2 = this._numTypesValid;
        if ((i2 & 1) != 0) {
            longValue = (long) this._numberInt;
        } else if ((i2 & 4) != 0) {
            if (ParserMinimalBase.BI_MIN_LONG.compareTo(this._numberBigInt) > 0 || ParserMinimalBase.BI_MAX_LONG.compareTo(this._numberBigInt) < 0) {
                reportOverflowLong();
            }
            longValue = this._numberBigInt.longValue();
        } else if ((i2 & 8) != 0) {
            double d2 = this._numberDouble;
            if (d2 < -9.223372036854776E18d || d2 > 9.223372036854776E18d) {
                reportOverflowLong();
            }
            longValue = (long) this._numberDouble;
        } else if ((i2 & 16) != 0) {
            if (ParserMinimalBase.BD_MIN_LONG.compareTo(this._numberBigDecimal) > 0 || ParserMinimalBase.BD_MAX_LONG.compareTo(this._numberBigDecimal) < 0) {
                reportOverflowLong();
            }
            longValue = this._numberBigDecimal.longValue();
        } else {
            _throwInternal();
            this._numTypesValid |= 2;
        }
        this._numberLong = longValue;
        this._numTypesValid |= 2;
    }

    public JsonParser disable(JsonParser.Feature feature) {
        this._features &= ~feature.getMask();
        if (feature == JsonParser.Feature.STRICT_DUPLICATE_DETECTION) {
            this._parsingContext = this._parsingContext.withDupDetector((DupDetector) null);
        }
        return this;
    }

    public JsonParser enable(JsonParser.Feature feature) {
        this._features |= feature.getMask();
        if (feature == JsonParser.Feature.STRICT_DUPLICATE_DETECTION && this._parsingContext.getDupDetector() == null) {
            this._parsingContext = this._parsingContext.withDupDetector(DupDetector.rootDetector((JsonParser) this));
        }
        return this;
    }

    public BigInteger getBigIntegerValue() {
        int i2 = this._numTypesValid;
        if ((i2 & 4) == 0) {
            if (i2 == 0) {
                _parseNumericValue(4);
            }
            if ((this._numTypesValid & 4) == 0) {
                convertNumberToBigInteger();
            }
        }
        return this._numberBigInt;
    }

    public byte[] getBinaryValue(Base64Variant base64Variant) {
        if (this._binaryValue == null) {
            if (this._currToken != JsonToken.VALUE_STRING) {
                _reportError("Current token (" + this._currToken + ") not VALUE_STRING, can not access as binary");
            }
            ByteArrayBuilder _getByteArrayBuilder = _getByteArrayBuilder();
            _decodeBase64(getText(), _getByteArrayBuilder, base64Variant);
            this._binaryValue = _getByteArrayBuilder.toByteArray();
        }
        return this._binaryValue;
    }

    public JsonLocation getCurrentLocation() {
        return new JsonLocation(_getSourceReference(), -1, ((long) this._inputPtr) + this._currInputProcessed, this._currInputRow, (this._inputPtr - this._currInputRowStart) + 1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r2._parsingContext.getParent();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getCurrentName() {
        /*
            r2 = this;
            com.fasterxml.jackson.core.JsonToken r0 = r2._currToken
            com.fasterxml.jackson.core.JsonToken r1 = com.fasterxml.jackson.core.JsonToken.START_OBJECT
            if (r0 == r1) goto L_0x000a
            com.fasterxml.jackson.core.JsonToken r1 = com.fasterxml.jackson.core.JsonToken.START_ARRAY
            if (r0 != r1) goto L_0x0017
        L_0x000a:
            com.fasterxml.jackson.core.json.JsonReadContext r0 = r2._parsingContext
            com.fasterxml.jackson.core.json.JsonReadContext r0 = r0.getParent()
            if (r0 == 0) goto L_0x0017
            java.lang.String r0 = r0.getCurrentName()
            return r0
        L_0x0017:
            com.fasterxml.jackson.core.json.JsonReadContext r0 = r2._parsingContext
            java.lang.String r0 = r0.getCurrentName()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.base.ParserBase.getCurrentName():java.lang.String");
    }

    public Object getCurrentValue() {
        return this._parsingContext.getCurrentValue();
    }

    public BigDecimal getDecimalValue() {
        int i2 = this._numTypesValid;
        if ((i2 & 16) == 0) {
            if (i2 == 0) {
                _parseNumericValue(16);
            }
            if ((this._numTypesValid & 16) == 0) {
                convertNumberToBigDecimal();
            }
        }
        return this._numberBigDecimal;
    }

    public double getDoubleValue() {
        int i2 = this._numTypesValid;
        if ((i2 & 8) == 0) {
            if (i2 == 0) {
                _parseNumericValue(8);
            }
            if ((this._numTypesValid & 8) == 0) {
                convertNumberToDouble();
            }
        }
        return this._numberDouble;
    }

    public float getFloatValue() {
        return (float) getDoubleValue();
    }

    public int getIntValue() {
        int i2 = this._numTypesValid;
        if ((i2 & 1) == 0) {
            if (i2 == 0) {
                return _parseIntValue();
            }
            if ((i2 & 1) == 0) {
                convertNumberToInt();
            }
        }
        return this._numberInt;
    }

    public long getLongValue() {
        int i2 = this._numTypesValid;
        if ((i2 & 2) == 0) {
            if (i2 == 0) {
                _parseNumericValue(2);
            }
            if ((this._numTypesValid & 2) == 0) {
                convertNumberToLong();
            }
        }
        return this._numberLong;
    }

    public JsonParser.NumberType getNumberType() {
        if (this._numTypesValid == 0) {
            _parseNumericValue(0);
        }
        if (this._currToken != JsonToken.VALUE_NUMBER_INT) {
            return (this._numTypesValid & 16) != 0 ? JsonParser.NumberType.BIG_DECIMAL : JsonParser.NumberType.DOUBLE;
        }
        int i2 = this._numTypesValid;
        return (i2 & 1) != 0 ? JsonParser.NumberType.INT : (i2 & 2) != 0 ? JsonParser.NumberType.LONG : JsonParser.NumberType.BIG_INTEGER;
    }

    public Number getNumberValue() {
        if (this._numTypesValid == 0) {
            _parseNumericValue(0);
        }
        if (this._currToken == JsonToken.VALUE_NUMBER_INT) {
            int i2 = this._numTypesValid;
            return (i2 & 1) != 0 ? Integer.valueOf(this._numberInt) : (i2 & 2) != 0 ? Long.valueOf(this._numberLong) : (i2 & 4) != 0 ? this._numberBigInt : this._numberBigDecimal;
        }
        int i3 = this._numTypesValid;
        if ((i3 & 16) != 0) {
            return this._numberBigDecimal;
        }
        if ((i3 & 8) == 0) {
            _throwInternal();
        }
        return Double.valueOf(this._numberDouble);
    }

    public long getTokenCharacterOffset() {
        return this._tokenInputTotal;
    }

    public int getTokenColumnNr() {
        int i2 = this._tokenInputCol;
        return i2 < 0 ? i2 : i2 + 1;
    }

    public int getTokenLineNr() {
        return this._tokenInputRow;
    }

    public JsonLocation getTokenLocation() {
        return new JsonLocation(_getSourceReference(), -1, getTokenCharacterOffset(), getTokenLineNr(), getTokenColumnNr());
    }

    public boolean hasTextCharacters() {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == JsonToken.VALUE_STRING) {
            return true;
        }
        if (jsonToken == JsonToken.FIELD_NAME) {
            return this._nameCopied;
        }
        return false;
    }

    public boolean isClosed() {
        return this._closed;
    }

    public boolean isNaN() {
        if (this._currToken != JsonToken.VALUE_NUMBER_FLOAT || (this._numTypesValid & 8) == 0) {
            return false;
        }
        double d2 = this._numberDouble;
        return Double.isNaN(d2) || Double.isInfinite(d2);
    }

    @Deprecated
    public boolean loadMore() {
        return false;
    }

    @Deprecated
    public void loadMoreGuaranteed() {
        if (!loadMore()) {
            _reportInvalidEOF();
        }
    }

    public void overrideCurrentName(String str) {
        JsonReadContext jsonReadContext = this._parsingContext;
        JsonToken jsonToken = this._currToken;
        if (jsonToken == JsonToken.START_OBJECT || jsonToken == JsonToken.START_ARRAY) {
            jsonReadContext = jsonReadContext.getParent();
        }
        try {
            jsonReadContext.setCurrentName(str);
        } catch (IOException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public JsonParser overrideStdFeatures(int i2, int i3) {
        int i4 = this._features;
        int i5 = (i2 & i3) | ((~i3) & i4);
        int i6 = i4 ^ i5;
        if (i6 != 0) {
            this._features = i5;
            _checkStdFeatureChanges(i5, i6);
        }
        return this;
    }

    public IllegalArgumentException reportInvalidBase64Char(Base64Variant base64Variant, int i2, int i3) {
        return reportInvalidBase64Char(base64Variant, i2, i3, (String) null);
    }

    public final JsonToken reset(boolean z2, int i2, int i3, int i4) {
        return (i3 >= 1 || i4 >= 1) ? resetFloat(z2, i2, i3, i4) : resetInt(z2, i2);
    }

    public final JsonToken resetAsNaN(String str, double d2) {
        this._textBuffer.resetWithString(str);
        this._numberDouble = d2;
        this._numTypesValid = 8;
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    public final JsonToken resetFloat(boolean z2, int i2, int i3, int i4) {
        this._numberNegative = z2;
        this._intLength = i2;
        this._fractLength = i3;
        this._expLength = i4;
        this._numTypesValid = 0;
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    public final JsonToken resetInt(boolean z2, int i2) {
        this._numberNegative = z2;
        this._intLength = i2;
        this._fractLength = 0;
        this._expLength = 0;
        this._numTypesValid = 0;
        return JsonToken.VALUE_NUMBER_INT;
    }

    public void setCurrentValue(Object obj) {
        this._parsingContext.setCurrentValue(obj);
    }

    @Deprecated
    public JsonParser setFeatureMask(int i2) {
        int i3 = this._features ^ i2;
        if (i3 != 0) {
            this._features = i2;
            _checkStdFeatureChanges(i2, i3);
        }
        return this;
    }

    public Version version() {
        return PackageVersion.VERSION;
    }

    public final int _decodeBase64Escape(Base64Variant base64Variant, int i2, int i3) {
        if (i2 == 92) {
            char _decodeEscaped = _decodeEscaped();
            if (_decodeEscaped <= ' ' && i3 == 0) {
                return -1;
            }
            int decodeBase64Char = base64Variant.decodeBase64Char((int) _decodeEscaped);
            if (decodeBase64Char >= 0 || decodeBase64Char == -2) {
                return decodeBase64Char;
            }
            throw reportInvalidBase64Char(base64Variant, _decodeEscaped, i3);
        }
        throw reportInvalidBase64Char(base64Variant, i2, i3);
    }

    public JsonReadContext getParsingContext() {
        return this._parsingContext;
    }

    public IllegalArgumentException reportInvalidBase64Char(Base64Variant base64Variant, int i2, int i3, String str) {
        String str2;
        StringBuilder sb;
        if (i2 <= 32) {
            str2 = String.format("Illegal white space character (code 0x%s) as character #%d of 4-char base64 unit: can only used between units", new Object[]{Integer.toHexString(i2), Integer.valueOf(i3 + 1)});
        } else if (base64Variant.usesPaddingChar(i2)) {
            str2 = "Unexpected padding character ('" + base64Variant.getPaddingChar() + "') as character #" + (i3 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else {
            if (!Character.isDefined(i2) || Character.isISOControl(i2)) {
                sb = new StringBuilder("Illegal character (code 0x");
            } else {
                sb = new StringBuilder("Illegal character '");
                sb.append((char) i2);
                sb.append("' (code 0x");
            }
            sb.append(Integer.toHexString(i2));
            sb.append(") in base64 content");
            str2 = sb.toString();
        }
        if (str != null) {
            str2 = a.h(str2, ": ", str);
        }
        return new IllegalArgumentException(str2);
    }
}
