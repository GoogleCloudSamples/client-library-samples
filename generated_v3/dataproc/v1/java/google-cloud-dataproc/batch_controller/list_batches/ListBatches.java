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

package com.google.cloud.dataproc.v1;

// [START dataproc_v1_batchcontroller_batches_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataproc.v1.Batch;
import com.google.cloud.dataproc.v1.BatchControllerClient;
import com.google.cloud.dataproc.v1.BatchControllerSettings;
import java.io.IOException;

public class ListBatches {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    if (args.length >= 2) {
      projectId = args[0];
      locationId = args[1];
    }
    listBatches(projectId, locationId);
  }

  public static void listBatches(String projectId, String locationId) throws IOException {
    String parent = String.format("projects/%s/locations/%s", projectId, locationId);

    BatchControllerSettings batchControllerSettings =
        BatchControllerSettings.newBuilder()
            .setEndpoint(String.format("%s-dataproc.googleapis.com:443", locationId))
            .build();

    try (BatchControllerClient client = BatchControllerClient.create(batchControllerSettings)) {
      for (Batch batch : client.listBatches(parent).iterateAll()) {
        System.out.println(batch.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListBatches request failed for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataproc_v1_batchcontroller_batches_list]