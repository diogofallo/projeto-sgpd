/*
 *	CpfField
 */
function CpfField(fieldName) {
	this.base = NumberMaskField;
	this.base(fieldName, 'www.www.www-ww', '^(\\w\\w\\w).(\\w\\w\\w).(\\w\\w\\w)-(\\w\\w)$');
}