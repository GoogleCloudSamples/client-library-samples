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

// [START apihub_v1_apihub_attribute_get]
import com.google.cloud.apihub.v1.ApiHubClient;
import com.google.cloud.apihub.v1.Attribute;
import com.google.cloud.apihub.v1.AttributeName;
import com.google.cloud.apihub.v1.GetAttributeRequest;
import java.io.IOException;

public class GetAttribute {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String attributeId = "example-attribute-id";
    getAttribute(projectId, locationId, attributeId);
  }

  public static void getAttribute(String projectId, String locationId, String attributeId)
      throws IOException {
    try (ApiHubClient client = ApiHubClient.create()) {
      String name = AttributeName.of(projectId, locationId, attributeId).toString();
      GetAttributeRequest request = GetAttributeRequest.newBuilder().setName(name).build();

      Attribute response = client.getAttribute(request);
      System.out.println("Attribute name: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    }
  }
}
// [END apihub_v1_apihub_attribute_get]