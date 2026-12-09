var is_gecko = /gecko/i.test(navigator.userAgent);
var is_ie    = /MSIE/.test(navigator.userAgent);

function trim(s) {
  if (s == null) {
    return '';
  } else {
    s = new String(s);
    return s.replace(/^\s*(\b.*\b|)\s*$/, "$1");
  }
}

/*
 *	TextField Field
 */
function TextField(filedName) {
	this.field = document.getElementById(filedName);
    this.field.obj = this;

	this.isNull = TextField_isNull;
	this.setSelectionRange = TextField_setSelectionRange;
	this.getSelectionStart = TextField_getSelectionStart;
	this.getSelectionEnd = TextField_getSelectionEnd;
}

function TextField_isNull() {
	if (trim(this.field.value).length <= 0) {
		return true;
	} else {
		return false;
	}
}

function TextField_setSelectionRange(start, end) {
	if (is_gecko) {
		this.field.setSelectionRange(start, end);
	} else {
		var range = this.field.createTextRange();
		range.collapse(true);
		range.moveStart("character", start);
		range.moveEnd("character", end - start);
		range.select();
	}
};

function TextField_getSelectionStart() {
	if (is_gecko)
		return this.field.selectionStart;

	var range = document.selection.createRange().duplicate();
	range.setEndPoint('StartToEnd', range);
	return range.getBookmark().charCodeAt(2) - 2;
}

function TextField_getSelectionEnd() {
	if (is_gecko)
		return this.field.selectionEnd;
	var range = document.selection.createRange();
	var isCollapsed = range.compareEndPoints("StartToEnd", range) == 0;
	if (!isCollapsed)
		range.collapse(false);
	var b = range.getBookmark();
	return b.charCodeAt(2) - 2;
}
