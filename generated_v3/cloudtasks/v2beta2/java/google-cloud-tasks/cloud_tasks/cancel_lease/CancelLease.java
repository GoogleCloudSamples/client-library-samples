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

package com.google.cloud.tasks.v2beta2;

// [START cloudtasks_v2beta2_cloudtasks_lease_cancel]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.tasks.v2beta2.CancelLeaseRequest;
import com.google.cloud.tasks.v2beta2.CloudTasksClient;
import com.google.cloud.tasks.v2beta2.Task;
import com.google.cloud.tasks.v2beta2.TaskName;
import com.google.protobuf.Timestamp;
import java.io.IOException;
import java.time.Instant;
import java.time.format.DateTimeParseException;

public class CancelLease {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String queueId = "example-queue_id";
    String taskId = "example-task_id";
    String scheduleTime = "example-schedule_time";
    cancelLease(projectId, locationId, queueId, taskId, scheduleTime);
  }

  public static void cancelLease(
      String projectId, String locationId, String queueId, String taskId, String scheduleTime)
      throws Exception {
    try (CloudTasksClient client = CloudTasksClient.create()) {
      String name = TaskName.of(projectId, locationId, queueId, taskId).toString();

      Timestamp timestamp;
      try {
        Instant instant = Instant.parse(scheduleTime);
        timestamp =
            Timestamp.newBuilder()
                .setSeconds(instant.getEpochSecond())
                .setNanos(instant.getNano())
                .build();
      } catch (DateTimeParseException e) {
        timestamp = Timestamp.getDefaultInstance();
      }

      CancelLeaseRequest request =
          CancelLeaseRequest.newBuilder()
              .setName(name)
              .setScheduleTime(timestamp)
              .build();

      Task response = client.cancelLease(request);
      System.out.println("Canceled lease for task: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CancelLease request failed for task %s in queue %s, location %s, project %s: %s",
              taskId, queueId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END cloudtasks_v2beta2_cloudtasks_lease_cancel]