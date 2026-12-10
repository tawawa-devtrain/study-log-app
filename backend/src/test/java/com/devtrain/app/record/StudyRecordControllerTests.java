package com.devtrain.app.record;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(StudyRecordController.class)
class StudyRecordControllerTests {

	@Autowired
	private MockMvc mockMvc;
	@MockitoBean
	private StudyRecordRepository repository;

	@Test
	void createReturns201WithSavedRecord() throws Exception {
		// 準備: save が呼ばれたら、id=1 が振られた記録を返すようにする
		StudyRecord saved = new StudyRecord(LocalDate.of(2026, 12, 9), "数学", 45);
		ReflectionTestUtils.setField(saved, "id", 1L);
		when(repository.save(any(StudyRecord.class))).thenReturn(saved);

		// 実行と確認
		mockMvc.perform(post("/api/records")
					.contentType(MediaType.APPLICATION_JSON)
					.content("""
						{"studiedOn": "2026-12-09", "subject": "数学", "minutes": 45}
						"""))
			.andExpect(status().isCreated())
			.andExpect(header().string("Location", "/api/records/1"))
			.andExpect(jsonPath("$.id").value(1))
			.andExpect(jsonPath("$.subject").value("数学"))
			.andExpect(jsonPath("$.minutes").value(45))
			.andExpect(jsonPath("$.studiedOn").value("2026-12-09"));
	}

	@Test
	void minutes1IsAccepted() throws Exception {
	// 準備: save に渡されたものを、そのまま返す
	when(repository.save(any(StudyRecord.class))).thenAnswer(inv -> inv.getArgument(0));

	// 実行と確認: 下限ちょうどの 1 は、保存できる
	mockMvc.perform(post("/api/records")
					.contentType(MediaType.APPLICATION_JSON)
					.content("""
						{"studiedOn": "2026-12-09", "subject": "数学", "minutes": 1}
						"""))
		.andExpect(status().isCreated())
		.andExpect(jsonPath("$.minutes").value(1));
	}

	@Test
	void minutes600IsAccepted() throws Exception {
	// 準備: save に渡されたものを、そのまま返す
	when(repository.save(any(StudyRecord.class))).thenAnswer(inv -> inv.getArgument(0));

	// 実行と確認: 上限ちょうどの 600 は、保存できる
	mockMvc.perform(post("/api/records")
					.contentType(MediaType.APPLICATION_JSON)
					.content("""
						{"studiedOn": "2026-12-09", "subject": "数学", "minutes": 600}
						"""))
		.andExpect(status().isCreated())
		.andExpect(jsonPath("$.minutes").value(600));
	}

	@Test
	void blankSubjectReturns400() throws Exception {
		// subject=null
		mockMvc.perform(post("/api/records")
					.contentType(MediaType.APPLICATION_JSON)
					.content("""
						{"studiedOn": "2026-12-09", "subject": "", "minutes": 45}
						"""))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].field").value("subject"));

		// minutes=0
		mockMvc.perform(post("/api/records")
					.contentType(MediaType.APPLICATION_JSON)
					.content("""
						{"studiedOn": "2026-12-09", "subject": "数学", "minutes": 0}
						"""))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].field").value("minutes"));
		
		// minutes=601
		mockMvc.perform(post("/api/records")
					.contentType(MediaType.APPLICATION_JSON)
					.content("""
						{"studiedOn": "2026-12-09", "subject": "数学", "minutes": 601}
						"""))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].field").value("minutes"));
		
		// studiedOn=null
		mockMvc.perform(post("/api/records")
					.contentType(MediaType.APPLICATION_JSON)
					.content("""
						{"studiedOn": "", "subject": "数学", "minutes": 45}
						"""))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].field").value("studiedOn"));

		// 入力がダメなら、保存まで進んでいないこと
		verify(repository, never()).save(any());
	}
}