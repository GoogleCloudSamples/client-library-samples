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

package com.google.cloud.monitoring.v3;

// [START monitoring_v3_snoozeservice_snooze_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.monitoring.v3.SnoozeServiceClient;
import com.google.monitoring.v3.Snooze;
import com.google.monitoring.v3.SnoozeName;
import com.google.protobuf.FieldMask;

public class UpdateSnooze {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String snoozeId = "example-snooze-id";
    updateSnooze(projectId, snoozeId);
  }

  public static void updateSnooze(String projectId, String snoozeId) throws Exception {
    try (SnoozeServiceClient client = SnoozeServiceClient.create()) {
      Snooze snooze =
          Snooze.newBuilder()
              .setName(SnoozeName.of(projectId, snoozeId).toString())
              .setDisplayName("Updated Snooze")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      Snooze response = client.updateSnooze(snooze, updateMask);
      System.out.println("Updated snooze: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the snooze exists and the snooze ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateSnooze request failed for snooze "
              + snoozeId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END monitoring_v3_snoozeservice_snooze_update]