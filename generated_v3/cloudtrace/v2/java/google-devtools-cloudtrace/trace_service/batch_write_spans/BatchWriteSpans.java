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

// [START cloudtrace_v2_traceservice_batch_write_spans]
import com.google.cloud.trace.v2.TraceServiceClient;
import com.google.devtools.cloudtrace.v2.Span;
import com.google.devtools.cloudtrace.v2.TruncatableString;
import com.google.protobuf.Timestamp;
import java.time.Instant;
import java.util.Collections;
import java.util.List;

public class BatchWriteSpans {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    batchWriteSpans(projectId);
  }

  public static void batchWriteSpans(String projectId) throws Exception {
    try (TraceServiceClient client = TraceServiceClient.create()) {
      String name = "projects/" + projectId;

      String traceId = "0af7651916cd43dd8448eb211c80319c";
      String spanId = "b7ad6b7169203331";
      Instant now = Instant.now();

      Span span =
          Span.newBuilder()
              .setName(String.format("projects/%s/traces/%s/spans/%s", projectId, traceId, spanId))
              .setSpanId(spanId)
              .setDisplayName(
                  TruncatableString.newBuilder().setValue("example-operation").build())
              .setStartTime(
                  Timestamp.newBuilder()
                      .setSeconds(now.getEpochSecond())
                      .setNanos(now.getNano())
                      .build())
              .setEndTime(
                  Timestamp.newBuilder()
                      .setSeconds(now.plusSeconds(1).getEpochSecond())
                      .setNanos(now.getNano())
                      .build())
              .build();
      List<Span> spans = Collections.singletonList(span);

      client.batchWriteSpans(name, spans);
      System.out.printf("Successfully sent batch write spans for %s%n", name);
    }
  }
}
// [END cloudtrace_v2_traceservice_batch_write_spans]