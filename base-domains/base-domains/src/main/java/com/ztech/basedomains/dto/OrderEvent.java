//This class will be used to transfer data between producer and consumer using Apache Kafka
package com.ztech.basedomains.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderEvent {
    private String message;
    private String orderStatus;
    private Order order;
}
