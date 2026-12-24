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

package com.google.cloud.dataplex.v1;

// [START dataplex_v1_metadataservice_entity_delete]
import com.google.cloud.dataplex.v1.DeleteEntityRequest;
import com.google.cloud.dataplex.v1.Entity;
import com.google.cloud.dataplex.v1.EntityName;
import com.google.cloud.dataplex.v1.MetadataServiceClient;

public class DeleteEntity {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String lakeId = "example-lake_id";
    String zoneId = "example-zone_id";
    String entityId = "example-entity_id";
    String projectId = "example-project_id";
    deleteEntity(locationId, lakeId, zoneId, entityId, projectId);
  }

  public static void deleteEntity(
      String locationId, String lakeId, String zoneId, String entityId, String projectId)
      throws Exception {
    try (MetadataServiceClient client = MetadataServiceClient.create()) {
      String name = EntityName.of(projectId, locationId, lakeId, zoneId, entityId).toString();
      // Obtain the current etag from a prior getEntity call to ensure safe deletion
      Entity entity = client.getEntity(name);
      String etag = entity.getEtag();

      DeleteEntityRequest request =
          DeleteEntityRequest.newBuilder()
              .setName(name)
              .setEtag(etag)
              .build();

      client.deleteEntity(request);
      System.out.println("Entity deleted successfully: " + name);
    }
  }
}
// [END dataplex_v1_metadataservice_entity_delete]