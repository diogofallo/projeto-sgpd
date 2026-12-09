
function findNamee9(name) {
	for(i=0; i<document.forms.length; i++) {
		var obj = document.getElementById(document.forms[i].name + ':' + name);
		if(obj)
			return document.forms[i].name + ':' + name;
	}
	return '';
}

function maxLength(textAreaField, limit) {
    if ((limit > 0) && (findNamee9(textAreaField) != null)){
 		var ta = document.getElementById(findNamee9(textAreaField));
    	var ml = document.getElementById(findNamee9('len_'+textAreaField));
    	var len = ta.value.length;
 		if (len > limit) {
	 	    ta.value = ta.value.substring(0, limit);
 		} else {
    		ml.innerHTML = limit - len;
    	}
    }
}

