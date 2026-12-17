package com.example.memo;

import com.example.memo.repository.MemoRepository;
import com.example.memo.service.MemoService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import javax.swing.*;

@SpringBootApplication
public class MemoApplication {

	public static void main(String[] args) {
		// 실습 1 . Bean definition 확인하기. Bean definition의 상세 정보 확인하기.
		ConfigurableApplicationContext context = SpringApplication.run(MemoApplication.class, args);

		for (String name : context.getBeanDefinitionNames()) {
			System.out.println(name);
		}
		System.out.println(context.getBeanFactory().getBeanDefinition("memoCheck"));

		// 실습 1-2. repository 생성된거 확인해보기
		Object repository = context.getBean("memoRepository");

		System.out.println(repository.getClass()); // class jdk.proxy4.$Proxy126
		System.out.println(repository instanceof MemoRepository);  // true
		// 실습3 - MemoCheck 확인하기
		// run 호출 직후에 어떤 생성자가 실행됐는지 확인하기.
		// @Component 주석 해제했을때는 run호출 전후 사이에, MemoSErvice 생성이 찍힘.
		// 그리고 그 뒤에 MemoCheck도 찍힘. (서비스를 사용하기 때문에 서비스 먼저 생성)
		/*
		System.out.println("run 호출 전");
		var context = SpringApplication.run(MemoApplication.class, args);
		System.out.println("run 호출 후");

		System.out.println("등록 여부 = "
				+ context.containsBeanDefinition("memoCheck"));


		 */
		// 실습4

		MemoRepository repository2 = context.getBean(MemoRepository.class);

		MemoService a = new MemoService(repository2);
		MemoService b = new MemoService(repository2);
		System.out.println("직접 생성 = " + (a == b));

		MemoService c = context.getBean(MemoService.class);
		MemoService d = context.getBean(MemoService.class);
		System.out.println("Bean 조회 = " + (c == d));

		MemoCheck check = context.getBean(MemoCheck.class);
		System.out.println("생성자 주입 = " + (check.service == c));

	}

}


/*
	- 컴포넌트 스캔(Component Scan)
		@Component, @Service, @Repository
		등이 붙은 클래스를 자동으로 찾는 과정
	- Bean Definition
	객체를 어떻게 생성하고 관리할지 정의한 설계 정보
	- Bean
		Spring Container가 생성하고 관리하는 객체
	- Spring Container
		Bean을 생성하고 의존 관계와 생명주기를 관리하는 공간
	- 객체 생성과 의존 주입(DI)
		Spring Container가 객체를 생성하고, 해당 객체에 필요한 다른 객체를 연결해 주는 과정
 */