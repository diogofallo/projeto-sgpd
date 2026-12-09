function MaskField(fieldName, psFormat, psPattern, psMatch) {
	this.base = TextField;
	this.base(fieldName);

    this.sFormat = psFormat;
	this.sMatch = psMatch;
    this.field.maxLength = psFormat.length;
    this.sFormatPattern = psPattern;

	this.alterar = this.field.value.length == this.field.maxLength;

    this.myRegExp = new RegExp(this.sMatch, 'i');

    this.specialCharRegExp = new RegExp('\\W', 'gi');
    this.formatInputMask = MaskField_formatInputMask;
    this.formatInput = MaskField_formatInput;
    this.field.onkeyup = new Function("e", "this.obj.formatInputMask(e);");
    this.field.onblur = new Function("this.formatInput();");

    this.vsSeparators = this.sFormat.match(this.specialCharRegExp);
}

function MaskField_formatInput() {
	alert("OK");
	
	var vsFormat = this.sFormat.match(this.sFormatPattern);
	var sCleanValue = formElement.value.replace(this.specialCharRegExp,"");
	
	while(this.specialCharRegExp.test(sCleanValue))
		sCleanValue = sCleanValue.replace(this.specialCharRegExp,"");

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
	alert("ret: " + sFormattedValue + sRestValue);
}

function MaskField_formatInputMask(pEvent) {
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
    if (((eCode == 8) &&(eCode < 41)) ||
        ((eCode > 43) && (eCode < 47))||
		((eCode > 34) && (eCode < 41))||
        ((eCode > 111) && (eCode < 124))||
        (eCode == 127) ||
        ((eCode > 128) && (eCode < 138)) ||
        ((eCode > 138) && (eCode < 161)) ||
        (eCode > 254))
        return;

	var pos = this.getSelectionStart();

	if(! this.myRegExp.test(newChar)) {
		formElement.value = formElement.value.replace(newChar.toLowerCase(), "").replace(newChar.toUpperCase(), "");
	}

	if(pos < formElement.value.length && eCode != 0 && formElement.value.length == this.field.maxLength && this.alterar) {
		if(this.myRegExp.test(newChar)) {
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
	var sCleanValue = formElement.value.replace(this.specialCharRegExp,"");
	
	while(this.specialCharRegExp.test(sCleanValue))
		sCleanValue = sCleanValue.replace(this.specialCharRegExp,"");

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

	if(this.myRegExp.test(newChar)) {
		formElement.value = sFormattedValue + sRestValue;
		if(pos == formElement.value.length - 1 && formElement.value.length < this.field.maxLength) {
			if(sRestValue.length > 0) {
				pos--;
			}
			this.setSelectionRange(pos + 1, pos + 1);
		} else {
			this.setSelectionRange(pos, pos);
		}
	}

	this.alterar = formElement.value.length == this.field.maxLength;
}
