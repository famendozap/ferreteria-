package com.ferreteria.apigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
		System.out.println("================================================");
		System.out.println(" API Gateway Ferreteria Los Maestros iniciado");
		System.out.println(" URL base: http://localhost:8080");
		System.out.println("------------------------------------------------");
		System.out.println(" /usuarios/**, /auth/**, /roles/**   -> AUTENTICACION");
		System.out.println(" /productos/**                       -> INVENTARIO");
		System.out.println(" /despacho/**                        -> DESPACHO");
		System.out.println(" /pedidos/**                         -> PEDIDOS");
		System.out.println(" /cuenta-corriente/**                -> CUENTA-CORRIENTE");
		System.out.println("------------------------------------------------");
		System.out.println(" Eureka: http://localhost:8761");
		System.out.println("================================================");
	}
}
