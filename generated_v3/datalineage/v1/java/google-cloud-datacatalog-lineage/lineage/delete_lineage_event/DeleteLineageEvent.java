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

// [START datalineage_v1_lineage_lineageevent_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.datacatalog.lineage.v1.DeleteLineageEventRequest;
import com.google.cloud.datacatalog.lineage.v1.LineageClient;
import com.google.cloud.datacatalog.lineage.v1.LineageEventName;
import java.io.IOException;

public class DeleteLineageEvent {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String processId = "example-process_id";
    String runId = "example-run_id";
    String lineageEventId = "example-lineage_event_id";
    deleteLineageEvent(projectId, locationId, processId, runId, lineageEventId);
  }

  public static void deleteLineageEvent(
      String projectId,
      String locationId,
      String processId,
      String runId,
      String lineageEventId)
      throws Exception {
    try (LineageClient client = LineageClient.create()) {
      String name =
          LineageEventName.of(projectId, locationId, processId, runId, lineageEventId).toString();
      DeleteLineageEventRequest request =
          DeleteLineageEventRequest.newBuilder().setName(name).build();

      client.deleteLineageEvent(request);
      System.out.println("Lineage event deleted: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteLineageEvent request failed for event "
              + lineageEventId
              + " in run "
              + runId
              + " in process "
              + processId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create LineageClient: " + e.getMessage());
    }
  }
}
// [END datalineage_v1_lineage_lineageevent_delete]