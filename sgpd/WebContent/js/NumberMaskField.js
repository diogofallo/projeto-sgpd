function NumberMaskField(fieldName, psFormat, psPattern) {
	this.base = TextField;
	this.base(fieldName);

    this.sFormat = psFormat;
    this.field.maxLength = psFormat.length;
    this.sFormatPattern = psPattern;

	this.alterar = this.field.value.length == this.field.maxLength;

    this.specialCharRegExp = new RegExp('\\W', 'gi');
    this.formatInputMask = NumberMaskField_formatInputMask;
    this.formatInput = NumberMaskField_formatInput;
    this.field.onkeyup = new Function("e", "this.obj.formatInputMask(e);");
    this.field.onblur = new Function("this.obj.formatInput();");

    this.vsSeparators = this.sFormat.match(this.specialCharRegExp);
}

function NumberMaskField_formatInput() {
	var vsFormat = this.sFormat.match(this.sFormatPattern);
	var sCleanValue = this.field.value;
	
	for(var i=0; i<sCleanValue.length; i++) {
		var c = sCleanValue.substr(i, 1);
		if(c > "9" || c < "0") {
			var s = sCleanValue.replace(c, "");
			if(s == sCleanValue) {
				var r = new RegExp(c, "gi");
				s = sCleanValue.replace(r, "");
			}

			sCleanValue = s;
			i=0;
		}
	}

	var iAddLength=0;
	var iPosClean=0;
	var sFormattedValue="";
	var sRestValue="";

	for (i=1;i<vsFormat.length;i++) {
		if(sCleanValue.length >= vsFormat[i].length+iAddLength) {
			sFormattedValue += sCleanValue.substr(iPosClean, vsFormat[i].length);
			if(this.vsSeparators[i-1]) {
				sFormattedValue += this.vsSeparators[i-1]
			}
			iPosClean += vsFormat[i].length;
			sRestValue = "";
		} else {
			sRestValue = sCleanValue.substr(iPosClean,sCleanValue.length);
			break;
		}

		iAddLength += vsFormat[i].length;
	}
	
	this.field.value = sFormattedValue + sRestValue;
}

function NumberMaskField_formatInputMask(pEvent) {
    var e;
    if(pEvent)
        e = pEvent;
    else
        e = event;

    var eCode = e.keyCode;
    var formElement = this.field;

	if(eCode >= 96 && eCode <= 105)
		eCode = eCode - 48;

	var newChar = String.fromCharCode(eCode);

    // ignora teclas especias
    if (((eCode <= 13) &&(eCode < 41)) ||
        ((eCode > 43) && (eCode < 47))||
		((eCode > 34) && (eCode < 41))||
        ((eCode > 111) && (eCode < 124))||
        (eCode == 127) ||
        ((eCode > 128) && (eCode < 138)) ||
        ((eCode > 138) && (eCode < 161)) ||
        (eCode > 254) || (eCode == 16) ||
		(eCode == 17))
        return;

	var pos = this.getSelectionStart();

	if(pos < formElement.value.length && eCode != 0 && formElement.value.length == this.field.maxLength && this.alterar) {
		if(newChar >= "0" || newChar <= "9") {
			var oldChar = formElement.value.substr(pos, 1);
			if(this.specialCharRegExp.test(oldChar)) {
				pos++;
				this.setSelectionRange(pos + 1, pos + 1);
			}

			if(pos < formElement.value.length) {
				var value = formElement.value.substr(0, pos);
				value += newChar;
				value += formElement.value.substr(pos + 1);

				formElement.value = value;
			}

			pos++;
		}
	}

	var vsFormat = this.sFormat.match(this.sFormatPattern);
	var sCleanValue = formElement.value;
	
	for(var i=0; i<sCleanValue.length; i++) {
		var c = sCleanValue.substr(i, 1);
		if(c > "9" || c < "0") {
			var s = sCleanValue.replace(c, "");
			if(s == sCleanValue) {
				var r = new RegExp(c, "gi");
				s = sCleanValue.replace(r, "");
			}

			sCleanValue = s;
			i=0;
		}
	}
	
	var iAddLength=0;
	var iPosClean=0;
	var sFormattedValue="";
	var sRestValue="";

	for (i=1;i<vsFormat.length;i++) {
		if(sCleanValue.length >= vsFormat[i].length+iAddLength) {
			sFormattedValue += sCleanValue.substr(iPosClean, vsFormat[i].length);
			if(this.vsSeparators[i-1]) {
				sFormattedValue += this.vsSeparators[i-1]
			}
			iPosClean += vsFormat[i].length;
			sRestValue = "";
		} else {
			sRestValue = sCleanValue.substr(iPosClean,sCleanValue.length);
			break;
		}

		iAddLength += vsFormat[i].length;
	}

	formElement.value = sFormattedValue + sRestValue;
	if(pos == formElement.value.length - 1 && formElement.value.length < this.field.maxLength) {
		if(sRestValue.length > 0) {
			pos--;
		}
		this.setSelectionRange(pos + 1, pos + 1);
	} else {
		this.setSelectionRange(pos, pos);
	}

	this.alterar = this.field.value.length == this.field.maxLength;
}
