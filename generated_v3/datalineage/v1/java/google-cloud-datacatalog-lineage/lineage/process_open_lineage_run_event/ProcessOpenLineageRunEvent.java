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

package com.google.cloud.datalineage.v1;

// [START datalineage_v1_lineage_process_open_lineage_run_event]
import com.google.cloud.datacatalog.lineage.v1.LineageClient;
import com.google.cloud.datacatalog.lineage.v1.ProcessOpenLineageRunEventRequest;
import com.google.cloud.datacatalog.lineage.v1.ProcessOpenLineageRunEventResponse;
import com.google.protobuf.Struct;
import com.google.protobuf.Value;
import java.io.IOException;
import java.time.Instant;
import java.util.UUID;

public class ProcessOpenLineageRunEvent {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    processOpenLineageRunEvent(projectId, locationId);
  }

  public static void processOpenLineageRunEvent(String projectId, String locationId)
      throws IOException {
    // Initialize client in try-with-resources to ensure proper cleanup
    try (LineageClient client = LineageClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      Struct run =
          Struct.newBuilder()
              .putFields(
                  "runId",
                  Value.newBuilder().setStringValue(UUID.randomUUID().toString()).build())
              .build();

      Struct job =
          Struct.newBuilder()
              .putFields(
                  "namespace", Value.newBuilder().setStringValue("example-namespace").build())
              .putFields("name", Value.newBuilder().setStringValue("example-job").build())
              .build();

      Struct openLineage =
          Struct.newBuilder()
              .putFields("eventType", Value.newBuilder().setStringValue("START").build())
              .putFields(
                  "eventTime",
                  Value.newBuilder().setStringValue(Instant.now().toString()).build())
              .putFields("run", Value.newBuilder().setStructValue(run).build())
              .putFields("job", Value.newBuilder().setStructValue(job).build())
              .putFields(
                  "producer",
                  Value.newBuilder().setStringValue("https://example.com/producer").build())
              .putFields(
                  "schemaURL",
                  Value.newBuilder()
                      .setStringValue(
                          "https://openlineage.io/spec/1-0-5/OpenLineage.json#/definitions/RunEvent")
                      .build())
              .build();

      ProcessOpenLineageRunEventRequest request =
          ProcessOpenLineageRunEventRequest.newBuilder()
              .setParent(parent)
              .setOpenLineage(openLineage)
              .build();

      ProcessOpenLineageRunEventResponse response = client.processOpenLineageRunEvent(request);
      System.out.printf("OpenLineage run event processed successfully: %s%n", response);
    }
  }
}
// [END datalineage_v1_lineage_process_open_lineage_run_event]