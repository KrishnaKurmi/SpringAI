package com.example.demo.controller;

import com.example.demo.config.PromptConfig;
import com.example.demo.entity.Orders;
import com.example.demo.repository.OrdersRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Optional;

@Controller
public class OrdersController {

    @Autowired
    private OrdersRepository ordersRepository;


    private final String systemPrompt = """
            You are an e commerce support assistant.
            """;

    private ChatClient chatClient;
    public OrdersController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/order")
    @ResponseBody
    public String orderAssistant(@RequestParam String orderId, @RequestParam String question) {
        Optional<Orders> optionalOrder = ordersRepository.findById(orderId);
        String context;
        if (optionalOrder.isPresent()) {
            Orders order = optionalOrder.get();
            context = """
                    Customer Name : %s
                    Order ID : %s
                    Product : %s
                    Order Status : %s
                    Expected Delivery : %s
                    Can Cancel : %s
                    """.formatted(
                            order.getCustomerName(),
                    order.getOrderId(),
                    order.getProductName(),
                    order.getOrderStatus(),
                    order.getOrderDate(),
                    order.getCanCancel()
            );

        }
        else {
            context = """
                    No order record was found for Order ID: %s.
                    The order information is unavailable.
                    """.formatted(orderId);
        }



        String prompt = """
                
                Use the following information to answer the customer's question.

                Order Information:
                %s

                Customer Question:
                %s

                IMPORTANT:
                If the order information is unavailable, clearly inform the customer that you cannot
                provide the requested information. Never invent order details.
                """.formatted(context, question);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

    @GetMapping("/order/json")
    @ResponseBody
    public String orderAssistantFormatted(@RequestParam String orderId, @RequestParam String question) {
        Optional<Orders> optionalOrder = ordersRepository.findById(orderId);
        String context;
        if (optionalOrder.isPresent()) {
            Orders order = optionalOrder.get();
            context = """
                    Customer Name : %s
                    Order ID : %s
                    Product : %s
                    Order Status : %s
                    Expected Delivery : %s
                    Can Cancel : %s
                    """.formatted(
                            order.getCustomerName(),
                    order.getOrderId(),
                    order.getProductName(),
                    order.getOrderStatus(),
                    order.getOrderDate(),
                    order.getCanCancel()
            );

        }
        else {
            context = """
                    No order record was found for Order ID: %s.
                    The order information is unavailable.
                    """.formatted(orderId);
        }



        String prompt = """
                
                Use the following information to answer the customer's question.

                Order Information:
                %s

                Customer Question:
                %s
                
                Output Constraints:
                
                Return only a valid JSON onject
                The JSON must contain exactly these fields:
                -orderStatus || "UNKNOWN"
                -expectedDelivery || "UNKNOWN"
                -message || "Order was not found"

                IMPORTANT:
                Do Not include markdown code fences
                If the order information is unavailable, clearly inform the customer that you cannot
                provide the requested information. Never invent order details.
                """.formatted(context, question);

        return chatClient.prompt()
                .system(PromptConfig.customerSupport)
                .user(prompt)
                .call()
                .content();
    }
    @GetMapping("/order/csv")
    @ResponseBody
    public String orderAssistantFormattedCSV(@RequestParam String orderId, @RequestParam String question) {
        Optional<Orders> optionalOrder = ordersRepository.findById(orderId);
        String context;
        if (optionalOrder.isPresent()) {
            Orders order = optionalOrder.get();
            context = """
                    Customer Name : %s
                    Order ID : %s
                    Product : %s
                    Order Status : %s
                    Expected Delivery : %s
                    Can Cancel : %s
                    """.formatted(
                            order.getCustomerName(),
                    order.getOrderId(),
                    order.getProductName(),
                    order.getOrderStatus(),
                    order.getOrderDate(),
                    order.getCanCancel()
            );

        }
        else {
            context = """
                    No order record was found for Order ID: %s.
                    The order information is unavailable.
                    """.formatted(orderId);
        }



        String prompt = """
                
                Use the following information to answer the customer's question.

                Order Information:
                %s

                Customer Question:
                %s
                
                Output Constraints:
                
                Return only a valid xml object
                The xml must contain exactly these fields:
                -orderStatus || "UNKNOWN"
                -expectedDelivery || "UNKNOWN"
                -message || "Order was not found"

                IMPORTANT:
                
                If the order information is unavailable, clearly inform the customer that you cannot
                provide the requested information. Never invent order details.
                """.formatted(context, question);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
