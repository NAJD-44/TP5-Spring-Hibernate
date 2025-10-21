import org.junit.Test;
import static org.junit.Assert.*;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AppContextTest {
    @Test
    public void contextLoads() {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(util.HibernateConfig.class);
        try {
            // verify SessionFactory bean
            org.hibernate.SessionFactory sf = ctx.getBean(org.hibernate.SessionFactory.class);
            assertNotNull("SessionFactory should be available", sf);

            // verify IDao bean (raw type) - there's a single implementation ProductDaoImpl
            dao.IDao<?> daoBean = ctx.getBean(dao.IDao.class);
            assertNotNull("IDao bean should be available", daoBean);
        } finally {
            ctx.close();
        }
    }
}

