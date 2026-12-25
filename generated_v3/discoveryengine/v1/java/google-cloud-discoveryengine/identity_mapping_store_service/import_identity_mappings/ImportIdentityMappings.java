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

// [START discoveryengine_v1_identitymappingstoreservice_import_identity_mappings]
import com.google.cloud.discoveryengine.v1.IdentityMappingEntry;
import com.google.cloud.discoveryengine.v1.IdentityMappingStoreName;
import com.google.cloud.discoveryengine.v1.IdentityMappingStoreServiceClient;
import com.google.cloud.discoveryengine.v1.ImportIdentityMappingsRequest;
import com.google.cloud.discoveryengine.v1.ImportIdentityMappingsResponse;
import java.util.concurrent.TimeUnit;

public class ImportIdentityMappings {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String identityMappingStoreId = "example-identity-mapping-store-id";
    importIdentityMappings(projectId, locationId, identityMappingStoreId);
  }

  public static void importIdentityMappings(
      String projectId, String locationId, String identityMappingStoreId) throws Exception {
    try (IdentityMappingStoreServiceClient client = IdentityMappingStoreServiceClient.create()) {
      String identityMappingStore =
          IdentityMappingStoreName.of(projectId, locationId, identityMappingStoreId).toString();

      ImportIdentityMappingsRequest.InlineSource inlineSource =
          ImportIdentityMappingsRequest.InlineSource.newBuilder()
              .addIdentityMappingEntries(
                  IdentityMappingEntry.newBuilder()
                      .setExternalIdentity("example-external-user-id")
                      .setUserId("example-user@example.com")
                      .build())
              .build();

      ImportIdentityMappingsRequest request =
          ImportIdentityMappingsRequest.newBuilder()
              .setIdentityMappingStore(identityMappingStore)
              .setInlineSource(inlineSource)
              .build();

      // Wait for the long-running operation to complete.
      ImportIdentityMappingsResponse response =
          client.importIdentityMappingsAsync(request).get(5, TimeUnit.MINUTES);

      System.out.printf("Identity mappings imported successfully: %s%n", response);
    }
  }
}
// [END discoveryengine_v1_identitymappingstoreservice_import_identity_mappings]