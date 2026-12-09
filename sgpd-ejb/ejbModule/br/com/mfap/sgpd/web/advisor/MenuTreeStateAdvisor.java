package br.com.mfap.sgpd.web.advisor;

import org.jboss.seam.Component;
import org.richfaces.component.UITree;

import br.com.mfap.sgpd.menu.model.Menu;

public class MenuTreeStateAdvisor implements org.richfaces.component.state.TreeStateAdvisor {

	public Boolean adviseNodeOpened(UITree tree) {
		Menu item = (Menu) tree.getRowData(tree.getRowKey());
		Menu sel = (Menu) Component.getInstance("menu");
		
		if(item != null || sel != null) {
			return find(item, sel);
		}
		
		return Boolean.FALSE;
	}
	
	private Boolean find(Menu item, Menu sel) {
		if(item == null || sel == null) {
			return Boolean.FALSE;
		} else if(item.getNome().equals(sel.getNome())) {
			return Boolean.TRUE;
		} else {
			if(item.getChildrenList() != null && item.getChildrenList().size() > 0) {
				for(Menu m : item.getChildrenList()) {
					if(find(m, sel).booleanValue()) {
						return Boolean.TRUE;
					}
				}
			}
			
			return Boolean.FALSE;
		}
	}

	public Boolean adviseNodeSelected(UITree tree) {
		return null;
	}

}
