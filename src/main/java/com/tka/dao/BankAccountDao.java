
package com.tka.dao;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.LogicalExpression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.PropertyProjection;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.SimpleExpression;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;

public class BankAccountDao {
	String msg = "";
	Transaction tr = null;
	BankAccount bankAccount = null;
	
	public String createAccount(BankAccount account) {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		try {
            tr = session.beginTransaction();
			session.save(account);
			tr.commit();
			msg = "Account Created Successfully !!";
		} catch (Exception e) {
			e.printStackTrace();
			msg = "Something went wrong";
		} finally {
			session.close();
		}
		return msg;
	}

	public BankAccount showAccount(int id) {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		try {
	        bankAccount = session.get(BankAccount.class, id);
	        if (bankAccount == null) {
	            System.out.println("No account found with ID: " + id);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    	System.out.println("Something went wrong.");
	    } finally {
	        session.close(); 
	    }
		return bankAccount;
	}

	public String deleteAccount(int id) {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		tr = session.beginTransaction();
		try {
			 bankAccount = session.get(BankAccount.class, id);
			if (bankAccount != null) {
	            session.delete(bankAccount);
	            msg = "Account deleted Successfully !!";
	        } else {
	            msg = "No account found with ID: " + id;
	        }
			tr.commit();
		} catch (Exception e) {
			if (tr != null) tr.rollback(); 
	        e.printStackTrace();
	        msg = "Something went wrong";
		}
		finally {
			session.close();
		}
		return msg;

	}

	public String updateAccount(int id, String newName, double newBalance) {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		tr = session.beginTransaction();
		try
		{
		    
			bankAccount = session.get(BankAccount.class, id);
			
			if (bankAccount != null) {
				  bankAccount.setAccountHolderName(newName);
		            bankAccount.setBalence(newBalance);
	            session.update(bankAccount);
	            tr.commit();
	            msg = "Account Updated Successfully !!";
	        } else {
	            msg = "No account found with ID: " + id;
	        }
		} catch (Exception e) {
			if (tr != null) tr.rollback(); 
	        e.printStackTrace();
	        msg = "Something went wrong";
		}
		finally {
			session.close();
		}
		
		return msg;
	}

	public List<BankAccount> multipleIds() {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		List<BankAccount> accounts = session.byMultipleIds(BankAccount.class).multiLoad(1,3,7);
		session.close();

		return accounts;
	}

	public List<BankAccount> getAll() {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAccount.class);
		List<BankAccount> list = criteria.list();
		session.close();

		return list;
	}

	public List<BankAccount> getByOrder() {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAccount.class);
		criteria.addOrder(Order.asc("accHolderName"));
		List<BankAccount> list = criteria.list();
		session.close();

		return list;
	}

	public List<BankAccount> getPagination() {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAccount.class);
		criteria.setMaxResults(3);
		List<BankAccount> list = criteria.list();
		session.close();

		return list;
	}

	public List<BankAccount> getPaginationSpec() {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAccount.class);
		criteria.setFirstResult(2);
		criteria.setMaxResults(3);
		List<BankAccount> list = criteria.list();
		session.close();
		return list;
	}

	public List<BankAccount> getPaginationbtm() {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAccount.class);
		criteria.addOrder(Order.desc("accHolderName"));
		criteria.setFirstResult(2);
		criteria.setMaxResults(3);
		List<BankAccount> list = criteria.list();
		session.close();
		return list;
	}

	public List<Object[]> getSpecColms() {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAccount.class);
		PropertyProjection name = Projections.property("accHolderName");
		PropertyProjection balance = Projections.property("balance");
		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(name);
		projectionList.add(balance);
		criteria.setProjection(projectionList);
		List<Object[]> list = criteria.list();
		session.close();
		return list;
	}

	public List<String> getSingleColm() {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAccount.class);
		PropertyProjection name = Projections.property("accHolderName");
		criteria.setProjection(name);
		List<String> list = criteria.list();
		session.close();
		return list;
	}

	public List<BankAccount> filterData() {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAccount.class);
//		SimpleExpression gt = Restrictions.gt("balance", 500d);
//		criteria.add(gt);
		
//		Criterion in = Restrictions.in("balance", 10000d,20000d);
//		criteria.add(in);
		
//		SimpleExpression eq = Restrictions.eq("accHolderName", "Yogita Darekar");
//		SimpleExpression eq2 = Restrictions.eq("balance", 200000d);
//		LogicalExpression and = Restrictions.and(eq, eq2);
//		criteria.add(and);
		
//		Criterion between = Restrictions.between("balance", 10000d,20000d);
//		criteria.add(between);
		
//		SimpleExpression like = Restrictions.like("accHolderName", "P%");
//		criteria.add(like);
		
		SimpleExpression like = Restrictions.like("accHolderName", "%r");
		criteria.add(like);

		
		List<BankAccount> list = criteria.list();
		session.close();
		return list;
	}

	public List<Object[]> task() {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAccount.class);
		PropertyProjection id = Projections.property("id");
		PropertyProjection name = Projections.property("accHolderName");
		PropertyProjection balance = Projections.property("balance");
		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(id);
		projectionList.add(name);
		projectionList.add(balance);
		criteria.setProjection(projectionList);
		SimpleExpression gt = Restrictions.gt("balance", 900d);
		criteria.add(gt);
		
		List<Object[]> list = criteria.list();
		session.close();
		return list;
	}
}



