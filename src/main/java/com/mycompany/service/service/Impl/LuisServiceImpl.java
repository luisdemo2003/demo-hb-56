package com.mycompany.service.service.Impl;

import com.mycompany.service.entity.Department;
import com.mycompany.service.entity.Employee;
import com.mycompany.service.entity.Manager;
import com.mycompany.service.model.Emp;
import com.mycompany.service.service.LuisService;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class LuisServiceImpl implements LuisService {

    @Override
    public void oneMany() {
        try (SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();
             Session session = sessionFactory.openSession()) {

            session.beginTransaction();


            Department dept = new Department();
            dept.setName("Engineering");

            Manager emp1 = new Manager();
            emp1.setName("Alice");
            emp1.setDepartment(dept); // Set the back-reference

            Manager emp2 = new Manager();
            emp2.setName("Pedro");
            emp2.setDepartment(dept); // Set the back-reference

            dept.getManagers().add(emp1);
            dept.getManagers().add(emp2);

            session.save(dept); // Cascades the save to emp1


            session.getTransaction().commit();
            session.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public  List<Employee>  criteriaAll() {
        List<Employee> results= new ArrayList<>();
        try (SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();
             Session session = sessionFactory.openSession()) {

            CriteriaBuilder cb = session.getCriteriaBuilder();

            // 2. Create a CriteriaQuery instance for the desired entity type
            CriteriaQuery<Employee> cr = cb.createQuery(Employee.class);

            // 3. Define the root entity from which the query will start
            Root<Employee> root = cr.from(Employee.class);

            // 4. Set the query's selection and criteria (conditions)
            //cr.select(root).where(cb.equal(root.get("id"), id));

            // 5. Create a typed query and execute
            Query query = session.createQuery(cr);
            results = query.getResultList();
            session.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return results;
    }



    @Override
    public  List<Employee>  criteriaSearch(int id) {
        List<Employee> results= new ArrayList<>();
        try (SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();
             Session session = sessionFactory.openSession()) {

            CriteriaBuilder cb = session.getCriteriaBuilder();

            // 2. Create a CriteriaQuery instance for the desired entity type
            CriteriaQuery<Employee> cr = cb.createQuery(Employee.class);

            // 3. Define the root entity from which the query will start
            Root<Employee> root = cr.from(Employee.class);

            // 4. Set the query's selection and criteria (conditions)
            cr.select(root).where(cb.equal(root.get("id"), id));

            // 5. Create a typed query and execute
            Query query = session.createQuery(cr);
            results = query.getResultList();
            session.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
      return results;
    }

    @Override
    public void createEmployee( Emp emp){
        try (SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();
             Session session = sessionFactory.openSession()) {

            session.beginTransaction();
            Employee employee = new Employee();
            employee.setName(emp.getName());
            session.save(employee);

            session.getTransaction().commit();
            session.close();
            System.out.println("Employee saved with ID: " + employee.getId());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}