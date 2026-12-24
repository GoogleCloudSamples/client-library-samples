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

package com.google.cloud.tasks.v2beta3;

// [START cloudtasks_v2beta3_cloudtasks_queue_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.tasks.v2beta3.CloudTasksClient;
import com.google.cloud.tasks.v2beta3.Queue;
import com.google.cloud.tasks.v2beta3.QueueName;
import com.google.cloud.tasks.v2beta3.RateLimits;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateQueue {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String queueId = "example-queue_id";
    updateQueue(projectId, locationId, queueId);
  }

  public static void updateQueue(String projectId, String locationId, String queueId)
      throws Exception {
    try (CloudTasksClient client = CloudTasksClient.create()) {
      Queue queue =
          Queue.newBuilder()
              .setName(QueueName.of(projectId, locationId, queueId).toString())
              .setRateLimits(RateLimits.newBuilder().setMaxDispatchesPerSecond(20.0).build())
              .build();

      FieldMask updateMask =
          FieldMask.newBuilder().addPaths("rate_limits.max_dispatches_per_second").build();

      Queue response = client.updateQueue(queue, updateMask);
      System.out.println("Updated queue: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateQueue request failed for queue "
              + queueId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create CloudTasksClient for queue "
              + queueId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END cloudtasks_v2beta3_cloudtasks_queue_update]