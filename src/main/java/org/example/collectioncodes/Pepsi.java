package org.example.collectioncodes;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class Pepsi {
    int id;
        private String name;

        public Pepsi(int id, String name) {
            this.id = id;
            this.name = name;
        }
        @PostConstruct
        public void init(){
            System.out.println("This is init method...");
        }
        @PreDestroy
        public void destroy(){
            System.out.println("This is destroy Method....");
        }

        @Override
        public String toString() {
            return "Pepsi{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    '}';
        }
    }

