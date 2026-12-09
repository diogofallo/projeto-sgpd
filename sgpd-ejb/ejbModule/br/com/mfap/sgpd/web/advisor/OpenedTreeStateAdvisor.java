package br.com.mfap.sgpd.web.advisor;

import org.richfaces.component.UITree;

public class OpenedTreeStateAdvisor implements org.richfaces.component.state.TreeStateAdvisor {

	public Boolean adviseNodeOpened(UITree tree) {
		return Boolean.TRUE;
	}

	public Boolean adviseNodeSelected(UITree tree) {
		return null;
	}

}
