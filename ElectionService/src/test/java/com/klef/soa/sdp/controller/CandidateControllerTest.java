
package com.klef.soa.sdp.controller;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Collections;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.klef.soa.sdp.dto.CandidateResponse;
import com.klef.soa.sdp.service.CandidateService;

@WebMvcTest(CandidateController.class)
class CandidateControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CandidateService service;

    // Test 1: Get all candidates
    @Test
    void testGetAllCandidates() throws Exception {

        when(service.getAllCandidates())
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/candidate/all"))
                .andExpect(status().isOk());

        verify(service, times(1)).getAllCandidates();
    }

    // Test 2: Get candidate by ID
    @Test
    void testGetCandidateById() throws Exception {

        CandidateResponse response = mock(CandidateResponse.class);

        when(service.getCandidateById(1L))
                .thenReturn(response);

        mockMvc.perform(get("/candidate/1"))
                .andExpect(status().isOk());

        verify(service, times(1)).getCandidateById(1L);
    }

    // Test 3: Delete candidate
    @Test
    void testDeleteCandidate() throws Exception {

        when(service.deleteCandidate(1L))
                .thenReturn("Candidate deleted successfully");

        mockMvc.perform(delete("/candidate/1"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "Candidate deleted successfully"));

        verify(service, times(1)).deleteCandidate(1L);
    }
}
