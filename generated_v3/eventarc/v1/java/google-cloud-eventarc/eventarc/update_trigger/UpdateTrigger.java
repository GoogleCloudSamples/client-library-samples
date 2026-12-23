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

package com.google.cloud.eventarc.v1;

// [START eventarc_v1_eventarc_trigger_update]
import com.google.cloud.eventarc.v1.EventarcClient;
import com.google.cloud.eventarc.v1.Trigger;
import com.google.cloud.eventarc.v1.TriggerName;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateTrigger {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String triggerId = "example-trigger_id";
    updateTrigger(projectId, locationId, triggerId);
  }

  public static void updateTrigger(String projectId, String locationId, String triggerId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (EventarcClient client = EventarcClient.create()) {
      String triggerName = TriggerName.of(projectId, locationId, triggerId).toString();
      Trigger trigger =
          Trigger.newBuilder()
              .setName(triggerName)
              .putLabels("updated", "true")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      Trigger updatedTrigger =
          client.updateTriggerAsync(trigger, updateMask, false).get(3, TimeUnit.MINUTES);

      System.out.println("Updated trigger: " + updatedTrigger.getName());
    }
  }
}
// [END eventarc_v1_eventarc_trigger_update]