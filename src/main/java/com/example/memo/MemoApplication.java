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
		ConfigurableApplicationContext context = SpringApplication.run(MemoApplication.class, args);

		for (String name : context.getBeanDefinitionNames()) {
			System.out.println(name);
		}
		System.out.println(context.getBeanFactory().getBeanDefinition("memoCheck"));

		Object repository = context.getBean("memoRepository");

		System.out.println(repository.getClass());
		System.out.println(repository instanceof MemoRepository);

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
