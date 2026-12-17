package com.example.memo;

import com.example.memo.repository.MemoRepository;
import com.example.memo.service.MemoService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MemoApplication {

	public static void main(String[] args) {

		// 실습3
		System.out.println("run 호출 전");
		var context = SpringApplication.run(MemoApplication.class, args);
		System.out.println("run 호출 후");

		System.out.println("등록 여부 = "
				+ context.containsBeanDefinition("memoCheck"));

		// 실습4
		MemoRepository repository =
				context.getBean(MemoRepository.class);

		// 직접 객체 생성
		MemoService a = new MemoService(repository);
		MemoService b = new MemoService(repository);

		System.out.println("직접 생성 = " + (a == b));

		// Spring Container에서 객체 가져오기
		MemoService c = context.getBean(MemoService.class);
		MemoService d = context.getBean(MemoService.class);

		System.out.println("Bean 조회 = " + (c == d));

		// 생성자 주입으로 전달받은 객체 확인
		MemoCheck check = context.getBean(MemoCheck.class);

		System.out.println("생성자 주입 = " + (check.service == c));
	}

}
