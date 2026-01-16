package org.example.collectioncodes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class ImplementsIntializeAndDisposaBean implements InitializingBean, DisposableBean {
    private String name;
    private String  lastName;

    @Override
    public void destroy() throws Exception {

        System.out.println("This is Init Method...");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("This is desatroy Method.....");
    }

    @Override
    public String toString() {
        return "ImplementsIntializeAndDisposaBean{" +
                "name::" + name + "\n" +
                "lastName::" + lastName + '\'' +
                '}';
    }
}
