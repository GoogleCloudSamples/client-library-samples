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

package com.google.cloud.speech.v1;

// [START speech_v1_adaptation_customclass_delete]
import com.google.cloud.speech.v1.AdaptationClient;
import com.google.cloud.speech.v1.AdaptationSettings;
import com.google.cloud.speech.v1.DeleteCustomClassRequest;

public class DeleteCustomClass {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String customClassId = "example-custom-class-id";
    deleteCustomClass(projectId, locationId, customClassId);
  }

  public static void deleteCustomClass(String projectId, String locationId, String customClassId)
      throws Exception {
    AdaptationSettings.Builder settingsBuilder = AdaptationSettings.newBuilder();
    if (!"global".equalsIgnoreCase(locationId)) {
      settingsBuilder.setEndpoint(String.format("%s-speech.googleapis.com:443", locationId));
    }

    try (AdaptationClient client = AdaptationClient.create(settingsBuilder.build())) {
      String name =
          String.format(
              "projects/%s/locations/%s/customClasses/%s", projectId, locationId, customClassId);

      DeleteCustomClassRequest request =
          DeleteCustomClassRequest.newBuilder().setName(name).build();

      client.deleteCustomClass(request);
      System.out.printf("Deleted custom class: %s%n", name);
    }
  }
}
// [END speech_v1_adaptation_customclass_delete]