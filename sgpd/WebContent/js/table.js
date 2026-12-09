var rowSelected;

function e_onOver(row, value) {
	if(rowSelected != value && row.className != 'tab_row_selected')
		row.className='tab_row_over';
}

function e_onOut(row, value) {
	if(rowSelected != value && row.className != 'tab_row_selected')
		row.className='tab_row_normal';
}

function e_onClick(row, value) {
	rows = row.parentNode.rows;
	for(i=0; i<rows.length; i++)
		rows[i].className='tab_row_normal';
	
	row.className='tab_row_selected';
	rowSelected = value;
	
	row.cells[row.cells.length - 1].lastChild.onclick();
}

function verifySelection(value) {
	for(i=0; i<document.links.length; i++) {
		var txt = document.links[i].innerText ? document.links[i].innerText : document.links[i].text;
		if(txt == 'XselectedX') {
			document.links[i].parentNode.parentNode.className='tab_row_selected';
			rowSelected = value;
		}
	}
}

function findName(name) {
	for(i=0; i<document.forms.length; i++) {
		var obj = document.getElementById(document.forms[i].name + ':' + name);
		if(obj)
			return document.forms[i].name + ':' + name;
	}
}

function findObject(name) {
	return document.getElementById(findName(name));
}

function hideModalPanel(name) {
	Richfaces.hideModalPanel(findName(name));
}

function showModalPanel(name) {
	Richfaces.showModalPanel(findName(name));
}
