import java.beans.*;

public class BeanIntrospectionExample {
    public static void main(String[] args) throws IntrospectionException {
        BeanInfo info = Introspector.getBeanInfo(Person.class);

        // Get PropertyDescriptors
        PropertyDescriptor[] properties = info.getPropertyDescriptors();

        for (PropertyDescriptor pd : properties) {
            System.out.println("Property Name: " + pd.getName());
        }
    }
}
