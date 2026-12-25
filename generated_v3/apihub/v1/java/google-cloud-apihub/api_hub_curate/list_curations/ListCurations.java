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

package com.google.cloud.apihub.v1;

// [START apihub_v1_apihubcurate_curations_list]
import com.google.cloud.apihub.v1.ApiHubCurateClient;
import com.google.cloud.apihub.v1.Curation;
import com.google.cloud.apihub.v1.LocationName;
import java.io.IOException;

public class ListCurations {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listCurations(projectId, locationId);
  }

  public static void listCurations(String projectId, String locationId) throws IOException {
    try (ApiHubCurateClient client = ApiHubCurateClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      int count = 0;
      for (Curation curation : client.listCurations(parent).iterateAll()) {
        System.out.println("Curation: " + curation.getName());
        count++;
      }
      System.out.println("Listed curations: " + count);
    }
  }
}
// [END apihub_v1_apihubcurate_curations_list]