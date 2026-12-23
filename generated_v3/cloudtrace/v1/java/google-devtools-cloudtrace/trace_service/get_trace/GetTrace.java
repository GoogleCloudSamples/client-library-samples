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

package com.google.cloud.cloudtrace.v1;

// [START cloudtrace_v1_traceservice_trace_get]
import com.google.cloud.trace.v1.TraceServiceClient;
import com.google.devtools.cloudtrace.v1.GetTraceRequest;
import com.google.devtools.cloudtrace.v1.Trace;
import java.io.IOException;

public class GetTrace {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String traceId = "example-trace-id";
    getTrace(projectId, traceId);
  }

  public static void getTrace(String projectId, String traceId) throws IOException {
    // Initialize the client with Application Default Credentials
    try (TraceServiceClient client = TraceServiceClient.create()) {
      GetTraceRequest request =
          GetTraceRequest.newBuilder()
              .setProjectId(projectId)
              .setTraceId(traceId)
              .build();

      Trace trace = client.getTrace(request);
      System.out.println("Trace ID: " + trace.getTraceId());
      System.out.println("Project ID: " + trace.getProjectId());
      System.out.println("Spans count: " + trace.getSpansCount());
    }
  }
}
// [END cloudtrace_v1_traceservice_trace_get]