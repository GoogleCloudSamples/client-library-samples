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

// [START eventarc_v1_eventarc_enrollments_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.eventarc.v1.Enrollment;
import com.google.cloud.eventarc.v1.EventarcClient;

public class ListEnrollments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listEnrollments(projectId, locationId);
  }

  public static void listEnrollments(String projectId, String locationId) throws Exception {
    try (EventarcClient client = EventarcClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (Enrollment enrollment : client.listEnrollments(parent).iterateAll()) {
        System.out.println("Enrollment: " + enrollment.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListEnrollments request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END eventarc_v1_eventarc_enrollments_list]