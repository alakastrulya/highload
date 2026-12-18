package com.eda.orderservice.replication;

import java.util.List;
import java.util.Map;

public record ReadResult(String source, String note, List<Map<String, Object>> rows) { }
