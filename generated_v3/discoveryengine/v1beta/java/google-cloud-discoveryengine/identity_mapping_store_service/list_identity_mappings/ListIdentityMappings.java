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

package com.google.cloud.discoveryengine.v1beta;

// [START discoveryengine_v1beta_identitymappingstoreservice_identitymappings_list]
import com.google.cloud.discoveryengine.v1beta.IdentityMappingEntry;
import com.google.cloud.discoveryengine.v1beta.IdentityMappingStoreServiceClient;
import com.google.cloud.discoveryengine.v1beta.ListIdentityMappingsRequest;
import java.io.IOException;

public class ListIdentityMappings {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String identityMappingStoreId = "example-identity-mapping-store-id";
    listIdentityMappings(projectId, locationId, identityMappingStoreId);
  }

  public static void listIdentityMappings(
      String projectId, String locationId, String identityMappingStoreId) throws IOException {
    try (IdentityMappingStoreServiceClient client = IdentityMappingStoreServiceClient.create()) {
      String identityMappingStore =
          String.format(
              "projects/%s/locations/%s/identityMappingStores/%s",
              projectId, locationId, identityMappingStoreId);

      ListIdentityMappingsRequest request =
          ListIdentityMappingsRequest.newBuilder()
              .setIdentityMappingStore(identityMappingStore)
              .build();

      int count = 0;
      for (IdentityMappingEntry entry : client.listIdentityMappings(request).iterateAll()) {
        System.out.println("Identity mapping entry: " + entry);
        count++;
      }
      System.out.println(
          "Listed " + count + " identity mapping entries for " + identityMappingStore);
    }
  }
}
// [END discoveryengine_v1beta_identitymappingstoreservice_identitymappings_list]