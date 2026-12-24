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

// [START apihub_v1_apihub_attribute_update]
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.FieldMask;

public class UpdateAttribute {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String attributeId = "example-attribute-id";
    updateAttribute(projectId, locationId, attributeId);
  }

  public static void updateAttribute(String projectId, String locationId, String attributeId)
      throws Exception {
    try (ApiHubClient client = ApiHubClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      Attribute attribute =
          Attribute.newBuilder()
              .setName(AttributeName.of(projectId, locationId, attributeId).toString())
              .setDescription("Updated description for the API Hub attribute.")
              .build();

      Attribute response = client.updateAttribute(attribute, updateMask);
      System.out.println("Updated attribute: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateAttribute request failed for attribute "
              + attributeId
              + " in location "
              + locationId
              + " for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END apihub_v1_apihub_attribute_update]