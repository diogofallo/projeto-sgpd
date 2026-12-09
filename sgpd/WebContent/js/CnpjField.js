/*
 *	CnpjField
 */
function CnpjField(fieldName) {
	this.base = NumberMaskField;
	this.base(fieldName, 'ww.www.www/wwww-ww', '^(\\w\\w).(\\w\\w\\w).(\\w\\w\\w)/(\\w\\w\\w\\w)-(\\w\\w)$');
}