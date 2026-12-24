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

package com.google.cloud.discoveryengine.v1;

// [START discoveryengine_v1_identitymappingstoreservice_identitymappingstore_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.discoveryengine.v1.IdentityMappingStore;
import com.google.cloud.discoveryengine.v1.IdentityMappingStoreName;
import com.google.cloud.discoveryengine.v1.IdentityMappingStoreServiceClient;
import java.io.IOException;

public class GetIdentityMappingStore {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String identityMappingStoreId = "example-identity-mapping-store-id";
    getIdentityMappingStore(projectId, locationId, identityMappingStoreId);
  }

  public static void getIdentityMappingStore(
      String projectId, String locationId, String identityMappingStoreId) throws IOException {
    try (IdentityMappingStoreServiceClient client = IdentityMappingStoreServiceClient.create()) {
      String name =
          IdentityMappingStoreName.of(projectId, locationId, identityMappingStoreId).toString();

      IdentityMappingStore response = client.getIdentityMappingStore(name);
      System.out.println("Identity mapping store: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the identity mapping store exists and the ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetIdentityMappingStore request failed for identity mapping store %s in"
                  + " location %s and project %s: %s",
              identityMappingStoreId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END discoveryengine_v1_identitymappingstoreservice_identitymappingstore_get]