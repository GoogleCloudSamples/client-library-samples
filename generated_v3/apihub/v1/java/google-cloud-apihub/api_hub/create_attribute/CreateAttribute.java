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

// [START apihub_v1_apihub_attribute_create]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.Attribute;
import com.google.cloud.apihub.v1.LocationName;
import java.io.IOException;

public class CreateAttribute {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String attributeId = "example-attribute-id";

    createAttribute(projectId, locationId, attributeId);
  }

  public static void createAttribute(String projectId, String locationId, String attributeId)
      throws IOException {
    try (ApiHubClient client = ApiHubClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      Attribute attribute =
          Attribute.newBuilder()
              .setDisplayName("Sample Attribute")
              .setScope(Attribute.Scope.API)
              .setDataType(Attribute.DataType.STRING)
              .build();

      Attribute response = client.createAttribute(parent, attribute, attributeId);
      System.out.println("Created attribute: " + response.getName());
    }
  }
}
// [END apihub_v1_apihub_attribute_create]