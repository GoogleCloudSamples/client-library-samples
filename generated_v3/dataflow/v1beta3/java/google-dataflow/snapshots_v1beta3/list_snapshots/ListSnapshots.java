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

package com.google.dataflow.v1beta3;

// [START dataflow_v1beta3_snapshotsv1beta3_snapshots_list]
import com.google.api.gax.rpc.ApiException;
import com.google.dataflow.v1beta3.ListSnapshotsRequest;
import com.google.dataflow.v1beta3.ListSnapshotsResponse;
import com.google.dataflow.v1beta3.Snapshot;
import com.google.dataflow.v1beta3.SnapshotsV1Beta3Client;
import java.io.IOException;

public class ListSnapshots {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String jobId = "example-job-id";
    listSnapshots(projectId, locationId, jobId);
  }

  public static void listSnapshots(String projectId, String locationId, String jobId)
      throws Exception {
    try (SnapshotsV1Beta3Client client = SnapshotsV1Beta3Client.create()) {
      ListSnapshotsRequest request =
          ListSnapshotsRequest.newBuilder()
              .setProjectId(projectId)
              .setLocation(locationId)
              .setJobId(jobId)
              .build();

      ListSnapshotsResponse response = client.listSnapshots(request);

      for (Snapshot snapshot : response.getSnapshotsList()) {
        System.out.println("Snapshot ID: " + snapshot.getId());
        System.out.println("Snapshot State: " + snapshot.getState());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListSnapshots request failed for job "
              + jobId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create SnapshotsV1Beta3Client: " + e.getMessage());
    }
  }
}
// [END dataflow_v1beta3_snapshotsv1beta3_snapshots_list]