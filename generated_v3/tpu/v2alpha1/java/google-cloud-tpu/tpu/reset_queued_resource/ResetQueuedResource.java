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

package com.google.cloud.tpu.v2alpha1;

// [START tpu_v2alpha1_tpu_reset_queued_resource]
import com.google.cloud.tpu.v2alpha1.QueuedResource;
import com.google.cloud.tpu.v2alpha1.QueuedResourceName;
import com.google.cloud.tpu.v2alpha1.ResetQueuedResourceRequest;
import com.google.cloud.tpu.v2alpha1.TpuClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ResetQueuedResource {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String queuedResourceId = "example-queued_resource_id";
    resetQueuedResource(projectId, locationId, queuedResourceId);
  }

  public static void resetQueuedResource(
      String projectId, String locationId, String queuedResourceId) throws Exception {
    try (TpuClient client = TpuClient.create()) {
      String name = QueuedResourceName.of(projectId, locationId, queuedResourceId).toString();

      ResetQueuedResourceRequest request =
          ResetQueuedResourceRequest.newBuilder().setName(name).build();

      // ResetQueuedResource is a long-running operation; wait for the operation to complete.
      QueuedResource response = client.resetQueuedResourceAsync(request).get(10, TimeUnit.MINUTES);
      System.out.println("Reset queued resource: " + response.getName());
    }
  }
}
// [END tpu_v2alpha1_tpu_reset_queued_resource]