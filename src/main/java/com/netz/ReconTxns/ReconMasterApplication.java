package com.netz.ReconTxns;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ReconMasterApplication
{
	public static void main(String[] args) 
	{
		SpringApplication.run(ReconMasterApplication.class, args);
	}
}
