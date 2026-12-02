/**
 * 
 */
/**
 * 
 */
module PooExercice {
    requires com.google.gson;
    requires java.sql;
    requires jakarta.persistence;
    requires transitive org.hibernate.orm.core;
    requires org.xerial.sqlitejdbc;
    opens taskTracker to org.hibernate.orm.core, net.bytebuddy, javassist;
    opens taskTracker.model to org.hibernate.orm.core, net.bytebuddy, javassist, java.sql, org.xerial.sqlitejdbc;
}