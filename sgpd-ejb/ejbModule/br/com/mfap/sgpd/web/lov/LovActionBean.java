package br.com.mfap.sgpd.web.lov;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Remove;
import javax.ejb.Stateful;
import javax.faces.component.UIParameter;
import javax.faces.event.ActionEvent;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Begin;
import org.jboss.seam.annotations.Destroy;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;

@Stateful @Name("lov") @Scope(ScopeType.CONVERSATION)
public class LovActionBean implements LovAction {
	@PersistenceContext
	private EntityManager em;
	
	private Class entity;
	private HashMap hmFilter;
	private List filterList;
	
	private String orderBy;
	
	public LovActionBean() { }
	
	public HashMap getHmFilter() {
		if(hmFilter == null)
			hmFilter = new HashMap();
		
		return hmFilter;
	}
	
	public void setHmFilter(HashMap hmFilter) {
		this.hmFilter = hmFilter;
	}

	@Begin(join=true)
	public void reset(ActionEvent evt) throws Exception {
		UIParameter param = (UIParameter) evt.getComponent().getChildren().get(0);
		
		entity = Class.forName((String) param.getValue());
		
		if(evt.getComponent().getChildren().size() > 1) {
			param = (UIParameter) evt.getComponent().getChildren().get(1);
			orderBy = (String) param.getValue();
		} else {
			orderBy = null;
		}
		
		hmFilter = new HashMap();
		filterList = null;
	}
	
	public void filter() {
		Session session = (Session) em.getDelegate();
		Criteria criteria = session.createCriteria(entity);
		
		for(Object o : hmFilter.keySet()) {
			String prop = (String) o;
			Object value = hmFilter.get(prop);
			
			if(prop.contains(":")) {
				String s[] = prop.split(":");
				prop = s[0];
				String method = s[1];
				
				LovFormaters f = new LovFormaters();
				try {
					value = f.getClass().getMethod(method, value.getClass()).invoke(f, value);
				} catch(Exception e) {
					e.printStackTrace();
				}
			}
			
			if(value != null && ! value.toString().equals(""))
				criteria.add(Restrictions.ilike(prop, value + "%"));
		}
		
		if(orderBy != null) {
			for(String order : orderBy.split(",")) {
				criteria.addOrder(Order.asc(order));
			}
		}
		
		filterList = criteria.list();
	}
	
	public List getFilterList() {
		return filterList;
	}

	@Destroy @Remove
	public void destroy() { }
}
