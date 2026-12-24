// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.trace.v2;

// [START cloudtrace_v2_traceservice_span_create]
import com.google.cloud.trace.v2.TraceServiceClient;
import com.google.devtools.cloudtrace.v2.Span;
import com.google.devtools.cloudtrace.v2.SpanName;
import com.google.devtools.cloudtrace.v2.TruncatableString;
import com.google.protobuf.Timestamp;
import java.io.IOException;
import java.time.Instant;

public class CreateSpan {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    // 32-character hex string representing a 16-byte array for trace ID
    String traceId = "0123456789abcdef0123456789abcdef";
    // 16-character hex string representing an 8-byte array for span ID
    String spanId = "0123456789abcdef";
    createSpan(projectId, traceId, spanId);
  }

  public static void createSpan(String projectId, String traceId, String spanId)
      throws IOException {
    try (TraceServiceClient client = TraceServiceClient.create()) {
      String name = SpanName.of(projectId, traceId, spanId).toString();
      TruncatableString displayName =
          TruncatableString.newBuilder().setValue("example-operation").build();

      Instant now = Instant.now();
      Timestamp startTime =
          Timestamp.newBuilder()
              .setSeconds(now.getEpochSecond())
              .setNanos(now.getNano())
              .build();

      Instant later = now.plusSeconds(1);
      Timestamp endTime =
          Timestamp.newBuilder()
              .setSeconds(later.getEpochSecond())
              .setNanos(later.getNano())
              .build();

      Span span =
          Span.newBuilder()
              .setName(name)
              .setSpanId(spanId)
              .setDisplayName(displayName)
              .setStartTime(startTime)
              .setEndTime(endTime)
              .build();

      Span response = client.createSpan(span);
      System.out.println("Created span: " + response.getName());
    }
  }
}
// [END cloudtrace_v2_traceservice_span_create]