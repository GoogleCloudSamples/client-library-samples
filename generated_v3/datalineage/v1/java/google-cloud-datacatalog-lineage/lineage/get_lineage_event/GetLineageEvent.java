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

package com.google.cloud.datacatalog.lineage.v1;

// [START datalineage_v1_lineage_lineageevent_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.datacatalog.lineage.v1.LineageClient;
import com.google.cloud.datacatalog.lineage.v1.LineageEvent;
import com.google.cloud.datacatalog.lineage.v1.LineageEventName;

public class GetLineageEvent {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String processId = "example-process-id";
    String runId = "example-run-id";
    String lineageEventId = "example-lineage-event-id";
    getLineageEvent(projectId, locationId, processId, runId, lineageEventId);
  }

  public static void getLineageEvent(
      String projectId,
      String locationId,
      String processId,
      String runId,
      String lineageEventId)
      throws Exception {
    try (LineageClient client = LineageClient.create()) {
      String name =
          LineageEventName.of(projectId, locationId, processId, runId, lineageEventId).toString();
      try {
        LineageEvent response = client.getLineageEvent(name);
        System.out.println("Lineage event retrieved: " + response.getName());
      } catch (NotFoundException e) {
        System.err.println(
            "Error: Check that the lineage event exists and the ID is correct: " + e.getMessage());
      } catch (ApiException e) {
        System.err.println(
            "Error: GetLineageEvent request failed for lineage event "
                + lineageEventId
                + " in run "
                + runId
                + ", process "
                + processId
                + ", location "
                + locationId
                + ", project "
                + projectId
                + ": "
                + e.getMessage());
      }
    }
  }
}
// [END datalineage_v1_lineage_lineageevent_get]