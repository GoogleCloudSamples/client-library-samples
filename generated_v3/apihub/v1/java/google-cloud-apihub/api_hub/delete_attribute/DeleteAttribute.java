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

// [START apihub_v1_apihub_attribute_delete]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.AttributeName;

public class DeleteAttribute {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String attributeId = "example-attribute_id";
    deleteAttribute(projectId, locationId, attributeId);
  }

  public static void deleteAttribute(String projectId, String locationId, String attributeId)
      throws Exception {
    // Initialize client that will be automatically closed after use.
    try (ApiHubClient client = ApiHubClient.create()) {
      String name = AttributeName.of(projectId, locationId, attributeId).toString();
      client.deleteAttribute(name);
      System.out.println("Deleted attribute: " + name);
    }
  }
}
// [END apihub_v1_apihub_attribute_delete]