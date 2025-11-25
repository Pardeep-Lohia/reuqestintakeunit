package com.apoa.reuqestintakeunit;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import reactor.core.publisher.Mono;
import reactor.util.function.Tuple2;
import reactor.util.function.Tuple3;

@SpringBootTest
class ReuqestintakeunitApplicationTests {

	// @Test
	// void contextLoads() {
	// }
	@Test
	public void testMono() {
		Mono<String> m2 = Mono
		.just("Welcome to Mono!")
		// .map(String::toUpperCase)
		// .filter(s -> s.length() > 10)
		// ,zz
		;
		Mono<String> m1 = Mono
		.just("Hello, World!");
		
		// monoString.subscribe(data -> {
		// 	System.out.println("Received: " + data);
		// });
	    // Mono<Tuple2<String,String>> combinedMono = Mono.zip(m1,m2);
	    // combinedMono.subscribe(tuple -> {
	    //     String value1 = tuple.getT1();
	    //     String value2 = tuple.getT2();
	    //     System.out.println(" ZIP Value from Mono 1: " + value1);
	    //     System.out.println("ZIP Value from Mono 2: " + value2);
	    //     System.out.println(tuple);
	    // });

		// Mono<Tuple2<String, String>> monoTuple2 = m1.zipWith(m2);
		// monoTuple2.subscribe(tuple -> {
		//     String value1 = tuple.getT1();
		//     String value2 = tuple.getT2();
		//     System.out.println("ZIPWITH Value from Mono 1: " + value1);
		//     System.out.println("ZIPWITH Value from Mono 2: " + value2);
		// });
       Mono<String> resultMapMono =  m1.map(item -> item.toUpperCase());//syncronous and then returns item
	   resultMapMono.subscribe(data -> {
		   System.out.println("MAP Value: " + data);
	   });

	   Mono<String> resultFlatMapMono =  m1.flatMap(item -> Mono.just(item.toUpperCase()));//asyncronous and then it returns new mono
	   resultFlatMapMono.subscribe(data -> {
		   System.out.println("FLATMAP Value: " + data);
	   });
	}
	
	

}
