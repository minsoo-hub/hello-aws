package com.example.boardapplication.controller;


import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@SpringBootTest
@AutoConfigureMockMvc
class HelloControllerTest {

	@Autowired
	MockMvc mockMvc;

	@DisplayName("hello world API")
	@Test
	void hello() throws Exception {
	    // given

	    // when
		ResultActions resultActions = mockMvc.perform(MockMvcRequestBuilders.get("/hello"));
		// then
		resultActions.andDo(print())
			.andExpect(MockMvcResultMatchers.status().isOk());
	    }

}