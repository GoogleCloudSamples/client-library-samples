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

package com.google.cloud.tpu.v2;

// [START tpu_v2_tpu_reset_queued_resource]
import com.google.cloud.tpu.v2.QueuedResource;
import com.google.cloud.tpu.v2.QueuedResourceName;
import com.google.cloud.tpu.v2.ResetQueuedResourceRequest;
import com.google.cloud.tpu.v2.TpuClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class ResetQueuedResource {

  public static void main(String[] args)
      throws IOException, InterruptedException, ExecutionException {
    String projectId = "example-project-id";
    String locationId = "us-central1-a";
    String queuedResourceId = "example-queued-resource-id";
    resetQueuedResource(projectId, locationId, queuedResourceId);
  }

  /** Resets a QueuedResource TPU instance and prints the resulting state. */
  public static void resetQueuedResource(
      String projectId, String locationId, String queuedResourceId)
      throws IOException, InterruptedException, ExecutionException {
    try (TpuClient client = TpuClient.create()) {
      String name = QueuedResourceName.of(projectId, locationId, queuedResourceId).toString();
      ResetQueuedResourceRequest request =
          ResetQueuedResourceRequest.newBuilder().setName(name).build();

      // ResetQueuedResource is a long-running operation; wait for it to complete.
      try {
        QueuedResource response = client.resetQueuedResourceAsync(request).get();
        System.out.println("Resource ID: " + response.getName());
        if (response.hasCreateTime()) {
          System.out.println("Creation Date: " + response.getCreateTime().getSeconds());
        }
        if (response.hasState()) {
          System.out.println("State: " + response.getState().getState());
        }
      } catch (ExecutionException e) {
        System.err.println(
            "error: failed to reset queued resource "
                + name
                + " (project_id="
                + projectId
                + ", location_id="
                + locationId
                + ", queued_resource_id="
                + queuedResourceId
                + "): "
                + e.getMessage());
        throw e;
      }
    }
  }
}
// [END tpu_v2_tpu_reset_queued_resource]