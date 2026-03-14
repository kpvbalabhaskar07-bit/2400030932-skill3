package com.inventory.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import com.inventory.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args){

        SessionFactory factory=HibernateUtil.getSessionFactory();

        Session session=factory.openSession();

        sortProductsByPriceAscending(session);
        sortProductsByPriceDescending(session);
        sortProductsByQuantityDescending(session);

        getFirstThreeProducts(session);
        getNextThreeProducts(session);

        countTotalProducts(session);

        findMinMaxPrice(session);

        filterProductsByPriceRange(session,20.0,100.0);

        findProductsStartingWith(session,"D");

        session.close();
        factory.close();
    }
}