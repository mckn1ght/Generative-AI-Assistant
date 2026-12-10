package generativeAiAssistant_back.paginar;

import org.springframework.boot.SpringApplication;

public class TestPaginarApplication {

	public static void main(String[] args) {
		SpringApplication.from(PaginarApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
