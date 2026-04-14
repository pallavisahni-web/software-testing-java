package com.software.testingjava.module04_mockito;

import com.software.testingjava.domain.Customer;
import com.software.testingjava.domain.Order;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import java.util.List;
import java.util.ArrayList;
import com.software.testingjava.domain.OrderItem;
class OverMockedExerciseTest {

    // EXERCISE: This test suffers from the Over-Mocking anti-pattern (mocking value objects).
    // Strip out all the Mockito calls and replace them with standard new Order() and new Customer() calls.

    @Test
   // @Disabled("Remove this to start the exercise")
    void shouldReportCustomerNameFromOrder() {
        // Arrange
       /* Order mockedOrder = mock(Order.class);
        Customer mockedCustomer = mock(Customer.class);


        when(mockedCustomer.getName()).thenReturn("Alice");
        when(mockedOrder.getCustomer()).thenReturn(mockedCustomer);
        
        // Act
        String name = mockedOrder.getCustomer().getName();
        
        // Assert
        assertEquals("Alice", name);
*/



            // Arrange
            Customer customer = new Customer("1", "Alice", "alice@example.com", true);

            List<OrderItem> items = new ArrayList<>(); // dummy data

            Order order = new Order("101", customer, items);

            // Act
            String name = order.getCustomer().getName();

            // Assert
            assertEquals("Alice", name);


    }
}
