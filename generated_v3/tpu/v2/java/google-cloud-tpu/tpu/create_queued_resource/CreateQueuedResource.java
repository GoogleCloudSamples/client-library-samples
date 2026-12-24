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

// [START tpu_v2_tpu_queuedresource_create]
import com.google.cloud.tpu.v2.LocationName;
import com.google.cloud.tpu.v2.Node;
import com.google.cloud.tpu.v2.QueuedResource;
import com.google.cloud.tpu.v2.TpuClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateQueuedResource {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String queuedResourceId = "example-queued-resource-id";
    createQueuedResource(projectId, locationId, queuedResourceId);
  }

  /** Creates a Cloud TPU queued resource in the specified project and zone. */
  public static void createQueuedResource(
      String projectId, String locationId, String queuedResourceId) throws Exception {
    try (TpuClient client = TpuClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();

      Node node =
          Node.newBuilder()
              .setRuntimeVersion("v2-alpha-tpuv5-lite")
              .setAcceleratorType("v5litepod-1")
              .build();

      QueuedResource.Tpu.NodeSpec nodeSpec =
          QueuedResource.Tpu.NodeSpec.newBuilder()
              .setParent(parent)
              .setNodeId("example-tpu-node")
              .setNode(node)
              .build();

      QueuedResource.Tpu tpu =
          QueuedResource.Tpu.newBuilder()
              .addNodeSpec(nodeSpec)
              .build();

      QueuedResource queuedResource =
          QueuedResource.newBuilder()
              .setTpu(tpu)
              .build();

      // Long-running operations can take several minutes to complete.
      QueuedResource response =
          client
              .createQueuedResourceAsync(parent, queuedResource, queuedResourceId)
              .get(15, TimeUnit.MINUTES);

      System.out.printf("Queued resource created: %s%n", response.getName());
    }
  }
}
// [END tpu_v2_tpu_queuedresource_create]