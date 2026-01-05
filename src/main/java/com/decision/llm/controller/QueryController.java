package com.decision.llm.controller;

import com.decision.llm.service.QueryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/query")
public class QueryController {

    private final QueryService queryService;

    public QueryController(QueryService queryService) {
        this.queryService = queryService;
    }

    @PostMapping
    public ResponseEntity<String> query(@RequestParam String question) {
        return ResponseEntity.ok(queryService.query(question));
    }
}
