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

// [START eventarc_v1_eventarc_triggers_list]
import com.google.cloud.eventarc.v1.EventarcClient;
import com.google.cloud.eventarc.v1.LocationName;
import com.google.cloud.eventarc.v1.Trigger;

public class ListTriggers {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listTriggers(projectId, locationId);
  }

  /** Lists Eventarc triggers in a Google Cloud project and location. */
  public static void listTriggers(String projectId, String locationId) throws Exception {
    try (EventarcClient client = EventarcClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      for (Trigger trigger : client.listTriggers(parent).iterateAll()) {
        System.out.println("Trigger: " + trigger.getName());
        if (trigger.hasCreateTime()) {
          System.out.println("Create Time: " + trigger.getCreateTime());
        }
        System.out.println("UID: " + trigger.getUid());
      }
    }
  }
}
// [END eventarc_v1_eventarc_triggers_list]